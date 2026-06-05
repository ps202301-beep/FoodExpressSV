package sv.edu.foodexpress;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class Ofertas extends AppCompatActivity {

    LinearLayout contenedorOfertas;

    String URL_OFERTAS = "http://10.0.2.2/foodexpress_api/listar_ofertas.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ofertas);

        contenedorOfertas = findViewById(R.id.contenedorOfertas);

        cargarOfertas();
    }

    private void cargarOfertas() {
        contenedorOfertas.removeAllViews();

        TextView titulo = new TextView(this);
        titulo.setText("Ofertas");
        titulo.setTextSize(30);
        titulo.setTextColor(0xFF6A1B9A);
        titulo.setPadding(0, 0, 0, 10);
        contenedorOfertas.addView(titulo);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("Promociones de todos los restaurantes disponibles");
        subtitulo.setTextSize(15);
        subtitulo.setTextColor(0xFF666666);
        subtitulo.setPadding(0, 0, 0, 25);
        contenedorOfertas.addView(subtitulo);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                URL_OFERTAS,
                null,
                response -> {
                    try {
                        if (response.length() == 0) {
                            mostrarVacio();
                        } else {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject oferta = response.getJSONObject(i);

                                int idRestaurante = oferta.getInt("id_restaurante");
                                String restaurante = oferta.getString("restaurante");
                                String tituloOferta = oferta.getString("titulo");
                                String descripcion = oferta.getString("descripcion");

                                crearCardOferta(idRestaurante, restaurante, tituloOferta, descripcion);
                            }
                        }

                        agregarBotonVolver();

                    } catch (Exception e) {
                        Toast.makeText(this, "Error leyendo ofertas", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error conectando con ofertas", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(request);
    }

    private void crearCardOferta(int idRestaurante, String restaurante, String tituloOferta, String descripcion) {
        TextView card = new TextView(this);

        String icono = "🏷️";
        if (restaurante.toLowerCase().contains("pizza")) icono = "🍕";
        if (restaurante.toLowerCase().contains("burger")) icono = "🍔";
        if (restaurante.toLowerCase().contains("pollo")) icono = "🍗";
        if (restaurante.toLowerCase().contains("taco")) icono = "🌮";

        card.setText(icono + " " + restaurante
                + "\n" + tituloOferta
                + "\n" + descripcion
                + "\nToca para ver el restaurante");

        card.setTextSize(17);
        card.setTextColor(0xFFFFFFFF);
        card.setPadding(25, 25, 25, 25);

        if (restaurante.toLowerCase().contains("pizza")) {
            card.setBackgroundColor(0xFFE53935);
        } else if (restaurante.toLowerCase().contains("burger")) {
            card.setBackgroundColor(0xFFFB8C00);
        } else if (restaurante.toLowerCase().contains("pollo")) {
            card.setBackgroundColor(0xFF43A047);
        } else if (restaurante.toLowerCase().contains("taco")) {
            card.setBackgroundColor(0xFF6A1B9A);
        } else {
            card.setBackgroundColor(0xFF6A1B9A);
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 18);
        card.setLayoutParams(params);

        card.setOnClickListener(v -> abrirRestaurante(idRestaurante, restaurante));

        contenedorOfertas.addView(card);
    }

    private void abrirRestaurante(int idRestaurante, String restaurante) {
        Intent intent = new Intent(Ofertas.this, DetalleRestaurante.class);

        intent.putExtra("id_restaurante", idRestaurante);
        intent.putExtra("restaurante", restaurante);

        if (restaurante.toLowerCase().contains("pizza")) {
            intent.putExtra("descripcion", "Pizzas, pastas y bebidas");
            intent.putExtra("tiempo", "25-35 min");
            intent.putExtra("costo", "2.00");
            intent.putExtra("calificacion", "4.8");
            intent.putExtra("colorTema", "#E53935");
        } else if (restaurante.toLowerCase().contains("burger")) {
            intent.putExtra("descripcion", "Hamburguesas, papas y combos");
            intent.putExtra("tiempo", "20-30 min");
            intent.putExtra("costo", "2.00");
            intent.putExtra("calificacion", "4.6");
            intent.putExtra("colorTema", "#FB8C00");
        } else if (restaurante.toLowerCase().contains("pollo")) {
            intent.putExtra("descripcion", "Pollo frito, asado y familiares");
            intent.putExtra("tiempo", "30-40 min");
            intent.putExtra("costo", "2.00");
            intent.putExtra("calificacion", "4.7");
            intent.putExtra("colorTema", "#43A047");
        } else {
            intent.putExtra("descripcion", "Comida mexicana y tacos");
            intent.putExtra("tiempo", "15-20 min");
            intent.putExtra("costo", "1.50");
            intent.putExtra("calificacion", "4.9");
            intent.putExtra("colorTema", "#6A1B9A");
        }

        startActivity(intent);
    }

    private void mostrarVacio() {
        TextView vacio = new TextView(this);
        vacio.setText("No hay ofertas disponibles en este momento.");
        vacio.setTextSize(17);
        vacio.setTextColor(0xFF222222);
        vacio.setBackgroundColor(0xFFFFFFFF);
        vacio.setPadding(25, 25, 25, 25);
        contenedorOfertas.addView(vacio);
    }

    private void agregarBotonVolver() {
        Button volver = new Button(this);
        volver.setText("Volver");
        volver.setOnClickListener(v -> finish());
        contenedorOfertas.addView(volver);
    }
}