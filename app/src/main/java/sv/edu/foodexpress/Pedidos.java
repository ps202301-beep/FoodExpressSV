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

public class Pedidos extends AppCompatActivity {

    LinearLayout contenedorPedidos;

    String URL_PEDIDOS = "http://10.0.2.2/foodexpress_api/listar_pedidos.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pedidos);

        contenedorPedidos = findViewById(R.id.contenedorPedidos);

        cargarPedidos();
    }

    private void cargarPedidos() {
        contenedorPedidos.removeAllViews();

        TextView titulo = new TextView(this);
        titulo.setText("Mis Pedidos");
        titulo.setTextSize(30);
        titulo.setTextColor(0xFFE53935);
        titulo.setPadding(0, 0, 0, 10);
        contenedorPedidos.addView(titulo);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("Consulta el estado de tus pedidos realizados");
        subtitulo.setTextSize(15);
        subtitulo.setTextColor(0xFF666666);
        subtitulo.setPadding(0, 0, 0, 25);
        contenedorPedidos.addView(subtitulo);

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                URL_PEDIDOS,
                null,
                response -> {
                    try {
                        if (response.length() == 0) {
                            mostrarVacio();
                        } else {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject pedido = response.getJSONObject(i);

                                String restaurante = pedido.getString("restaurante");
                                String fecha = pedido.getString("fecha");
                                String direccion = pedido.getString("direccion_entrega");
                                String telefono = pedido.getString("telefono");
                                String estado = pedido.getString("estado");
                                String total = pedido.getString("total");

                                crearCardPedido(restaurante, fecha, direccion, telefono, estado, total);
                            }
                        }

                        agregarBotonVolver();

                    } catch (Exception e) {
                        Toast.makeText(this, "Error leyendo pedidos", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error conectando con pedidos", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(request);
    }

    private void crearCardPedido(String restaurante, String fecha, String direccion,
                                 String telefono, String estado, String total) {

        TextView card = new TextView(this);

        String emojiEstado = obtenerEmojiEstado(estado);

        card.setText("🛵 " + restaurante
                + "\nFecha: " + fecha
                + "\nDirección: " + direccion
                + "\nTeléfono: " + telefono
                + "\nEstado: " + emojiEstado + " " + estado
                + "\nTotal: $" + total);

        card.setTextSize(17);
        card.setTextColor(0xFF222222);
        card.setBackgroundColor(obtenerColorEstado(estado));
        card.setPadding(25, 25, 25, 25);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 18);
        card.setLayoutParams(params);

        contenedorPedidos.addView(card);
    }

    private String obtenerEmojiEstado(String estado) {
        if (estado == null) return "🟡";

        estado = estado.toLowerCase();

        if (estado.contains("pendiente")) return "🟡";
        if (estado.contains("preparando")) return "🟠";
        if (estado.contains("camino")) return "🔵";
        if (estado.contains("entregado")) return "🟢";
        if (estado.contains("cancelado")) return "🔴";

        return "🟡";
    }

    private int obtenerColorEstado(String estado) {
        if (estado == null) return 0xFFFFFFFF;

        estado = estado.toLowerCase();

        if (estado.contains("pendiente")) return 0xFFFFF8E1;
        if (estado.contains("preparando")) return 0xFFFFE0B2;
        if (estado.contains("camino")) return 0xFFE3F2FD;
        if (estado.contains("entregado")) return 0xFFE8F5E9;
        if (estado.contains("cancelado")) return 0xFFFFEBEE;

        return 0xFFFFFFFF;
    }

    private void mostrarVacio() {
        TextView vacio = new TextView(this);
        vacio.setText("Aún no tienes pedidos registrados.\nHaz un pedido desde un restaurante.");
        vacio.setTextSize(17);
        vacio.setTextColor(0xFF222222);
        vacio.setBackgroundColor(0xFFFFFFFF);
        vacio.setPadding(25, 25, 25, 25);
        contenedorPedidos.addView(vacio);
    }

    private void agregarBotonVolver() {
        Button volver = new Button(this);
        volver.setText("Volver");
        volver.setOnClickListener(v -> finish());
        contenedorPedidos.addView(volver);
    }
}