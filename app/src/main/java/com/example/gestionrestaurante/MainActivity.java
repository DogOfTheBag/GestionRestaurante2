package com.example.gestionrestaurante;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerMesa;
    private ArrayList<Plato> platos;
    private ArrayList<Mesa> mesas;
    private final int NUM_MESAS = 5;

    private MesasAdapter adapter;


    /*Hacemos estas dos variables para despues usarlas de referencia en la actividad de cada mesa
    * esto es basicamente una copia de las mesas y el menu de platos que luego le pasaremos a la otra actividad
    * para mantener datos correctamente*/
    public static ArrayList<Mesa> mesasGlobal;
    public static ArrayList<Plato> menuGlobal;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        platos = new ArrayList<>();
        mesas  = new ArrayList<>();

        menuGlobal = platos;
        mesasGlobal = mesas;


        platos.add(new Plato("Risotto de setas", "Risotto de arroz con una base de setas y caldo de verdura", 16.95));
        platos.add(new Plato("Rigatoni Alfredo", "Rigatoni al dente bañado en una salsa Alfredo tradicional", 14.95));
        platos.add(new Plato("Gnocchis a la boloñesa", "Gnocchis caseros bañadas en una salsa boloñesa tradicional de Boloña", 15.95));
        platos.add(new Plato("Raviolis de rabo de toro con salsa de crema y setas", "Raviolis hechos y rellenados a mano con una salsa suave de setas y crema", 13.95));
        platos.add(new Plato("Cacio e Pepe", "Spaghetti acompañado de una salsa cremosa de queso parmesano y pimienta negra recien molida", 12.95));
        platos.add(new Plato("Spaguetti Carbonara", "El orgullo de Italia, " +
                "Spagetti bañado en una salsa de parmesano, huevo y pimienta, acompañado con Guanciale dorado en la sartén", 15.95));

        recyclerMesa = findViewById(R.id.recyclerMesas);


        for (int i = 0; i < NUM_MESAS; i++) {
            mesas.add(new Mesa("Mesa" + (i + 1), platos, 10));
        }

        /*aqui hacemos el listener de la interfaz del mesasAdapter, donde hacemos el intent,
        * le pasamos el indice de la mesa seleccionada, y dependiendo de la mesa que seleccionamos
        * manejamos una u otra*/
        adapter = new MesasAdapter(this, mesas, (mesa, pos) -> {
            Intent intent = new Intent(this, MesaActivity.class);
            intent.putExtra("indiceMesa", pos);
            startActivity(intent);
        });

        recyclerMesa.setAdapter(adapter);
    }

    /*esta funcion onResume basicamente nos permite recuperar la información de la MainActivity una vez salimos de
    * la pantalla de la mesa. De normal, al volver de la otra actividad, no se habria guardado ningun cambio y estaria
    * todo a 0
    *  el notifyDataSetChanged hace que todo se vuelva a pintar en la actividad, de forma que se actualizan los datos al volver*/
    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}