package sv.edu.foodexpress;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView btnRestaurantes, btnPedidos, btnReservas, btnOfertas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnRestaurantes = findViewById(R.id.btnRestaurantes);
        btnPedidos = findViewById(R.id.btnPedidos);
        btnReservas = findViewById(R.id.btnReservas);
        btnOfertas = findViewById(R.id.btnOfertas);

        btnRestaurantes.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Restaurantes.class);
            startActivity(intent);
        });

        btnPedidos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Pedidos.class);
            startActivity(intent);
        });

        btnReservas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Reservas.class);
            startActivity(intent);
        });

        btnOfertas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Ofertas.class);
            startActivity(intent);
        });
    }
}