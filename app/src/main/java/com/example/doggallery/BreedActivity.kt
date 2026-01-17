package com.example.doggallery

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.doggallery.api.RetrofitInstance
import com.example.doggallery.model.DogResponse
import com.squareup.picasso.Picasso
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.doggallery.data.FavoritesDataStore

class BreedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_breed)

        val breed = intent.getStringExtra("breed") ?: return
        val imageView = findViewById<ImageView>(R.id.imageDog)
        val btnFavorite = findViewById<Button>(R.id.btnFavorite)

        var imageUrl: String? = null

        RetrofitInstance.api.getImagesByBreed(breed)
            .enqueue(object : Callback<DogResponse> {

                override fun onResponse(
                    call: Call<DogResponse>,
                    response: Response<DogResponse>
                ) {
                    imageUrl = response.body()?.message?.firstOrNull()

                    imageUrl?.let { url ->
                        Picasso.get().load(url).into(imageView)
                    }
                }

                override fun onFailure(
                    call: Call<DogResponse>,
                    t: Throwable
                ) {
                    Toast.makeText(
                        this@BreedActivity,
                        "Erro ao carregar imagem",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })

        btnFavorite.setOnClickListener {
            imageUrl?.let { url ->
                lifecycleScope.launch {
                    FavoritesDataStore.addFavorite(this@BreedActivity, url)

                    Toast.makeText(
                        this@BreedActivity,
                        "Favoritado!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

    }
}
