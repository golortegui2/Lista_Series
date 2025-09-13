package com.example.lista_series

// Archivo: MainActivity.kt
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.example.lista_series.R // This import is important

class MainActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SeriesAdapter
    private lateinit var seriesList: ArrayList<Serie>
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas y base de datos
        db = Firebase.firestore
        recyclerView = findViewById(R.id.recyclerViewSeries)
        progressBar = findViewById(R.id.progressBar)
        seriesList = ArrayList()
        adapter = SeriesAdapter(seriesList)

        // Configurar RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Cargar los datos desde Firebase
        loadSeriesData()
    }

    private fun loadSeriesData() {
        progressBar.visibility = View.VISIBLE

        db.collection("series")
            .get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    val serie = document.toObject(Serie::class.java)
                    seriesList.add(serie)
                }
                adapter.notifyDataSetChanged()
                progressBar.visibility = View.GONE
            }
            .addOnFailureListener { exception ->
                progressBar.visibility = View.GONE
                Toast.makeText(this, "Error al cargar datos: ${exception.message}", Toast.LENGTH_SHORT).show()
            }
    }
}