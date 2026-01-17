package com.example.doggallery

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.doggallery.data.FavoritesDataStore
import com.squareup.picasso.Picasso
import kotlinx.coroutines.launch

class FavoritesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        val listView = findViewById<ListView>(R.id.listFavorites)

        lifecycleScope.launch {
            val favorites =
                FavoritesDataStore.getFavorites(this@FavoritesActivity).toMutableList()

            val adapter = object : ArrayAdapter<String>(
                this@FavoritesActivity,
                R.layout.item_favorite,
                favorites
            ) {
                override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                    val view =
                        convertView ?: layoutInflater.inflate(
                            R.layout.item_favorite,
                            parent,
                            false
                        )

                    val imageView = view.findViewById<ImageView>(R.id.imgFavorite)

                    Picasso.get()
                        .load(favorites[position])
                        .fit()
                        .centerCrop()
                        .into(imageView)

                    return view
                }
            }

            listView.adapter = adapter

            // Remover dos favoritos com clique longo
            listView.setOnItemLongClickListener { _, _, position, _ ->
                val removedUrl = favorites.removeAt(position)

                lifecycleScope.launch {
                    FavoritesDataStore.removeFavorite(
                        this@FavoritesActivity,
                        removedUrl
                    )
                }

                adapter.notifyDataSetChanged()

                Toast.makeText(
                    this@FavoritesActivity,
                    "Removido dos favoritos",
                    Toast.LENGTH_SHORT
                ).show()

                true
            }
        }
    }
}
