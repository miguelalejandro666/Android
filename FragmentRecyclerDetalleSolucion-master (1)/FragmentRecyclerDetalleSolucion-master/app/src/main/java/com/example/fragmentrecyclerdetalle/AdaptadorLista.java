package com.example.fragmentrecyclerdetalle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AdaptadorLista extends RecyclerView.Adapter<AdaptadorLista.Holder> {

    public interface OnItemClick {
        void click(String texto);
    }

    private String[] datos;
    private OnItemClick callback;

    public AdaptadorLista(String[] datos, OnItemClick callback) {
        this.datos = datos;
        this.callback = callback;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lista, parent, false);
        return new Holder(v, callback);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        holder.bind(datos[position]);
    }

    @Override
    public int getItemCount() {
        return datos.length;
    }

    static class Holder extends RecyclerView.ViewHolder implements View.OnClickListener {

        private TextView tv;
        private OnItemClick callback;
        private String textoActual;

        public Holder(@NonNull View itemView, OnItemClick callback) {
            super(itemView);
            this.callback = callback;

            tv = itemView.findViewById(R.id.tvTexto);

            // El ViewHolder gestiona el clic
            itemView.setOnClickListener(this);
        }

        public void bind(String texto) {
            textoActual = texto;
            tv.setText(texto);
        }

        @Override
        public void onClick(View v) {
            if (callback != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                callback.click(textoActual);
            }
        }
    }
}
