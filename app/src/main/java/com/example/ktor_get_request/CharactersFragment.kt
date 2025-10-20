package com.example.ktor_get_request

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.ktor_get_request.databinding.FragmentCharactersBinding
import com.example.ktor_get_request.model.RecyclerCharactersData
import com.example.ktor_get_request.ui.adapters.CharactersAdapter

class CharactersFragment : Fragment() {

    private var _binding: FragmentCharactersBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: CharactersAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCharactersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        showLoading() // Показываем загрузку при создании
    }

    private fun setupRecyclerView() {
        adapter = CharactersAdapter()
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.addItemDecoration(
            DividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL)
        )
    }
    // to show loading
    fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerView.visibility = View.GONE
        binding.errorText.visibility = View.GONE
    }

    // to show data
    fun setCharactersData(items: List<RecyclerCharactersData>) {
        binding.progressBar.visibility = View.GONE // hid progress
        binding.recyclerView.visibility = View.VISIBLE // show list
        binding.errorText.visibility = View.GONE
        adapter.submitList(items)
        binding.titleText.text = "Загружено персонажей: ${items.size}"
    }

    // show errors
    fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.recyclerView.visibility = View.GONE
        binding.errorText.visibility = View.VISIBLE
        binding.errorText.text = "Ошибка: $message"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}