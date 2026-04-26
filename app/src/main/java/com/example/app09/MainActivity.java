package com.example.app09;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar topAppBar = findViewById(R.id.topAppBar);
        setSupportActionBar(topAppBar);
    }

    public void Seleccion(View view) {
        int id = view.getId();

        if (id == R.id.imageViewStrawberries1 || id == R.id.imageViewStrawberries2) {
            Toast.makeText(this, "Strawberry", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.imageViewApples || id == R.id.imageViewApples2) {
            Toast.makeText(this, "Apple", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.imageViewPineapples || id == R.id.imageViewPineapples2) {
            Toast.makeText(this, "Pineapple", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.imageViewWatermelons || id == R.id.imageViewWatermelons2) {
            Toast.makeText(this, "Watermelon", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.imageViewBananas) {
            Toast.makeText(this, "Banana", Toast.LENGTH_SHORT).show();
        }
    }
}
