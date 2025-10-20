package com.example.ktor_get_request.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ktor_get_request.model.RecyclerCharactersData
import com.example.ktor_get_request.databinding.ForOneCharacterBinding
import com.example.ktor_get_request.databinding.ForOneTitleBinding


class CharactersAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private var items: List<RecyclerCharactersData> = emptyList()

    companion object {
        private const val TYPE_CHARACTER = 0
        private const val TYPE_TITLE = 1 // for title elements
    }

    fun submitList(newItems: List<RecyclerCharactersData>) {
        items = newItems // to update data
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int { // get different items
        return when (items[position]) {
            is RecyclerCharactersData.Item -> TYPE_CHARACTER
            is RecyclerCharactersData.Title -> TYPE_TITLE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_CHARACTER -> { // if it is character
                val binding = ForOneCharacterBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                CharacterViewHolder(binding) //  save ViewHolder for person
            }
            TYPE_TITLE -> { // if it is title
                val binding = ForOneTitleBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                TitleViewHolder(binding)
            }

            else -> throw IllegalArgumentException("Unknown view type: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is RecyclerCharactersData.Item -> (holder as CharacterViewHolder).bind(item)
            is RecyclerCharactersData.Title -> (holder as TitleViewHolder).bind(item)
        }
    }

    override fun getItemCount(): Int = items.size // how many elements to display

    // ViewHolder for character
    class CharacterViewHolder(
        private val binding: ForOneCharacterBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: RecyclerCharactersData.Item) {
            // get each item and save to RecyclerView
            binding.nameTextView.text = item.name
            binding.statusTextView.text = item.status
            binding.speciesTextView.text = item.species
        }
    }

    // ViewHolder for title
    class TitleViewHolder(
        private val binding: ForOneTitleBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: RecyclerCharactersData.Title) {
            // to display on RecyclerView titles
            binding.titleTextView.text = item.text
        }
    }
}