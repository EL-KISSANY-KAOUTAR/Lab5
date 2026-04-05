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

public class TempFragment extends Fragment {

    RadioGroup Temp;
    RadioButton CtoF, FtoC;
    EditText TempInput;
    Button ConvertTemp;
    TextView TempResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View viewww = inflater.inflate(R.layout.fragment_temp, container, false);

        Temp = viewww.findViewById(R.id.Temper);
        CtoF = viewww.findViewById(R.id.CtooF);
        FtoC = viewww.findViewById(R.id.FtooC);
        TempInput = viewww.findViewById(R.id.TemperInput);
        ConvertTemp = viewww.findViewById(R.id.ConverttTemp);
        TempResult = viewww.findViewById(R.id.TemperResult);

        ConvertTemp.setOnClickListener(v -> {
            String input = TempInput.getText().toString();
            if (TextUtils.isEmpty(input)) {
                Toast.makeText(getContext(), "Veuillez entrer une valeur", Toast.LENGTH_SHORT).show();
                return;
            }

            double value = Double.parseDouble(input);
            double Resultt;

            if (CtoF.isChecked())
                Resultt= (1.8 * value) + 32;
            else
                Resultt = (value - 32) / 1.8;

            TempResult.setText("Donc voici le résultat : " + String.format("%.2f", Resultt));
        });

        return viewww;
    }
}
