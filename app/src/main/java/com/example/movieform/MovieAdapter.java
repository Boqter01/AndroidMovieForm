package com.example.movieform;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    public interface OnMovieClickListener {
        void onMovieClick(Movie movie);
    }

    private final List<Movie> movieList;
    private final OnMovieClickListener listener;

    public MovieAdapter(List<Movie> movieList, OnMovieClickListener listener) {
        this.movieList = movieList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);

        holder.imgPoster.setImageResource(movie.getPosterResId());
        holder.tvRating.setText(String.format(Locale.getDefault(), "%.1f", movie.getRating()));
        holder.tvTitle.setText(movie.getTitle());
        holder.tvYear.setText(String.valueOf(movie.getYear()));
        holder.tvDuration.setText(movie.getDurationMinutes() + " Minutes");
        holder.tvAgeRating.setText(movie.getAgeRating());
        holder.tvGenre.setText(movie.getGenre());
        holder.tvCategory.setText(movie.getCategory());

        holder.tvBadge.setText(movie.getBadge());
        if (Movie.TYPE_FREE.equalsIgnoreCase(movie.getBadge())) {
            holder.tvBadge.setBackgroundResource(R.drawable.bg_badge_free);
        } else {
            holder.tvBadge.setBackgroundResource(R.drawable.bg_badge_premium);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onMovieClick(movie);
        });
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPoster;
        TextView tvRating, tvBadge, tvTitle, tvYear, tvDuration, tvAgeRating, tvGenre, tvCategory;

        MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPoster = itemView.findViewById(R.id.imgPoster);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvBadge = itemView.findViewById(R.id.tvBadge);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvYear = itemView.findViewById(R.id.tvYear);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvAgeRating = itemView.findViewById(R.id.tvAgeRating);
            tvGenre = itemView.findViewById(R.id.tvGenre);
            tvCategory = itemView.findViewById(R.id.tvCategory);
        }
    }
}