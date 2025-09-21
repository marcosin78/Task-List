package com.example.listadetareas;


import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONException;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class MainActivity2 extends Activity {


    private static final String PREFS_NAME = "MyTask";
    private static final String KEY_TASK_JSON = "MyTask";

    private SharedPreferences prefs;


    private boolean isEditing = false;
    private int editingPosition = -1;

    private ImageButton addTaskButton;
    private RecyclerView recyclerView;
    private LinearLayout linearLayout;
    private Button confirmTaskButton;
    private EditText editTaskText;

    //Crear lista y adapter
    List<String> taskList=new ArrayList<>();
    TaskAdapter adapter = new TaskAdapter(taskList);


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);


        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        //Declarar objetos
        addTaskButton = findViewById(R.id.addTaskButton);
        recyclerView = findViewById(R.id.taskRecyclerView);
        linearLayout = findViewById(R.id.inputContainer);
        confirmTaskButton = findViewById(R.id.confirmTaskButton);
        editTaskText = findViewById(R.id.editTaskText);

        //Configuracion del RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);


        //SHARED PREFERENCES
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME,MODE_PRIVATE);
        String taskJson = prefs.getString(KEY_TASK_JSON,null);
        Gson gson = new Gson();

        if (taskJson != null && !taskJson.isEmpty()) {
            Type type = new TypeToken<ArrayList<String>>(){}.getType();
            List<String> saved = gson.fromJson(taskJson, type);
            if (saved != null) {
                taskList.addAll(saved);
                adapter.notifyDataSetChanged();
            }
        }

        //EN PROCESO

        ItemTouchHelper.SimpleCallback swipeCallback =
                new ItemTouchHelper.SimpleCallback(
                        ItemTouchHelper.UP | ItemTouchHelper.DOWN,   // dragDirs (solo arriba/abajo)
                        ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT // swipeDirs (izq/dcha)
                ) {
                    @Override
                    public boolean onMove(@NonNull RecyclerView rv,
                                          @NonNull RecyclerView.ViewHolder vh,
                                          @NonNull RecyclerView.ViewHolder target) {

                        int fromPosition = vh.getAdapterPosition();
                        int toPosition = target.getAdapterPosition();

                        // Mover el elemento en la lista
                        Collections.swap(taskList, fromPosition, toPosition);

                        // Notificar al adaptador del movimiento
                        adapter.notifyItemMoved(fromPosition, toPosition);

                        // Guardar cambios en SharedPreferences
                        SharedPreferences.Editor editor = prefs.edit();
                        editor.putString(KEY_TASK_JSON, gson.toJson(taskList));
                        editor.apply();

                        return true; // indicamos que el movimiento se procesó
                    }

                    @Override
                    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                        // Logica de borrado

                            int position = viewHolder.getAdapterPosition();

                                if(direction==ItemTouchHelper.RIGHT){
                                taskList.remove(position);
                                adapter.notifyItemRemoved(position);


                                    // 2️⃣ Guardar la lista actualizada en SharedPreferences
                                    SharedPreferences.Editor editor = prefs.edit();
                                    editor.putString(KEY_TASK_JSON, gson.toJson(taskList));
                                    editor.apply();

                                }else if(direction == ItemTouchHelper.LEFT){

                            //Cuando se desliza a la izquierda se inicia las variables para editar

                                    editingPosition = viewHolder.getAdapterPosition();
                                    isEditing = true;

                                    linearLayout.setVisibility(View.VISIBLE);

                                    editTaskText.setText(taskList.get(editingPosition));

                        }
                    }
                };
        new ItemTouchHelper(swipeCallback).attachToRecyclerView(recyclerView);

        addTaskButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                linearLayout.setVisibility(View.VISIBLE);

            }
        });

        //Boton que se encarga de confirmar el editText
        confirmTaskButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String taskName;
                taskName = editTaskText.getText().toString().trim();

                if(isEditing){

                    // Estamos editando → reemplazar en la lista
                    taskList.set(editingPosition, taskName);
                    adapter.notifyItemChanged(editingPosition);

                    // Reiniciar flags
                    isEditing = false;
                    editingPosition = -1;

                }else{

                    adapter.addTask(taskName);

                }

                // Guardar la lista actualizada en SharedPreferences

                SharedPreferences.Editor editor = prefs.edit();
                editor.putString(KEY_TASK_JSON, gson.toJson(taskList));
                editor.apply();

                //Esconder teclado y LinearLayout

                linearLayout.setVisibility(View.GONE);
                editTaskText.setText("");
                hideKeyboard(view);

            }
        });

    }

    //Funcion para esconder el teclado

    private void hideKeyboard(View view){
        InputMethodManager imm = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

}
