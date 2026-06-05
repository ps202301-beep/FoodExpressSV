package sv.edu.foodexpress;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

public class Restaurantes extends AppCompatActivity {

    LinearLayout contenedorRestaurantes;
    EditText txtBuscarRestaurante;
    JSONArray listaRestaurantes = new JSONArray();

    String URL_RESTAURANTES = "http://10.0.2.2/foodexpress_api/listar_restaurantes.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurantes);

        contenedorRestaurantes = findViewById(R.id.contenedorRestaurantes);
        txtBuscarRestaurante = findViewById(R.id.txtBuscarRestaurante);

        cargarRestaurantes();

        txtBuscarRestaurante.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                mostrarRestaurantes(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void cargarRestaurantes() {
        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                URL_RESTAURANTES,
                null,
                response -> {
                    listaRestaurantes = response;
                    mostrarRestaurantes("");
                },
                error -> Toast.makeText(this, "Error conectando restaurantes", Toast.LENGTH_LONG).show()
        );

        Volley.newRequestQueue(this).add(request);
    }

    private void mostrarRestaurantes(String filtro) {
        contenedorRestaurantes.removeAllViews();

        try {
            boolean encontro = false;
            String busqueda = filtro.toLowerCase();

            for (int i = 0; i < listaRestaurantes.length(); i++) {
                JSONObject restaurante = listaRestaurantes.getJSONObject(i);

                int id = restaurante.getInt("id_restaurante");
                String nombre = restaurante.getString("nombre");
                String descripcion = restaurante.getString("descripcion");
                String categoria = restaurante.getString("categoria");
                String tiempo = restaurante.getString("tiempo_entrega");
                String costo = restaurante.getString("costo_envio");
                String calificacion = restaurante.getString("calificacion");
                String colorTema = restaurante.getString("color_tema");

                if (nombre.toLowerCase().contains(busqueda)
                        || categoria.toLowerCase().contains(busqueda)
                        || descripcion.toLowerCase().contains(busqueda)) {

                    crearCardRestaurante(id, nombre, descripcion, categoria, tiempo, costo, calificacion, colorTema);
                    encontro = true;
                }
            }

            if (!encontro) {
                TextView vacio = new TextView(this);
                vacio.setText("No se encontraron restaurantes con esa búsqueda.");
                vacio.setTextSize(16);
                vacio.setTextColor(0xFF222222);
                vacio.setBackgroundColor(0xFFFFFFFF);
                vacio.setPadding(20, 20, 20, 20);
                contenedorRestaurantes.addView(vacio);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error mostrando restaurantes", Toast.LENGTH_SHORT).show();
        }

        Button volver = new Button(this);
        volver.setText("Volver");
        volver.setOnClickListener(v -> finish());
        contenedorRestaurantes.addView(volver);
    }

    private void crearCardRestaurante(int id, String nombre, String descripcion, String categoria,
                                      String tiempo, String costo, String calificacion, String colorTema) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundColor(0xFFFFFFFF);
        card.setPadding(18, 18, 18, 18);

        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 22);
        card.setLayoutParams(cardParams);

        ImageView imagen = new ImageView(this);
        imagen.setImageResource(obtenerImagenRestaurante(nombre));
        imagen.setScaleType(ImageView.ScaleType.CENTER_CROP);

        LinearLayout.LayoutParams imgParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                300
        );
        imagen.setLayoutParams(imgParams);
        card.addView(imagen);

        TextView nombreView = new TextView(this);
        nombreView.setText(nombre);
        nombreView.setTextSize(22);
        nombreView.setTextColor(obtenerColor(colorTema));
        nombreView.setPadding(0, 16, 0, 4);
        card.addView(nombreView);

        TextView descripcionView = new TextView(this);
        descripcionView.setText(descripcion);
        descripcionView.setTextSize(15);
        descripcionView.setTextColor(0xFF444444);
        descripcionView.setPadding(0, 0, 0, 8);
        card.addView(descripcionView);

        TextView infoView = new TextView(this);
        infoView.setText("⭐ " + calificacion + "  •  " + tiempo + "  •  Envío $" + costo);
        infoView.setTextSize(15);
        infoView.setTextColor(0xFF666666);
        infoView.setPadding(0, 0, 0, 14);
        card.addView(infoView);

        TextView botonVer = new TextView(this);
        botonVer.setText("Ver menú");
        botonVer.setTextSize(16);
        botonVer.setTextColor(0xFFFFFFFF);
        botonVer.setGravity(Gravity.CENTER);
        botonVer.setBackgroundColor(obtenerColor(colorTema));
        botonVer.setPadding(0, 14, 0, 14);
        card.addView(botonVer);

        card.setOnClickListener(v -> abrirDetalle(id, nombre, descripcion, tiempo, costo, calificacion, colorTema));
        botonVer.setOnClickListener(v -> abrirDetalle(id, nombre, descripcion, tiempo, costo, calificacion, colorTema));

        contenedorRestaurantes.addView(card);
    }

    private void abrirDetalle(int id, String nombre, String descripcion, String tiempo,
                              String costo, String calificacion, String colorTema) {

        Intent intent = new Intent(Restaurantes.this, DetalleRestaurante.class);

        intent.putExtra("id_restaurante", id);
        intent.putExtra("restaurante", nombre);
        intent.putExtra("descripcion", descripcion);
        intent.putExtra("tiempo", tiempo);
        intent.putExtra("costo", costo);
        intent.putExtra("calificacion", calificacion);
        intent.putExtra("colorTema", colorTema);

        startActivity(intent);
    }

    private int obtenerImagenRestaurante(String nombre) {
        String n = nombre.toLowerCase();

        if (n.contains("pizza")) return R.drawable.pizza_house;
        if (n.contains("burger")) return R.drawable.burger_express;
        if (n.contains("pollo")) return R.drawable.pollo_campestre;
        if (n.contains("taco")) return R.drawable.tacos_jefe;

        return R.drawable.pizza_house;
    }

    private int obtenerColor(String colorTema) {
        if (colorTema == null) return 0xFFE53935;

        if (colorTema.equals("#E53935")) return 0xFFE53935;
        if (colorTema.equals("#FB8C00")) return 0xFFFB8C00;
        if (colorTema.equals("#43A047")) return 0xFF43A047;
        if (colorTema.equals("#6A1B9A")) return 0xFF6A1B9A;

        return 0xFFE53935;
    }
}