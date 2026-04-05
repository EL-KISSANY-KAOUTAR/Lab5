package com.example.convertertabsjava;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }

    @NonNull
    @Override
    public Fragment createFragment(int positionnn) {
        if (positionnn == 0)
            return new TempFragment();   // le premierrr ongletttt
        else
            return new DistanceFragment(); // le deuxièmeee ongletttt
    }

    @Override
    public int getItemCount() {
        return 2; // Le total d’onglets
    }
}

