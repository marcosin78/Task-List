package com.example.listadetareas;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import android.util.TypedValue;

public class MainActivity extends AppCompatActivity {

        private ImageButton botonMenu;
        private ImageButton botonAñadirTarea;
        private DrawerLayout drawerLayout;
        private LinearLayout menuLayout;
        private int contador = 0;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);

            setContentView(R.layout.activity_main);

            botonMenu = findViewById(R.id.botonMenuPrincipal);
            botonAñadirTarea = findViewById(R.id.botonAdd);
            drawerLayout = findViewById(R.id.drawerLayout);
            menuLayout = findViewById(R.id.menuLayout);


            if (drawerLayout.isOpen()) {

                Log.i("MainActivity", "DrawerLayout abierto" );

            }else{

                Log.i("MainActivity", "DrawerLayout cerrado" );

            }

            botonMenu.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    Intent intent = new Intent(com.example.listadetareas.MainActivity.this, MainActivity2.class);

                    startActivity(intent);
                }

            });
            botonAñadirTarea.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    addNewImageButton();

                    //ImageButton newBtn = new ImageButton(MainActivity.this);

                    Log.i("MainActivity", "addNewImageButton: creando botón número " + contador);


                }
            });
        }
        private void addNewImageButton(){


            //Logica de añadir mas botones

            contador++;

            ImageButton newBtn = new ImageButton(this);
            newBtn.setId(View.generateViewId());

            // Tamaño/parametros: aquí lo dejamos match_parent en ancho (rellena menú) y wrap_content en alto
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, dpToPx(8), 0, 0); // margen superior 8dp
            newBtn.setLayoutParams(lp);

            // Apariencia
            newBtn.setImageResource(R.drawable.add_button); // tu drawable
            newBtn.setAdjustViewBounds(true);
            newBtn.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            newBtn.setContentDescription("Botón dinámico " + contador);

            // Añadir al LinearLayout del menú
            menuLayout.addView(newBtn);

        }

    private int dpToPx(int dp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, dp, getResources().getDisplayMetrics());
    }


    // ------- (Opcional) guardar cantidad de botones al rotar pantalla -------
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("contador", contador);
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        int saved = savedInstanceState.getInt("contador", 0);
        // recrea la misma cantidad de botones (si ya estaban creados, cuidado con duplicados)
        for (int i = 0; i < saved; i++) {
            addNewImageButton();
        }
    }

}