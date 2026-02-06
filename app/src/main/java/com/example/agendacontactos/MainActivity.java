package com.example.agendacontactos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText etNombre, etTelefono;
    private Button btnGuardar;
    private TextView tvContactos;
    private ArrayList<Contacto> listaContactos;


    private DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listaContactos = new ArrayList<>();

        etNombre = findViewById(R.id.etNombre);
        etTelefono = findViewById(R.id.etTelefono);
        btnGuardar = findViewById(R.id.btnGuardar);
        tvContactos = findViewById(R.id.tvContactos);


        databaseRef = FirebaseDatabase.getInstance().getReference("contactos");

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarContacto();
            }
        });
    }

    private void guardarContacto() {
        String nombre = etNombre.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();

        if (nombre.isEmpty() || telefono.isEmpty()) {
            Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show();
        } else if (telefono.length() != 10) {
            Toast.makeText(this, "El teléfono debe de tener 10 dígitos", Toast.LENGTH_SHORT).show();
        } else {
            Contacto nuevoContacto = new Contacto(nombre, telefono);
            listaContactos.add(nuevoContacto);


            String id = databaseRef.push().getKey();
            databaseRef.child(id).setValue(nuevoContacto);

            Toast.makeText(this, "Contacto guardado: " + nombre, Toast.LENGTH_SHORT).show();

            etNombre.setText("");
            etTelefono.setText("");

            mostrarContactos();
        }
    }

    private void mostrarContactos() {
        if (listaContactos.isEmpty()) {
            tvContactos.setText("No hay contactos guardados");
        } else {
            StringBuilder texto = new StringBuilder();
            for (int i = 0; i < listaContactos.size(); i++) {
                Contacto contacto = listaContactos.get(i);
                texto.append((i + 1))
                        .append("\n Nombre: ")
                        .append(contacto.getNombre())
                        .append("\n   Teléfono: ")
                        .append(contacto.getTelefono())
                        .append("\n\n");
            }
            tvContactos.setText(texto.toString());
        }
    }
}