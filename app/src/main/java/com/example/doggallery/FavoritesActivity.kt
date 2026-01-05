package com.example.doggallery

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.squareup.picasso.Picasso

class FavoritesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        val listView = findViewById<ListView>(R.id.listFavorites)

        val prefs = getSharedPreferences("favorites", MODE_PRIVATE)
        val favorites =
            prefs.getStringSet("images", mutableSetOf())!!.toMutableList()

        val adapter = object : ArrayAdapter<String>(
            this,
            R.layout.item_favorite,
            favorites
        ) {
            override fun getView(
                position: Int,
                convertView: View?,
                parent: ViewGroup
            ): View {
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

        listView.setOnItemClickListener { _, _, position, _ ->
            val imageUrl = favorites[position]
            val breed = extractBreedFromUrl(imageUrl)

            val intent = Intent(this, BreedActivity::class.java)
            intent.putExtra("breed", breed)
            intent.putExtra("highlightImage", imageUrl)
            startActivity(intent)
        }

        listView.setOnItemLongClickListener { _, _, position, _ ->
            favorites.removeAt(position)

            prefs.edit()
                .putStringSet("images", favorites.toSet())
                .apply()

            adapter.notifyDataSetChanged()

            Toast.makeText(
                this,
                "Removido dos favoritos",
                Toast.LENGTH_SHORT
            ).show()

            true
        }
    }

    private fun extractBreedFromUrl(url: String): String {
        val part = url.substringAfter("breeds/").substringBefore("/")
        return part.replace("-", "/")
    }
}
