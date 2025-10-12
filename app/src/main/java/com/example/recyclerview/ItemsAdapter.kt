package com.example.recyclerview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class ItemsAdapter(
    context: Context,
    private val items: List<Item>
) : ArrayAdapter<ItemsAdapter.Item>(context, 0, items) {

    data class Item(
        val name: String,
        val iconResId: Int
    )

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.each_iter, parent, false)

        val item = getItem(position)
        val iconImageView = view.findViewById<ImageView>(R.id.iconImageView)
        val nameTextView = view.findViewById<TextView>(R.id.NameTextView)

        item?.let {
            iconImageView.setImageResource(it.iconResId)
            nameTextView.text = it.name
        }

        return view
    }
}