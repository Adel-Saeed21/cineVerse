package com.example.cinaverse

import com.example.cinaverse.core.di.NetworkModule
import com.example.cinaverse.core.ui.SectionState
import com.example.cinaverse.features.home.data.datasource.remote.HomeApiService
import com.example.cinaverse.features.home.data.repository.HomeRepositoryImpl
import com.example.cinaverse.features.home.domain.usecase.*
import com.example.cinaverse.features.home.presentation.*
import com.sun.net.httpserver.HttpServer
import kotlinx.coroutines.*
import kotlinx.coroutines.test.setMain
import org.junit.Assert.*
import org.junit.Test
import java.net.InetSocketAddress
import java.util.concurrent.ConcurrentHashMap

class TmpHomeFlowTest {
    @OptIn(ExperimentalCoroutinesApi::class, DelicateCoroutinesApi::class)
    @Test
    fun flow() {
        val seen = ConcurrentHashMap<String, String>()
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/") { ex ->
            val path = ex.requestURI.path
            seen[path] = ex.requestHeaders.getFirst("Authorization") ?: "none"
            val fail = path.endsWith("popular")
            val body = """{"page":1,"total_pages":1,"total_results":1,"results":[{"id":1,"title":"T","original_title":"T","original_language":"en","overview":"","poster_path":"/p.jpg","backdrop_path":null,"release_date":"2026-01-15","genre_ids":[18],"popularity":1.0,"vote_average":8.44,"vote_count":10,"adult":false,"video":false}]}""".toByteArray()
            ex.sendResponseHeaders(if (fail) 401 else 200, body.size.toLong())
            ex.responseBody.use { it.write(body) }
        }
        server.start()
        val main = newSingleThreadContext("main")
        Dispatchers.setMain(main)
        try {
            val retrofit = NetworkModule.provideRetrofit(NetworkModule.provideOkHttpClient())
                .newBuilder().baseUrl("http://127.0.0.1:${server.address.port}/3/").build()
            val repo = HomeRepositoryImpl(retrofit.create(HomeApiService::class.java))
            val vm = HomeViewModel(GetTrendingMoviesUseCase(repo), GetPopularMoviesUseCase(repo), GetTopRatedMoviesUseCase(repo), GetUpcomingMoviesUseCase(repo), GetNowPlayingMoviesUseCase(repo))
            val end = System.currentTimeMillis() + 15000
            fun s() = vm.uiState.value.run { listOf(trending, popular, topRated, upcoming, nowPlaying) }
            while (s().any { it is SectionState.Loading } && System.currentTimeMillis() < end) Thread.sleep(20)
            println("SEEN $seen"); println("STATE ${s()}")
            assertTrue(seen.containsKey("/3/trending/movie/week"))
            assertTrue(seen.values.all { it.startsWith("Bearer") })
            assertTrue(s()[1] is SectionState.Error)
            assertEquals(4, s().count { it is SectionState.Success<*> })
        } finally { server.stop(0) }
    }
}
