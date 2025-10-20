package com.example.ktor_get_request

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ktor_get_request.databinding.ActivityMainBinding
import com.example.ktor_get_request.model.RecyclerCharactersData
import com.example.ktor_get_request.network.parseJson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var charactersFragment: CharactersFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        charactersFragment = CharactersFragment()

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, charactersFragment)
            .commit()

        loadData()
    }

    private fun loadData() {
        GlobalScope.launch(Dispatchers.IO) { // use Carotene
            try {
                // suspend func
                val characters = parseJson("https://rickandmortyapi.com/api/character")

                withContext(Dispatchers.Main) {
                    val items = characters.map { character ->
                        RecyclerCharactersData.Item(
                            name = character.name,
                            status = character.status,
                            species = character.species
                        )
                    }
                    charactersFragment.setCharactersData(items) // show data
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    charactersFragment.showError(e.message ?: "Неизвестная ошибка") // show error
                }
            }
        }
    }
}