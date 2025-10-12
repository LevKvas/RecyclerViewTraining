package com.example.recyclerview

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {
    // data
    private val items = listOf(
        ItemsAdapter.Item("Element 1", R.drawable.home),
        ItemsAdapter.Item("Element 2", R.drawable.user),
        ItemsAdapter.Item("Element 3", R.drawable.envelope),
        ItemsAdapter.Item("Element 4", R.drawable.phone_call),
        ItemsAdapter.Item("Element 5", R.drawable.search),
        ItemsAdapter.Item("Element 6", R.drawable.home_fill),
        ItemsAdapter.Item("Element 7", R.drawable.globe),
        ItemsAdapter.Item("Element 8", R.drawable.settings),
        ItemsAdapter.Item("Element 9", R.drawable.heart),
        ItemsAdapter.Item("Element 10", R.drawable.users_alt),
        ItemsAdapter.Item("Element 11", R.drawable.menu_burger),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // setting Toolbar
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // find ListView and setting adapter
        val listView: ListView = findViewById(R.id.ItemsList)
        val adapter = ItemsAdapter(this, items)
        listView.adapter = adapter
    }
}