package com.example.listviewwlasnylayout

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import com.example.listviewwlasnylayout.models.TrainingEntry

class TrainingAdapter(
    private val context: Context,
    private val trainings: List<TrainingEntry>
): ArrayAdapter<TrainingEntry>(context, 0, trainings) {

    @SuppressLint("SetTextI18n")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val itemView = convertView ?: LayoutInflater.from(convertView).inflate(R.layout.list_item_training, parent, false)
        val entry = trainings[position]

        val heroClassTv = itemView.findViewById<TextView>(R.id.heroClassTextView)
        val dateAndType = itemView.findViewById<TextView>(R.id.dateAndTypeTextView)
        val ratingBar = itemView.findViewById<RatingBar>(R.id.poProstuRatingBar)
        val heroImageView = itemView.findViewById<ImageView>(R.id.heroImageView)

        heroClassTv.text = entry.heroClass
        dateAndType.text = "${entry.date}, ${entry.trainingType}"
        ratingBar.rating = entry.rating.toFloat()

        val imageResId = when(entry.heroClass.lowercase()){
            "rycerz", "knight" -> R.drawable.ic_knight
            "mag", "mage" -> R.drawable.ic_mag
            "lucznik", "archer" -> R.drawable.ic_archer
            else -> R.drawable.ic_launcher_background
        }

        heroImageView.setImageResource(imageResId)

        return itemView
    }
}