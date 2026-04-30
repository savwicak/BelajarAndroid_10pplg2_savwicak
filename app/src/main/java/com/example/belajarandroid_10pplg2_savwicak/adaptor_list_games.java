package com.example.belajarandroid_10pplg2_savwicak;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class adaptor_list_games extends RecyclerView.Adapter<adaptor_list_games.ViewHolder> {

    private List<GameModel> listGames;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onClick(GameModel game);
    }

    public adaptor_list_games(List<GameModel> listGames, OnItemClickListener listener) {
        this.listGames = listGames;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgGame;
        TextView tvGameName, tvReleaseDate, tvGenreGame;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgGame = itemView.findViewById(R.id.imgGame);
            tvGameName = itemView.findViewById(R.id.tvGameName);
            tvReleaseDate = itemView.findViewById(R.id.tvReleaseDate);
            tvGenreGame = itemView.findViewById(R.id.tvGenre);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_game, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        GameModel game = listGames.get(position);

        holder.tvGameName.setText(game.getNameGame());
        holder.tvReleaseDate.setText(game.getRealesedGame());
        holder.tvGenreGame.setText(game.getGenreGame());

        Glide.with(holder.itemView.getContext())
                .load(game.getImgGame())
                .into(holder.imgGame);

        holder.itemView.setOnClickListener(v -> {
            listener.onClick(game); // FIX
        });
    }

    @Override
    public int getItemCount() {
        return listGames.size();
    }
}