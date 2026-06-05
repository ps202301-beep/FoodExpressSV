package sv.edu.foodexpress;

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

public class Reservas extends AppCompatActivity {

    LinearLayout contenedorReservas;

    String URL_RESERVAS = "http://10.0.2.2/foodexpress_api/listar_reservas.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservas);

        contenedorReservas = findViewById(R.id.contenedorReservas);

        cargarReservas();
    }

    private void cargarReservas() {
        contenedorReservas.removeAllViews();

        TextView titulo = new TextView(this);
        titulo.setText("Mis Reservas");
        titulo.setTextSize(28);
        titulo.setTextColor(0xFF43A047);
        titulo.setPadding(0, 0, 0, 25);
        contenedorReservas.addView(titulo);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                URL_RESERVAS,
                null,
                response -> {
                    try {
                        if (response.length() == 0) {
                            mostrarVacio();
                        } else {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject reserva = response.getJSONObject(i);

                                String restaurante = reserva.getString("restaurante");
                                String fecha = reserva.getString("fecha_reserva");
                                String hora = reserva.getString("hora_reserva");
                                String personas = reserva.getString("cantidad_personas");
                                String estado = reserva.getString("estado");

                                crearCardReserva(restaurante, fecha, hora, personas, estado);
                            }
                        }

                        agregarBotonVolver();

                    } catch (Exception e) {
                        Toast.makeText(this, "Error leyendo reservas", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error conectando con reservas", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(request);
    }

    private void crearCardReserva(String restaurante, String fecha, String hora,
                                  String personas, String estado) {

        TextView card = new TextView(this);

        card.setText("📅 " + restaurante
                + "\nFecha: " + fecha
                + "\nHora: " + hora
                + "\nPersonas: " + personas
                + "\nEstado: " + estado);

        card.setTextSize(17);
        card.setTextColor(0xFF222222);
        card.setBackgroundColor(0xFFFFFFFF);
        card.setPadding(25, 25, 25, 25);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 18);
        card.setLayoutParams(params);

        contenedorReservas.addView(card);
    }

    private void mostrarVacio() {
        TextView vacio = new TextView(this);
        vacio.setText("Aún no tienes reservas registradas.\nReserva una mesa desde un restaurante.");
        vacio.setTextSize(17);
        vacio.setTextColor(0xFF222222);
        vacio.setBackgroundColor(0xFFFFFFFF);
        vacio.setPadding(25, 25, 25, 25);
        contenedorReservas.addView(vacio);
    }

    private void agregarBotonVolver() {
        Button volver = new Button(this);
        volver.setText("Volver");
        volver.setOnClickListener(v -> finish());
        contenedorReservas.addView(volver);
    }
}