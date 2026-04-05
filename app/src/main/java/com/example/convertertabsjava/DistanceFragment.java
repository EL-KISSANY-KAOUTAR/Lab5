package com.example.convertertabsjava;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DistanceFragment extends Fragment {

    RadioGroup Distan;
    RadioButton KmTooMiles, MilessTooKm;
    EditText DistanInput;
    Button ConverterDistan;
    TextView DistanResultt;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View viewer = inflater.inflate(R.layout.fragment_distance, container, false);

        Distan = viewer.findViewById(R.id.Ddist);
        KmTooMiles = viewer.findViewById(R.id.KmmToMiles);
        MilessTooKm = viewer.findViewById(R.id.MmilesToKm);
        DistanInput = viewer.findViewById(R.id.DdistInput);
        ConverterDistan = viewer.findViewById(R.id.CconvertDist);
        DistanResultt = viewer.findViewById(R.id.DdistResult);

        ConverterDistan.setOnClickListener(v -> {
            String input = DistanInput.getText().toString();
            if (TextUtils.isEmpty(input)) {
                Toast.makeText(getContext(), "Veuillez entrer une valeur", Toast.LENGTH_SHORT).show();
                return;
            }

            double valeurr = Double.parseDouble(input);
            double reesultat;

            if (KmTooMiles.isChecked())
                reesultat = valeurr * 0.6214;
            else
                reesultat = valeurr / 0.6214;

            DistanResultt.setText("Résultat : " + String.format("%.2f", reesultat));
        });

        return viewer;
    }
}
