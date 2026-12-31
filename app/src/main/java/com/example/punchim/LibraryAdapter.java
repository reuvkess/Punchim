package com.example.punchim;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class LibraryAdapter extends RecyclerView.Adapter<LibraryAdapter.ViewHolder> {
    private ArrayList<Song> mData;
    public LibraryAdapter(ArrayList<Song> data) {
        mData = data;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public final ImageView song_image;
        public final TextView song_name;
        public final TextView song_artist;
        public final TextView song_album;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            song_image = itemView.findViewById(R.id.song_img);
            song_name = itemView.findViewById(R.id.song_name);
            song_artist = itemView.findViewById(R.id.song_artist);
            song_album = itemView.findViewById(R.id.song_album);
        }
    }

    @NonNull
    @Override
    public LibraryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.song_layout, parent, false);
        ViewHolder viewHolder = new ViewHolder(view);
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(view.getContext(), SongActivity.class);
                view.getContext().startActivity(intent);
            }
        });
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull LibraryAdapter.ViewHolder holder, int position) {
        Song song = mData.get(position);
        holder.song_name.setText(song.getName());
        holder.song_artist.setText(song.getArtist());
        holder.song_album.setText(song.getAlbum());
        holder.song_image.setImageResource(R.drawable.rp4);
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }
}
