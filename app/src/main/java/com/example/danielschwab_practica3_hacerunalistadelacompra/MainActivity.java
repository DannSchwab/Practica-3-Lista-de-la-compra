package com.example.danielschwab_practica3_hacerunalistadelacompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String CLAVE_LISTA = "lista_compra";

    // Imagen de cada producto del Spinner. MISMO ORDEN que el string-array "productos".
    // La posición 0 ("Otro producto") es la imagen por defecto.
    private static final int[] IMAGENES = {
            R.drawable.ic_producto,
            R.drawable.ic_manzana,
            R.drawable.ic_pan,
            R.drawable.ic_leche,
            R.drawable.ic_huevos,
            R.drawable.ic_agua,
            R.drawable.ic_queso
    };

    private ArrayList<Item> listaCompra;
    private ShoppingListAdapter adapter;
    private String[] nombresProductos;

    private Spinner spinnerProductos;
    private EditText etNombre;
    private EditText etCantidad;

    @SuppressWarnings("unchecked")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias a las vistas
        spinnerProductos = findViewById(R.id.spinnerProductos);
        etNombre = findViewById(R.id.etNombre);
        etCantidad = findViewById(R.id.etCantidad);
        Button btnAgregar = findViewById(R.id.btnAgregar);
        ListView lvCompra = findViewById(R.id.lvCompra);

        // Recuperamos la lista si venimos de un giro de pantalla
        if (savedInstanceState != null) {
            listaCompra = (ArrayList<Item>) savedInstanceState.getSerializable(CLAVE_LISTA);
        }
        if (listaCompra == null) {
            listaCompra = new ArrayList<>();
        }

        // ListView + adaptador personalizado
        adapter = new ShoppingListAdapter(this, listaCompra);
        lvCompra.setAdapter(adapter);
        lvCompra.setEmptyView(findViewById(R.id.tvListaVacia));

        // Menú contextual al mantener pulsado un elemento de la lista
        registerForContextMenu(lvCompra);

        configurarSpinner();

        btnAgregar.setOnClickListener(v -> agregarArticulo());
    }

    // ---------------- Spinner (extra) ----------------

    private void configurarSpinner() {
        nombresProductos = getResources().getStringArray(R.array.productos);
        spinnerProductos.setAdapter(new ProductoSpinnerAdapter(this, nombresProductos, IMAGENES));

        // Al elegir un producto, rellenamos el EditText del nombre
        spinnerProductos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    etNombre.setText(""); // "Otro producto": el usuario escribe el nombre
                } else {
                    etNombre.setText(nombresProductos[position]);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No hace falta hacer nada
            }
        });
    }

    /** Devuelve la imagen del producto si está en el catálogo; si no, la imagen por defecto. */
    private int buscarImagen(String nombre) {
        for (int i = 1; i < nombresProductos.length; i++) {
            if (nombresProductos[i].equalsIgnoreCase(nombre)) {
                return IMAGENES[i];
            }
        }
        return IMAGENES[0];
    }

    // ---------------- Añadir artículo ----------------

    private void agregarArticulo() {
        String nombre = etNombre.getText().toString().trim();
        String textoCantidad = etCantidad.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombre.setError(getString(R.string.error_nombre));
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(textoCantidad);
        } catch (NumberFormatException e) { // vacío o número demasiado grande
            cantidad = 0;
        }
        if (cantidad <= 0) {
            etCantidad.setError(getString(R.string.error_cantidad));
            return;
        }

        adapter.agregar(new Item(nombre, cantidad, buscarImagen(nombre)));
        Toast.makeText(this, getString(R.string.articulo_anadido, nombre), Toast.LENGTH_SHORT).show();

        // Limpiamos el formulario
        spinnerProductos.setSelection(0);
        etNombre.setText("");
        etCantidad.setText("");
    }

    // ---------------- Menú contextual (extra) ----------------

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_contextual, menu);

        // Título del menú = nombre del artículo pulsado
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
        menu.setHeaderTitle(listaCompra.get(info.position).getNombre());
    }

    @Override
    public boolean onContextItemSelected(MenuItem menuItem) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo();
        if (info == null) {
            return super.onContextItemSelected(menuItem);
        }

        // OJO: if/else y no switch, porque desde AGP 8 los R.id no son constantes
        int id = menuItem.getItemId();
        if (id == R.id.menu_anadir) {
            adapter.sumarUnidad(info.position);
            return true;
        } else if (id == R.id.menu_eliminar) {
            adapter.eliminar(info.position);
            return true;
        }
        return super.onContextItemSelected(menuItem);
    }

    // ---------------- Guardar la lista al girar la pantalla ----------------

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable(CLAVE_LISTA, listaCompra);
    }
}
