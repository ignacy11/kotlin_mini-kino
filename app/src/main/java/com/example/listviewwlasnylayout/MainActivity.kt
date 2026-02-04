package com.example.listviewwlasnylayout

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.listviewwlasnylayout.models.TrainingEntry

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val listView: ListView = findViewById<ListView>(R.id.trainingListView)
        val dummyTrainings = listOf(
            TrainingEntry("Mag", "03.12", "Trening magii", 4),
            TrainingEntry("Rycerz", "04.12", "Trening siły", 5),
            TrainingEntry("Łucznik", "05.12", "Trening zręczności", 3),
            TrainingEntry(heroClass = "Mage", date="06.12", trainingType="Trening mentalny", rating=8 )
        )

        val adapter = TrainingAdapter(this, dummyTrainings)
        listView.adapter = adapter
    }
}