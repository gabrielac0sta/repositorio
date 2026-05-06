package com.example.myapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ListView lv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        lv=findViewById(R.id.listView);

        //recuperar dados darasource
        PlanetaController pcontroller=new PlanetaController();

        ArrayAdapter<> adaptador= new ArrayAdapter(
                this,
                //xml com texto e img
                pcontroller.listaPlanetas();
        )

        tv.setAdapter(adaptador);
    }
}