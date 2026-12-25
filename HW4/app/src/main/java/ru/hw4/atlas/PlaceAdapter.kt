package ru.hw4.atlas

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.hw4.atlas.databinding.ItemPlaceBinding
import java.text.SimpleDateFormat
import java.util.Locale

class PlaceAdapter : ListAdapter<Place, PlaceAdapter.Holder>(Diff) {
    private val dateFormat = SimpleDateFormat("d MMMM yyyy", Locale("ru", "RU"))

    class Holder(val binding: ItemPlaceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val inflater = LayoutInflater.from(parent.context)
        return Holder(ItemPlaceBinding.inflate(inflater, parent, false))
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val place = getItem(position)
        with(holder.binding) {
            thumbnail.setImageResource(place.image)
            title.text = place.title
            date.text = dateFormat.format(place.date)
            placeId.text = root.context.getString(R.string.place_id, place.id)
        }
    }

    private object Diff : DiffUtil.ItemCallback<Place>() {
        override fun areItemsTheSame(oldItem: Place, newItem: Place) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Place, newItem: Place) = oldItem == newItem
    }
}
