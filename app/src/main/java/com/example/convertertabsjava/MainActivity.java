package com.example.convertertabsjava;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    // Déclaration des composants de l'interface
    TabLayout tabbbLayouttt;
    ViewPager2 viewwwPagerrr;
    ViewPagerAdapter aaadapterrr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Liaison des composants avec le XML
        setContentView(R.layout.activity_main);
        tabbbLayouttt = findViewById(R.id.tabbLayouttt);
        viewwwPagerrr = findViewById(R.id.viewerPager);

        // Création et liaison de l'adaptateur au ViewPager
        aaadapterrr = new ViewPagerAdapter(this);
        viewwwPagerrr.setAdapter(aaadapterrr);

        new TabLayoutMediator(tabbbLayouttt, viewwwPagerrr,
                (tab, position) -> tab.setText(position == 0 ? "Température" : "Distance")
        ).attach();

        // Remplacement de onBackPressed()
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Affichage d'une boîte de dialogue de confirmation avant de quitter
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Quitterrrr")
                        .setMessage("Attention ! Voulez-vous vraiment partir ?")
                        .setPositiveButton("Oui, je suis sûr(e)", (dialog, which) -> finish())
                        .setNegativeButton("Annuler", null)
                        .show();
            }
        });
    }
}