package com.example.jeustarwars

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import androidx.core.view.LayoutInflaterCompat

abstract class AdaptateurPersonnalise(var ctx: Context, listePersonnages: ArrayList<Personnage>
) : BaseAdapter() {


    override fun getCount(): Int {
        return this.listePersonnages.size
    }

    override fun getItem(position: Int): Any? {
       return this.listePersonnages.get(position)

    override fun getItemId(p0: Int): Long {
        return p0.ToLong()
    }

        override fun getView (position: Int,convertView: View?, parent: ViewGroup?): View?
        {
        val viewitemPersonnalise = LayoutInflater.from(this.ctx).inflate(R.layout.item_comp, p2, false)
        val p =this.getItem(position = p0) as Personnage
        val nom= p.getNom()
        }

        val viewitemPersonnalise =
        val textViewNomPersonnage = viewitemPersonnalise.findViewById<TextView>(R.id.id_textView_nom)
}
