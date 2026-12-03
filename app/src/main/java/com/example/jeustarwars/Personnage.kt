package com.example.jeustarwars



import android.content.Context
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.io.InputStream

// Classe implantant un descriptif de personnage de film
class Personnage {
    private var nom: String? = null // nom du personnage
    private var descriptif: String? = null // description textuelle du personnage
    private var wikiUrl: String? = null // URL de la page Wiki du personnage
    private var imageUrl: String? = null // URL de de l'image du personnage

    // Constructeur par défaut
    constructor() {
        setNom(null)
        setDescriptif(null)
        setWikiUrl(null)
        setImageUrl(null)
    }

    // Constructeur paramétré
    constructor(nom: String?, descriptif: String?, wikiUrl: String?, imageUrl: String?) {
        setNom(nom)
        setDescriptif(descriptif)
        setWikiUrl(wikiUrl)
        setImageUrl(imageUrl)
    }

    // Accesseur de l'attribut nom
    fun getNom(): String? {
        return nom
    }

    // Mutateur de l'attribut nom
    fun setNom(nom: String?) {
        this.nom = nom
    }

    // Accesseur de l'attribut wikiUrl
    fun getWikiUrl(): String? {
        return wikiUrl
    }

    // Mutateur de l'attribut wikiUrl
    fun setWikiUrl(wikiUrl: String?) {
        this.wikiUrl = wikiUrl
    }

    // Accesseur de l'attribut descriptif
    fun getDescriptif(): String? {
        return descriptif
    }

    // Mutateur de l'attribut descriptif
    fun setDescriptif(descriptif: String?) {
        this.descriptif = descriptif
    }

    // Accesseur de l'attribut imageUrl
    fun getImageUrl(): String? {
        return imageUrl
    }

    // Mutateur de l'attribut imageUrl
    fun setImageUrl(imageUrl: String?) {
        this.imageUrl = imageUrl
    }

    // Retourne une chaîne décrivant brièvement le personnage
    override fun toString(): String {
        return getNom()!!
    }

    companion object {
        // Désérialiser une liste de personnages d'un fichier JSON
        fun lireFichier(nomFichier: String, contexte: Context): ArrayList<Personnage> {
            val liste = ArrayList<Personnage>()
            try {
                // Charger les données dans un ArrayList
//                val jsonString = lireJson(nomFichier, contexte)
                val jsonString = lireJson(nomFichier, contexte)
                val json = JSONObject(jsonString)
                val personnages = json.getJSONArray("personnages")

                // Lire chaque personnage du fichier
                for (i in 0 until personnages.length()) {
                    val p = Personnage()
                    p.nom = personnages.getJSONObject(i).getString("nom")
                    p.descriptif = personnages.getJSONObject(i).getString("description")
                    p.wikiUrl = personnages.getJSONObject(i).getString("wiki")
                    p.imageUrl = personnages.getJSONObject(i).getString("image")
                    liste.add(p)
                }
            } catch (e: JSONException) {
                // Une erreur s'est produite (on la journalise)
                e.printStackTrace()
            }
            return liste
        }

        // Lire un fichier JSON en string
        fun lireJson(nomFichier: String, contexte: Context): String? {
            // variable string a retourner
            var json: String? = null

            try {
                val inputStream: InputStream = contexte.assets.open(nomFichier)

                val bufferedReader = inputStream.bufferedReader()
                json = try {
                    bufferedReader.readText()
                } finally {
                    bufferedReader.close()
                }
                /*
                json = inputStream.bufferedReader().use{
                    it.readText()
                }*/
            }catch (ex: IOException){
                // Une erreur s'est produite (on la journalise)
                ex.printStackTrace()
                return null
            }
            return json
        }
    }
}
