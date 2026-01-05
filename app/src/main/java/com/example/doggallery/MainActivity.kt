package com.example.doggallery

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.doggallery.model.BreedsResponse
import com.example.doggallery.api.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnFavorites = findViewById<Button>(R.id.btnFavorites)

        btnFavorites.setOnClickListener {
            startActivity(Intent(this, FavoritesActivity::class.java))
        }

        val listView = findViewById<ListView>(R.id.listBreeds)

        RetrofitInstance.api.getBreeds()
            .enqueue(object : Callback<BreedsResponse> {

                override fun onResponse(
                    call: Call<BreedsResponse>,
                    response: Response<BreedsResponse>
                ) {
                    val breeds =
                        response.body()?.message?.keys?.toList() ?: emptyList()

                    val adapter = ArrayAdapter(
                        this@MainActivity,
                        android.R.layout.simple_list_item_1,
                        breeds
                    )

                    listView.adapter = adapter

                    listView.setOnItemClickListener { _, _, position, _ ->
                        val intent =
                            Intent(this@MainActivity, BreedActivity::class.java)
                        intent.putExtra("breed", breeds[position])
                        startActivity(intent)
                    }
                }

                override fun onFailure(
                    call: Call<BreedsResponse>,
                    t: Throwable
                ) {
                    Toast.makeText(
                        this@MainActivity,
                        t.localizedMessage ?: t.toString(),
                        Toast.LENGTH_LONG
                    ).show()

                    t.printStackTrace()
                }
            })

    }
}
