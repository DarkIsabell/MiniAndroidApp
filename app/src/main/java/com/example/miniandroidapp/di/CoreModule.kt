package com.example.miniandroidapp.di

import androidx.room.Room
import com.example.miniandroidapp.BuildConfig
import com.example.miniandroidapp.data.source.PostRepositoryImpl
import com.example.miniandroidapp.data.source.UserRepositoryImpl
import com.example.miniandroidapp.data.source.local.LocalDataSource
import com.example.miniandroidapp.data.source.local.room.PostDatabase
import com.example.miniandroidapp.data.source.remote.RemoteDataSource
import com.example.miniandroidapp.data.source.remote.network.PostService
import com.example.miniandroidapp.domain.repository.PostRepository
import com.example.miniandroidapp.domain.repository.UserRepository
import com.example.miniandroidapp.domain.usecase.PostInteractor
import com.example.miniandroidapp.domain.usecase.PostUseCase
import com.example.miniandroidapp.domain.usecase.UserInteractor
import com.example.miniandroidapp.domain.usecase.UserUseCase
import com.example.miniandroidapp.session.SessionManager
import com.example.miniandroidapp.ui.bookmark.BookmarkViewModel
import com.example.miniandroidapp.ui.home.HomeViewModel
import com.example.miniandroidapp.ui.user.UserViewModel
import com.example.miniandroidapp.utils.AppExecutors
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val databaseModule = module {
    factory { get<PostDatabase>().postDao() }

    single {
        Room.databaseBuilder(
            androidContext(),
            PostDatabase::class.java, "Post.db"
        ).fallbackToDestructiveMigration(false).build()
    }
}

val networkModule = module {
    single {
        OkHttpClient.Builder()
            .addInterceptor { chain ->
                val req = chain.request().newBuilder()
                    .build()
                chain.proceed(req)
            }
            .addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
            .connectTimeout(120, TimeUnit.SECONDS)
            .readTimeout(120, TimeUnit.SECONDS)
            .build()
    }

    single {
        val retrofit = Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(get())
            .build()

        retrofit.create(PostService::class.java)
    }
}

val repositoryModule = module {
    single { LocalDataSource(get()) }
    single { RemoteDataSource(get()) }
    factory { AppExecutors() }
    single<PostRepository> { PostRepositoryImpl(get(), get(), get()) }
}

val useCaseModule = module {
    factory<PostUseCase> { PostInteractor(get()) }
}

val viewModelModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::BookmarkViewModel)
    viewModelOf(::UserViewModel)
}

val sessionModule = module {
    single { SessionManager(get()) }
    single<UserRepository> { UserRepositoryImpl(get()) }
    factory<UserUseCase> { UserInteractor(get()) }
}
