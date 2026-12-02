package com.example.danielschwab_practica3_hacerunalistadelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

/**
 * Adaptador personalizado para el ListView de la lista de la compra.
 * Cada fila (item_shopping.xml) tiene: imagen, nombre, cantidad y botón "Eliminar".
 */
public class ShoppingListAdapter extends BaseAdapter {

    private final Context context;
    private final ArrayList<Item> items;
    private final LayoutInflater inflater;

    public ShoppingListAdapter(Context context, ArrayList<Item> items) {
        this.context = context;
        this.items = items;
        this.inflater = LayoutInflater.from(context);
    }

    // ---- Métodos obligatorios de BaseAdapter ----

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Item getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        // Reciclamos la vista si ya existe (ahorra inflar XML en cada scroll)
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_shopping, parent, false);
            holder = new ViewHolder();
            holder.ivImagen = convertView.findViewById(R.id.ivImagen);
            holder.tvNombre = convertView.findViewById(R.id.tvNombre);
            holder.tvCantidad = convertView.findViewById(R.id.tvCantidad);
            holder.btnEliminar = convertView.findViewById(R.id.btnEliminar);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Rellenamos la fila con los datos del artículo
        Item item = items.get(position);
        holder.ivImagen.setImageResource(item.getImagenResId());
        holder.tvNombre.setText(item.getNombre());
        holder.tvCantidad.setText(context.getString(R.string.formato_cantidad, item.getCantidad()));

        // Botón "Eliminar" de cada fila
        holder.btnEliminar.setOnClickListener(v -> eliminar(position));

        return convertView;
    }

    // ---- Operaciones sobre la lista (las usa también el menú contextual) ----

    public void agregar(Item item) {
        items.add(item);
        notifyDataSetChanged();
    }

    public void eliminar(int position) {
        Item eliminado = items.remove(position);
        notifyDataSetChanged();
        Toast.makeText(context,
                context.getString(R.string.articulo_eliminado, eliminado.getNombre()),
                Toast.LENGTH_SHORT).show();
    }

    public void sumarUnidad(int position) {
        Item item = items.get(position);
        item.setCantidad(item.getCantidad() + 1);
        notifyDataSetChanged();
    }

    /** Guarda las referencias a las vistas de una fila para no repetir findViewById. */
    static class ViewHolder {
        ImageView ivImagen;
        TextView tvNombre;
        TextView tvCantidad;
        Button btnEliminar;
    }
}
