package com.example.punchim;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Library extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_library);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("Song 1", "Artist 1", "Album 1"));
        songs.add(new Song("Song 2", "Artist 2", "Album 2"));
        songs.add(new Song("Song 3", "Artist 3", "Album 3"));
        songs.add(new Song("Song 4", "Artist 4", "Album 4"));
        songs.add(new Song("Song 5", "Artist 5", "Album 5"));
        songs.add(new Song("Song 6", "Artist 6", "Album 6"));
        LibraryAdapter adapter = new LibraryAdapter(songs);
        RecyclerView recyclerView = findViewById(R.id.songsRecyclerView);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

    }
}