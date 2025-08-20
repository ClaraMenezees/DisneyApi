package com.example.disney_api

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.disney_api.disneyapi.API_cliente
import com.example.disney_api.disneyapi.Disney_response
import com.squareup.picasso.Picasso
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var nameTextView: TextView
    private lateinit var imageView: ImageView
    private lateinit var carregarButton: Button
    private lateinit var buscarIdButton: Button
    private lateinit var idEditText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nameTextView = findViewById(R.id.character_name_text_view)
        imageView = findViewById(R.id.disney_image_view)
        carregarButton = findViewById(R.id.carregar_button)
        buscarIdButton = findViewById(R.id.buscar_id_button)
        idEditText = findViewById(R.id.id_edit_text)

        carregarButton.setOnClickListener {
            val randomId = (1..750).random()
            buscarPersonagem(randomId)
        }

        buscarIdButton.setOnClickListener {
            val id = idEditText.text.toString().toIntOrNull()
            if (id != null && id > 0) {
                buscarPersonagem(id)
            } else {
                Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun buscarPersonagem(id: Int) {
        val call = API_cliente.instance.getDisney(id)
        call.enqueue(object : Callback<Disney_response> {
            override fun onResponse(call: Call<Disney_response>, response: Response<Disney_response>) {
                if (response.isSuccessful) {
                    val personagem = response.body()?.data

                    if (personagem != null) {
                        nameTextView.text = personagem.name
                        Picasso.get().load(personagem.imageUrl).into(imageView)
                    } else {
                        Toast.makeText(this@MainActivity, "Personagem não encontrado", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Erro na resposta da API", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Disney_response>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Erro: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
