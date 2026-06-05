package sv.edu.foodexpress;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class DetalleRestaurante extends AppCompatActivity {

    TextView txtNombreRestaurante, txtInfoRestaurante, txtOfertaRestaurante;
    ImageView imgRestaurante;
    RadioButton opcion1, opcion2, opcion3;
    RadioGroup grupoMenu;

    EditText txtDireccionPedido, txtTelefonoPedido;
    EditText txtFechaReserva, txtHoraReserva, txtPersonasReserva;

    Button btnHacerPedido, btnReservarMesa, btnVolverDetalle;

    int idRestaurante;
    String nombreRestaurante;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_restaurante);

        imgRestaurante = findViewById(R.id.imgRestaurante);

        txtNombreRestaurante = findViewById(R.id.txtNombreRestaurante);
        txtInfoRestaurante = findViewById(R.id.txtInfoRestaurante);
        txtOfertaRestaurante = findViewById(R.id.txtOfertaRestaurante);

        opcion1 = findViewById(R.id.opcion1);
        opcion2 = findViewById(R.id.opcion2);
        opcion3 = findViewById(R.id.opcion3);
        grupoMenu = findViewById(R.id.grupoMenu);

        txtDireccionPedido = findViewById(R.id.txtDireccionPedido);
        txtTelefonoPedido = findViewById(R.id.txtTelefonoPedido);

        txtFechaReserva = findViewById(R.id.txtFechaReserva);
        txtHoraReserva = findViewById(R.id.txtHoraReserva);
        txtPersonasReserva = findViewById(R.id.txtPersonasReserva);

        btnHacerPedido = findViewById(R.id.btnHacerPedido);
        btnReservarMesa = findViewById(R.id.btnReservarMesa);
        btnVolverDetalle = findViewById(R.id.btnVolverDetalle);

        idRestaurante = getIntent().getIntExtra("id_restaurante", 1);
        nombreRestaurante = getIntent().getStringExtra("restaurante");

        String descripcion = getIntent().getStringExtra("descripcion");
        String tiempo = getIntent().getStringExtra("tiempo");
        String costo = getIntent().getStringExtra("costo");
        String calificacion = getIntent().getStringExtra("calificacion");
        String colorTema = getIntent().getStringExtra("colorTema");

        if (nombreRestaurante == null) {
            nombreRestaurante = "Restaurante";
        }

        txtNombreRestaurante.setText(nombreRestaurante);
        imgRestaurante.setImageResource(
                obtenerImagenRestaurante(nombreRestaurante)
        );

        if (descripcion == null) descripcion = "Información del restaurante";
        if (tiempo == null) tiempo = "Tiempo no disponible";
        if (costo == null) costo = "0.00";
        if (calificacion == null) calificacion = "0.0";

        txtInfoRestaurante.setText(descripcion + " • ⭐ " + calificacion + " • " + tiempo + " • Envío $" + costo);

        aplicarColor(colorTema);

        cargarProductos();
        cargarOferta();

        btnHacerPedido.setOnClickListener(v -> hacerPedido());
        btnReservarMesa.setOnClickListener(v -> hacerReserva());
        btnVolverDetalle.setOnClickListener(v -> finish());
    }

    private int obtenerImagenRestaurante(String nombre) {

        String n = nombre.toLowerCase();

        if (n.contains("pizza")) {
            return R.drawable.pizza_house;
        }

        if (n.contains("burger")) {
            return R.drawable.burger_express;
        }

        if (n.contains("pollo")) {
            return R.drawable.pollo_campestre;
        }

        if (n.contains("taco")) {
            return R.drawable.tacos_jefe;
        }

        return R.drawable.pizza_house;
    }

    private void cargarProductos() {
        String url = "http://10.0.2.2/foodexpress_api/listar_productos.php?id_restaurante=" + idRestaurante;

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        if (response.length() > 0) {
                            JSONObject p1 = response.getJSONObject(0);
                            opcion1.setText(p1.getString("nombre") + " - $" + p1.getString("precio"));
                        } else {
                            opcion1.setText("No hay productos disponibles");
                            opcion1.setEnabled(false);
                        }

                        if (response.length() > 1) {
                            JSONObject p2 = response.getJSONObject(1);
                            opcion2.setText(p2.getString("nombre") + " - $" + p2.getString("precio"));
                        } else {
                            opcion2.setText("");
                            opcion2.setEnabled(false);
                        }

                        if (response.length() > 2) {
                            JSONObject p3 = response.getJSONObject(2);
                            opcion3.setText(p3.getString("nombre") + " - $" + p3.getString("precio"));
                        } else {
                            opcion3.setText("");
                            opcion3.setEnabled(false);
                        }

                    } catch (Exception e) {
                        Toast.makeText(this, "Error cargando productos", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error conectando productos", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(request);
    }

    private void cargarOferta() {
        String url = "http://10.0.2.2/foodexpress_api/listar_ofertas.php";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        boolean encontrada = false;

                        for (int i = 0; i < response.length(); i++) {
                            JSONObject oferta = response.getJSONObject(i);

                            int id = oferta.getInt("id_restaurante");

                            if (id == idRestaurante) {
                                txtOfertaRestaurante.setText(
                                        oferta.getString("titulo") + "\n" +
                                                oferta.getString("descripcion")
                                );
                                encontrada = true;
                                break;
                            }
                        }

                        if (!encontrada) {
                            txtOfertaRestaurante.setText("No hay ofertas disponibles para este restaurante.");
                        }

                    } catch (Exception e) {
                        txtOfertaRestaurante.setText("No hay ofertas disponibles.");
                    }
                },
                error -> txtOfertaRestaurante.setText("No se pudieron cargar las ofertas.")
        );

        Volley.newRequestQueue(this).add(request);
    }

    private void aplicarColor(String colorTema) {
        if (colorTema == null) {
            colorTema = "#E53935";
        }

        if (colorTema.equals("#E53935")) {
            txtNombreRestaurante.setTextColor(0xFFE53935);
            txtOfertaRestaurante.setBackgroundColor(0xFFE53935);
        } else if (colorTema.equals("#FB8C00")) {
            txtNombreRestaurante.setTextColor(0xFFFB8C00);
            txtOfertaRestaurante.setBackgroundColor(0xFFFB8C00);
        } else if (colorTema.equals("#43A047")) {
            txtNombreRestaurante.setTextColor(0xFF43A047);
            txtOfertaRestaurante.setBackgroundColor(0xFF43A047);
        } else {
            txtNombreRestaurante.setTextColor(0xFF6A1B9A);
            txtOfertaRestaurante.setBackgroundColor(0xFF6A1B9A);
        }
    }

    private void hacerPedido() {
        int seleccionado = grupoMenu.getCheckedRadioButtonId();
        String direccion = txtDireccionPedido.getText().toString();
        String telefono = txtTelefonoPedido.getText().toString();

        if (seleccionado == -1) {
            Toast.makeText(this, "Seleccione un producto del menú", Toast.LENGTH_SHORT).show();
            return;
        }

        if (direccion.isEmpty()) {
            Toast.makeText(this, "Ingrese la dirección de entrega", Toast.LENGTH_SHORT).show();
            return;
        }

        if (telefono.isEmpty()) {
            Toast.makeText(this, "Ingrese el número de teléfono", Toast.LENGTH_SHORT).show();
            return;
        }

        guardarPedidoMySQL(direccion, telefono);
    }

    private void guardarPedidoMySQL(String direccion, String telefono) {
        String url = "http://10.0.2.2/foodexpress_api/guardar_pedido.php";

        StringRequest request = new StringRequest(
                Request.Method.POST,
                url,
                response -> {
                    Toast.makeText(this, "Pedido guardado en MySQL", Toast.LENGTH_LONG).show();

                    grupoMenu.clearCheck();
                    txtDireccionPedido.setText("");
                    txtTelefonoPedido.setText("");
                },
                error -> Toast.makeText(this, "Error guardando pedido en MySQL", Toast.LENGTH_LONG).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();

                params.put("id_usuario", "1");
                params.put("id_restaurante", String.valueOf(idRestaurante));
                params.put("direccion_entrega", direccion);
                params.put("telefono", telefono);
                params.put("total", "10.00");

                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }

    private void hacerReserva() {
        guardarReservaMySQL();
    }

    private void guardarReservaMySQL() {
        String fecha = txtFechaReserva.getText().toString();
        String hora = txtHoraReserva.getText().toString();
        String personas = txtPersonasReserva.getText().toString();

        if (fecha.isEmpty()) {
            Toast.makeText(this, "Ingrese la fecha de reserva", Toast.LENGTH_SHORT).show();
            return;
        }

        if (hora.isEmpty()) {
            Toast.makeText(this, "Ingrese la hora de reserva", Toast.LENGTH_SHORT).show();
            return;
        }

        if (personas.isEmpty()) {
            Toast.makeText(this, "Ingrese la cantidad de personas", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "http://10.0.2.2/foodexpress_api/guardar_reserva.php";

        StringRequest request = new StringRequest(
                Request.Method.POST,
                url,
                response -> {
                    Toast.makeText(this, "Reserva guardada en MySQL", Toast.LENGTH_LONG).show();

                    txtFechaReserva.setText("");
                    txtHoraReserva.setText("");
                    txtPersonasReserva.setText("");
                },
                error -> Toast.makeText(this, "Error guardando reserva", Toast.LENGTH_LONG).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();

                params.put("id_usuario", "1");
                params.put("id_restaurante", String.valueOf(idRestaurante));
                params.put("fecha_reserva", fecha);
                params.put("hora_reserva", hora);
                params.put("cantidad_personas", personas);

                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}