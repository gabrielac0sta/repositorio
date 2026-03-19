package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button b;
    int cont = 0;
    EditText edMin,edMax;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edMin = findViewById(R.id.edMin);
        edMax = findViewById(R.id.edMax);

        TextView tv = findViewById(R.id.TextView);
        b= findViewById(R.id.button);
        b.setOnClickListener(v -> {

            String minStr = edMin.getText().toString();
            String maxStr = edMax.getText().toString();

            if (minStr.isEmpty()){
                edMin.setError("informe o valor minimo");
                return;
            }
            if (maxStr.isEmpty()){
                edMax.setError("informe o valor maximo");
                return;
            }

            int min = Integer.parseInt(edMin.getText().toString());
            int max = Integer.parseInt(edMax.getText().toString());

            Random random = new Random();
            int r = random.nextInt(min,max);

            tv.setText(Integer.toString(r));
        });

    }
}