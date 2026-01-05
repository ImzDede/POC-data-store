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
                val prefs = getSharedPreferences("favorites", MODE_PRIVATE)
                val set =
                    prefs.getStringSet("images", mutableSetOf())!!.toMutableSet()

                set.add(url)

                prefs.edit()
                    .putStringSet("images", set)
                    .apply()

                Toast.makeText(this, "Favoritado!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
