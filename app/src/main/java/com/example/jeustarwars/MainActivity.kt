package com.example.jeustarwars

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.squareup.picasso.OkHttp3Downloader
import com.squareup.picasso.Picasso
import okhttp3.OkHttpClient

class MainActivity : AppCompatActivity() {

    lateinit var listePersonnages: ArrayList<Personnage>
    var positionSauv = 0
    private lateinit var picasso: Picasso

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Wikimedia bloque les requêtes contenant contact@example.com ou sans User-Agent.
        // On utilise un User-Agent standard qui garantit le code 200 OK.
        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .header("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36")
                    .build()
                chain.proceed(request)
            }
            .build()

        picasso = Picasso.Builder(this)
            .downloader(OkHttp3Downloader(okHttpClient))
            .build()

        this.listePersonnages = Personnage.lireFichier("personnages.json", this)

       /// val adaptateur = ArrayAdapter(this, R.layout.item_textview, listePersonnages)
val adaptateur : BaseAdapter
adaptateur = AdaptateurPersonnalisé (this, listePersonnages)
        val listViewPersonnages = findViewById<ListView>(R.id.id_listView_personnages)
        listViewPersonnages.adapter = adaptateur

        listViewPersonnages.setOnItemClickListener { adapterView, view, position, l ->
            afficherDetailsPersonnage(position)
        }

        // Afficher le premier personnage par défaut au démarrage
        if (savedInstanceState == null && listePersonnages.isNotEmpty()) {
            afficherDetailsPersonnage(0)
        }
    }

    private fun afficherDetailsPersonnage(position: Int) {
        if (position !in listePersonnages.indices) return

        this.positionSauv = position
        val p = this.listePersonnages.get(position)

        val textViewNom = findViewById<TextView>(R.id.id_textView_nom)
        textViewNom.text = p.getNom()

        val textViewDescription = findViewById<TextView>(R.id.id_textView_description)
        textViewDescription.text = p.getDescriptif()

        val imageViewPersonnage = findViewById<ImageView>(R.id.id_imageView_personnage)
        val url = p.getImageUrl()
        Log.d("MainActivity", "Chargement image : $url")

        if (!url.isNullOrEmpty()) {
            picasso.load(url)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.stat_notify_error)
                .into(imageViewPersonnage, object : com.squareup.picasso.Callback {
                    override fun onSuccess() {
                        Log.d("MainActivity", "Image chargée avec succès")
                    }

                    override fun onError(e: Exception?) {
                        Log.e("MainActivity", "Erreur lors du chargement de l'image", e)
                    }
                })
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("positionSave", this.positionSauv)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        val positionRec = savedInstanceState.getInt("positionSave")
        afficherDetailsPersonnage(positionRec)
    }
}
