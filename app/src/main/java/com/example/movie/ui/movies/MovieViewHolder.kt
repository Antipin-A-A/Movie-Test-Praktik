package com.example.movie.ui.movies

import android.annotation.SuppressLint
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movie.R
import com.example.movie.domain.modeles.Movie


class MovieViewHolder(
    parent: ViewGroup,
    // 4
   /* private val clickListener: MoviesAdapter.MovieClickListener*/
) :
    RecyclerView.ViewHolder(
        LayoutInflater.from(parent.context)
        .inflate(R.layout.list_item_movie, parent, false)) {

    private var cover: ImageView = itemView.findViewById(R.id.cover)
    var title: TextView = itemView.findViewById(R.id.title)
    var description: TextView = itemView.findViewById(R.id.description)
    // 1
 /*   private var inFavoriteToggle: ImageView = itemView.findViewById(R.id.favorite)*/

    fun bind(movie: Movie) {
        Glide.with(itemView)
            .load(movie.image)
            .into(cover)

        title.text = movie.title
        description.text = movie.description
        // 2
/*        inFavoriteToggle.setImageDrawable(getFavoriteToggleDrawable(movie.inFavorite))

        // 5
        itemView.setOnClickListener { clickListener.onMovieClick(movie) }
        // 6
        inFavoriteToggle.setOnClickListener { clickListener.onFavoriteToggleClick(movie)}*/
    }
    // 3
    @SuppressLint("UseCompatLoadingForDrawables")
    private fun getFavoriteToggleDrawable(inFavorite: Boolean): Drawable? {
        return itemView.context.getDrawable(
            if(inFavorite) R.drawable.active_favorite else R.drawable.inactive_favorite
        )
    }
}