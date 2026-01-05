package com.example.doggallery.api

import com.example.doggallery.model.DogResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import com.example.doggallery.model.BreedsResponse

interface DogApi {

    @GET("breeds/list/all")
    fun getBreeds(): Call<BreedsResponse>

    @GET("breed/{breed}/images")
    fun getImagesByBreed(
        @Path("breed") breed: String
    ): Call<DogResponse>
}
