package com.example.lab2; // adapte le package si nécessaire

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText surfaceInput, piecesInput;
    private CheckBox piscineCheckbox;
    private TextView resultView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        surfaceInput = findViewById(R.id.input_surface);
        piecesInput = findViewById(R.id.input_pieces);
        piscineCheckbox = findViewById(R.id.checkbox_piscine);
        resultView = findViewById(R.id.result);

        Button buttonCalcul = findViewById(R.id.button_calcul);
        buttonCalcul.setOnClickListener(v -> calculer());
    }

    private void calculer() {
        String surfaceStr = surfaceInput.getText().toString().trim();
        String piecesStr = piecesInput.getText().toString().trim();

        // Vérification des champs vides
        if (surfaceStr.isEmpty()) {
            Toast.makeText(this, "Veuillez saisir la surface.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (piecesStr.isEmpty()) {
            Toast.makeText(this, "Veuillez saisir le nombre de pièces.", Toast.LENGTH_SHORT).show();
            return;
        }

        double surface;
        int pieces;
        try {
            surface = Double.parseDouble(surfaceStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Surface invalide.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            pieces = Integer.parseInt(piecesStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nombre de pièces invalide.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (surface < 0 || pieces < 0) {
            Toast.makeText(this, "Les valeurs doivent être positives.", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean piscine = piscineCheckbox.isChecked();

        // Calcul des impôts (Règles du TP)
        double impotBase = surface * 2.0;
        double supplement = pieces * 50.0 + (piscine ? 100.0 : 0.0);
        double total = impotBase + supplement;

        // Affichage avec 2 décimales
        String result = String.format(
                "Impôt de base : %.2f DH\nimpôt supplémentaire : %.2f DH\nimpôt Total : %.2f DH",
                impotBase, supplement, total);
        resultView.setText(result);
    }
}
