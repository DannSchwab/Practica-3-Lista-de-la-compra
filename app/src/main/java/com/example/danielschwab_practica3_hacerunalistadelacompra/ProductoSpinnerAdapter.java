package com.example.danielschwab_practica3_hacerunalistadelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

/**
 * Adaptador del Spinner (extra): muestra imagen + nombre tanto en el
 * elemento seleccionado (getView) como en el desplegable (getDropDownView).
 */
public class ProductoSpinnerAdapter extends BaseAdapter {

    private final String[] nombres;
    private final int[] imagenes;
    private final LayoutInflater inflater;

    public ProductoSpinnerAdapter(Context context, String[] nombres, int[] imagenes) {
        this.nombres = nombres;
        this.imagenes = imagenes;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return nombres.length;
    }

    @Override
    public String getItem(int position) {
        return nombres[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    // Vista del elemento seleccionado (spinner cerrado)
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, convertView, parent);
    }

    // Vista de cada opción del desplegable (spinner abierto)
    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return crearVista(position, convertView, parent);
    }

    private View crearVista(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_spinner, parent, false);
        }
        ImageView ivImagen = convertView.findViewById(R.id.ivSpinnerImagen);
        TextView tvNombre = convertView.findViewById(R.id.tvSpinnerNombre);
        ivImagen.setImageResource(imagenes[position]);
        tvNombre.setText(nombres[position]);
        return convertView;
    }
}
