package com.rafael.zoobotnicapampulha

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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
        ///Telefonar
        val btnTelefone = findViewById<Button>(R.id.btnTelefonar)

        btnTelefone.setOnClickListener { v ->
            val ligar = Intent(Intent.ACTION_DIAL)
            ligar.data = Uri.parse("tel:3134298750")
            startActivity(ligar)
        }

        ///Abrir maps

        val btnMaps = findViewById<Button>(R.id.btnMapa)
        btnMaps.setOnClickListener { v ->
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("geo:0,0?q=Zoologico Belo Horizonte")
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        }

        ///Tela "Sobre o Zoologico"

        val btnSobre = findViewById<Button>(R.id.btnSobre)

        btnSobre.setOnClickListener { v ->

            val intent = Intent(this, sobre::class.java)
            startActivity(intent)
        }

        ///Tela "Tela do aquario"
        val btnAquario  = findViewById<Button>(R.id.btnAquario)

        btnAquario.setOnClickListener { v ->

            val intent = Intent(this, Aquario::class.java)
            startActivity(intent)
        }


        ///Tela "Tela do Borboletario"
        val btnBorboleta  = findViewById<Button>(R.id.btnBorboleta)

        btnBorboleta.setOnClickListener { v ->

            val intent = Intent(this, borboletario::class.java)
            startActivity(intent)
        }

        ///Tela "Tela da casa dos repteis"
        val btnrepteis  = findViewById<Button>(R.id.btnRepteis)

        btnrepteis.setOnClickListener { v ->

            val intent = Intent(this, repteis::class.java)
            startActivity(intent)
        }


    }
}
