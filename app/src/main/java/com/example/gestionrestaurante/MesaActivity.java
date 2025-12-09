package com.example.gestionrestaurante;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/*Aqui en esta actividad vamos a hacer basicamente la interfaz que teniamos en el otro ejercicio
* de botones de agregar (que saque en este caso el menú de platos), eliminar y los textviews que se actualicen*/
public class MesaActivity extends AppCompatActivity {
    private Mesa mesa;
    private TextView txtTituloMesa, txtNumPlatos, txtCuenta;
    private Button botonAñadir, botonEliminar, botonVolver;


    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mesa);

        txtTituloMesa = findViewById(R.id.txtTituloMesa);
        txtNumPlatos = findViewById(R.id.txtNumPlatosMesa);
        txtCuenta = findViewById(R.id.txtTotalMesa);
        botonAñadir = findViewById(R.id.btnAñadir);
        botonEliminar = findViewById(R.id.btnEliminar);
        botonVolver = findViewById(R.id.btnVolver);
        //le pasamos el indice de la mesa para que el programa sepa cual coger de la lista

        int indexMesa = getIntent().getIntExtra("indiceMesa",-1);
        //aqui usamos la variable del main de mesasGlobal
        mesa = MainActivity.mesasGlobal.get(indexMesa);

        txtTituloMesa.setText(mesa.getNombre());
        actualizarUI();

        //listeners con metodos auxiliares
        botonAñadir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarMenuPlatos();
            }
        });
        botonEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                eliminarPlato();
            }
        });

        botonVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //finish cierra la actividad y vuelve a la MainActivity
                finish();

            }
        });
    }

    public void actualizarUI() {
        txtNumPlatos.setText("Platos: " + mesa.getNumPlatos());
        //format para que salga decimal con 2 numeros solo
        txtCuenta.setText(String.format("Cuenta total: %.2f €", mesa.getCuentaTotal()));
    }

    public void mostrarMenuPlatos() {
        //si numero invalido de platos, lanzamos toast diciendo que no se puede y chapamos
        if(mesa.getNumPlatos() >= mesa.getMAX_PLATOS()){
            Toast.makeText(this, "Máximo" + mesa.getMAX_PLATOS() + " platos en esta mesa", Toast.LENGTH_SHORT).show();
            return;
        }
        /*basicamente cogemos el menu de platos y pasamos los datos a un array de String, que lo pasaremos a los items
        * que mostrará el alertDialog que saldrá al pulsar el boton*/
        //aqui usamos la variable de menuGlobal del main
        ArrayList<Plato> menu = MainActivity.menuGlobal;
        String[] nombresPlatos = new String[menu.size()];

        for (int i = 0; i < menu.size(); i++) {
            nombresPlatos[i] = menu.get(i).getNombre() + " - " + menu.get(i).getPrecio()+ " €";
        }
        /*Al crear el alertDialog, le pasamos contexto,titulo,,objetos, y el listener del alertdialog donde seleccionaremos
        * el plato elegido, se lo pasamos con la funcion agregarPlato, cambiamos la cuenta y actualizamos UI*/
        new AlertDialog.Builder(this).setTitle("Añadir Plato: ").setItems(nombresPlatos,((dialog, which) -> {
            Plato elegido = menu.get(which);
            mesa.agregarPlato(elegido);
            mesa.setCuentaTotal(mesa.getCuentaTotal() + elegido.getPrecio());
            actualizarUI();
        })).show();
    }

    /*Esto es lo mismo pero cogemos los pedidos de la mesa, comprobamos y luego hacemos el mismo alertDialog para borrar*/
    private void eliminarPlato() {
        ArrayList<Plato> pedidos = mesa.getPedidos();

        if (pedidos.isEmpty()) {
            Toast.makeText(this, "No hay platos para eliminar", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] nombresPedidos = new String[pedidos.size()];

        for (int i = 0; i < pedidos.size(); i++) {
            nombresPedidos[i] = pedidos.get(i).getNombre()+ " - " + pedidos.get(i).getPrecio() + " €";
            nombresPedidos[i] = pedidos.get(i).getNombre()+ " - " + pedidos.get(i).getPrecio() + " €";
        }

        new AlertDialog.Builder(this).setTitle("Eliminar plato").setItems(nombresPedidos, (dialog, which) -> {
                    Plato eliminado = pedidos.get(which);
                    mesa.eliminarPlato(which);
                    mesa.setCuentaTotal(mesa.getCuentaTotal() - eliminado.getPrecio());
                    actualizarUI();
                })
                .show();
    }

}
