package com.example.belajarandroid_10pplg2_savwicak;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.belajarandroid_10pplg2_savwicak.databinding.ActivityListGamesBinding;

import java.util.ArrayList;

public class ListGames extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_games);

        recyclerView = (RecyclerView) findViewById(R.id.rvListGames);

        ArrayList<GameModel> listDataGames = new ArrayList<>();

        GameModel game1 =
            new GameModel(
                "https://upload.wikimedia.org/wikipedia/en/2/29/PG_Vanquish_box_artwork.png",
                "Vanquish",
                "2010",
                "Players control Sam Gideon, a DARPA agent armed with the Augmented Reaction Suit. If the player takes too much damage, the suit will automatically enter Augmented Reaction (AR) mode. AR mode increases Sam's reflexes tenfold, essentially slowing down time for Sam to evade attacks. The player can also manually enter AR mode by holding down the aim button while evading, sliding, or vaulting over cover, allowing the player to target enemies (and their weak spots) easily. ",
                    "Shooter"
            );
        GameModel game2 =
                new GameModel(
                        "https://cdn1.epicgames.com/salesEvent/salesEvent/EGS_RiseoftheTombRaider20YearCelebration_CrystalDynamics_S2_1200x1600-a73f93bb560142e08d56db4c2bfdb03c",
                        "Rise Of The Tomb Rider",
                        "2015",
                        "Rise of the Tomb Raider is a third-person action-adventure game in which players control Lara Croft, who is on a quest to discover the legendary city of Kitezh. Combat is a major gameplay mechanic; Lara has a large variety of weapons at her disposal (including assault rifles, shotguns, and pistols), some of which have an alternate firing mode.[1] Players may also utilize stealth to progress through portions of the game, using bows and arrows to take out enemies, creating distractions to draw enemy attention away from Lara, or hiding in bushes to evade enemies. ",
                        "Adventure"
                );
        GameModel game3 =
                new GameModel(
                        "https://upload.wikimedia.org/wikipedia/en/5/59/Hello_Neighbor_Cover_Art.jpg",
                        "Hello Neighbour",
                        "2017",
                        "In Hello Neighbor, the player character has moved into an old house across the street from a mysterious neighbor who is behaving abnormally and seems to be keeping a secret in his basement. The player's task is to find the details and brutal secrets of the neighbor's house and solve a series of puzzles to collect the item(s) needed to unlock and access his basement.",
                        "Adventure"
                );
        GameModel game4 =
                new GameModel(
                        "https://preview.redd.it/do-you-prefer-kirbys-adventure-or-kirby-nightmare-in-v0-2viphkruwjeg1.png?width=600&format=png&auto=webp&s=873ca9e97a21ec556006f871900a33c5a437052e",
                        "Kirby Nightmare In Dream Land",
                        "2002",
                        "Kirby: Nightmare in Dream Land is an action platformer where the player takes control of Kirby: the powerful little pink hero of Dream Land whose main claim to fame is his ability to inhale his enemies and gain their powers. ",
                        "2D Platformer"
                );
        GameModel game5 =
                new GameModel(
                        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQw4gnlqYE2m_wkmVcNL_S2KR_CRFvZhBp77k6Hs8DC3vhasJNKgbcUyYxioFGBqi9CUUR2tA&s=10",
                        "Resident Evil 2 Remake",
                        "2019",
                        "Resident Evil 2 is a survival horror third person shooter game – unlike the remake of the first game, which sought to update and improve the original experience, this remake reimagines the gameplay and story for modern audiences.",
                        "Horror"
                );

        listDataGames.add(game1);
        listDataGames.add(game2);
        listDataGames.add(game3);
        listDataGames.add(game4);
        listDataGames.add(game5);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adaptor_list_games adaptor = new adaptor_list_games(listDataGames, game -> {
            Intent in = new Intent(ListGames.this, detailGames.class);
            in.putExtra("name", game.getNameGame());
            in.putExtra("release", game.getRealesedGame());
            in.putExtra("detail", game.getDetailGame());
            in.putExtra("image", game.getImgGame());
            in.putExtra("genre", game.getGenreGame());

            startActivity(in);
        });

        recyclerView.setAdapter(adaptor);
    }
}