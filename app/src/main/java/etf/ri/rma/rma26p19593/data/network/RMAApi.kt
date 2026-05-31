package etf.ri.rma.rma26p19593.data.network

import etf.ri.rma.rma26p19593.data.models.*
import retrofit2.http.*
interface RMAApi {

    // PREDMETI

    @GET("predmet")
    suspend fun getPredmeti(): List<Predmet>

    // GRUPE

    @GET("grupa")
    suspend fun getGrupe(): List<Grupa>

    @GET("predmet/{id}/grupa")
    suspend fun getGrupeZaPredmet(
        @Path("id") id:Int
    ): List<Grupa>

    @GET("student/{hash}/grupa")
    suspend fun getUpisaneGrupe(
        @Path("hash") hash:String
    ): List<Grupa>

    @POST("student/{hash}/grupa/{id}")
    suspend fun upisiUGrupu(
        @Path("hash") hash:String,
        @Path("id") id:Int
    ): Boolean

    // KVIZOVI

    @GET("kviz")
    suspend fun getKvizovi(): List<Kviz>

    @GET("kviz/{id}")
    suspend fun getKvizById(
        @Path("id") id:Int
    ): Kviz

    @GET("student/{hash}/kviz")
    suspend fun getUpisaniKvizovi(
        @Path("hash") hash:String
    ): List<Kviz>

    // PITANJA

    @GET("kviz/{id}/pitanja")
    suspend fun getPitanja(
        @Path("id") id:Int
    ): List<Pitanje>

    // POKUSAJI

    @POST("student/{hash}/kviz/{id}")
    suspend fun zapocniKviz(
        @Path("hash") hash:String,
        @Path("id") id:Int
    ): KvizTaken

    @GET("student/{hash}/kviztaken")
    suspend fun getPocetiKvizovi(
        @Path("hash") hash:String
    ): List<KvizTaken>?

    // ODGOVORI

    @GET("student/{hash}/kviz/{id}/odgovori")
    suspend fun getOdgovori(
        @Path("hash") hash:String,
        @Path("id") id:Int
    ): List<Odgovor>

    @POST("student/{hash}/kviztaken/{id}/odgovor")
    suspend fun postaviOdgovor(
        @Path("hash") hash:String,
        @Path("id") idKvizTaken:Int,
        @Body odgovor: OdgovorRequest
    ): Int

    @PUT("student/{hash}/kviztaken/{id}/odgovor")
    suspend fun izmijeniOdgovor(
        @Path("hash") hash:String,
        @Path("id") idKvizTaken:Int,
        @Body odgovor: OdgovorRequest
    ): Int
}