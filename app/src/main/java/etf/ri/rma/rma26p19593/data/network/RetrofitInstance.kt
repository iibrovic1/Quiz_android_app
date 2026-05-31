package etf.ri.rma.rma26p19593.data.network
import etf.ri.rma.rma26p19593.data.repositories.ApiConfig
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private val retrofit by lazy {

        Retrofit.Builder()
            .baseUrl(ApiConfig.getBaseURL())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api:RMAApi by lazy {
        retrofit.create(RMAApi::class.java)
    }
}