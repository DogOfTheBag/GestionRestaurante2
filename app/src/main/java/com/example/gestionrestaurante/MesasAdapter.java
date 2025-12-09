package com.example.gestionrestaurante;

import android.content.Context;
import android.speech.RecognizerIntent;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
// la clase normal del Recyclcer view, nada nuevo, todo adaptado para el ejercicio actual
public class MesasAdapter extends RecyclerView.Adapter<MesasAdapter.MesaViewHolder> {
    private ArrayList<Mesa> listaMesas;
    private LayoutInflater inflater;

   /*la interfaz del listener, que basicamente luego haremos en el MainActivity*/
    public interface OnMesaClickListener{
        void onMesaClick(Mesa mesa, int position);
    }

    private OnMesaClickListener listener;

    public MesasAdapter(Context context, ArrayList<Mesa> listaMesas, OnMesaClickListener listener) {
        this.listaMesas = listaMesas;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public MesaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View itemView = inflater.inflate(R.layout.layout_item, parent, false);
        return new MesaViewHolder(itemView);
    }

    /*Basicamente este bloque de codigo lo usamos para hacer el listener de las mesas*/
    public void onBindViewHolder(@NonNull MesaViewHolder holder, int position){
        //cogemos la mesa que ha clickado el user con la posicion del seleccionado
        Mesa mesa = listaMesas.get(position);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            /*Comprobamos si existe la posicion de la vista seleccionada, y hacemos el listener marcado en la interfaz*/
            public void onClick(View v) {
                int pos = holder.getBindingAdapterPosition();
                if(pos != RecyclerView.NO_POSITION)
                    listener.onMesaClick(listaMesas.get(pos), pos);
            }
        });

        //si no metiesemos mas texto el getPlatos y la cuenta deberia llevar toString
        holder.txtNombre.setText(mesa.getNombre());
        holder.txtMesaPlatos.setText("Platos: " + mesa.getNumPlatos());
        holder.txtMesaTotal.setText(String.format("Total: %.2f €", mesa.getCuentaTotal()));

    }

    @Override
    public int getItemCount() {
        return listaMesas.size();
    }
        //lo que luego representaremos en el listado de mesas, el nombre, cuenta y numPlatos
    public class MesaViewHolder extends RecyclerView.ViewHolder{
        TextView txtNombre, txtMesaPlatos, txtMesaTotal;
        public MesaViewHolder(@NonNull View itemView){
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtMesaNombre);
            txtMesaPlatos = itemView.findViewById(R.id.txtMesaPlatos);
            txtMesaTotal = itemView.findViewById(R.id.txtMesaTotal);
        }
    }
}
