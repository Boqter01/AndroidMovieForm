package com.example.movieform;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ListMoviesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_movies);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerMovies);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Movie> movies = buildMovieList();
        MovieAdapter adapter = new MovieAdapter(movies, movie ->
                Toast.makeText(this, movie.getTitle(), Toast.LENGTH_SHORT).show());
        recyclerView.setAdapter(adapter);
    }

    // Replace the drawable ids (R.drawable.poster_x) with your own poster images.
    private List<Movie> buildMovieList() {
        List<Movie> list = new ArrayList<>();

        list.add(new Movie(R.drawable.poster_spiderman, "Spider-Man No Way..", 4.5f,
                Movie.TYPE_PREMIUM, 2021, 148, "PG-13", "Action", "Movie"));

//        list.add(new Movie(R.drawable.poster_riverdale, "Riverdale", 4.5f,
//                Movie.TYPE_FREE, 2021, 148, "PG-13", "Action", "Movie"));
//
//        list.add(new Movie(R.drawable.poster_life_of_pi, "Life of PI", 4.5f,
//                Movie.TYPE_PREMIUM, 2021, 148, "PG-13", "Action", "Movie"));
//
//        list.add(new Movie(R.drawable.poster_jungle_waiting, "The Jungle Waiting", 4.5f,
//                Movie.TYPE_PREMIUM, 2021, 148, "PG-13", "Action", "Movie"));

        return list;
    }
}