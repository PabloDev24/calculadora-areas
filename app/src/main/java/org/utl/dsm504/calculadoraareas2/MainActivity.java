package org.utl.dsm504.calculadoraareas2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Declaración de variables
    private TextView txtvResultado;
    private EditText edtLado, edtRadio, edtBase, edtAltura, edtLargo, edtAncho;
    private Button btnCalcularCuadrado, btnCalcularRectangulo, btnCalcularCirculo, btnCalcularTriangulo;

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

        // Conexión entre variables y componentes
        txtvResultado = findViewById(R.id.txtvResultado);
        edtAltura = findViewById(R.id.edtAltura);
        edtAncho = findViewById(R.id.edtAncho);
        edtBase = findViewById(R.id.edtBase);
        edtLado = findViewById(R.id.edtLado);
        edtLargo = findViewById(R.id.edtLargo);
        edtRadio = findViewById(R.id.edtRadio);
        btnCalcularCirculo = findViewById(R.id.btnCalcularCirculo);
        btnCalcularCuadrado = findViewById(R.id.btnCalcularCuadrado);
        btnCalcularRectangulo = findViewById(R.id.btnCalcularRectangulo);
        btnCalcularTriangulo = findViewById(R.id.btnCalcularTriangulo);

        // Eventos para los botones
        btnCalcularCuadrado.setOnClickListener(v -> calcularAreaCuadrado());
        btnCalcularCirculo.setOnClickListener(v -> calcularAreaCirculo());
        btnCalcularTriangulo.setOnClickListener(v -> calcularAreaTriangulo());
        btnCalcularRectangulo.setOnClickListener(v -> calcularAreaRectangulo());
    }

    private void calcularAreaCuadrado() {
        if (validarEntrada(edtLado)) {
            double lado = Double.parseDouble(edtLado.getText().toString());
            double area = lado * lado;
            txtvResultado.setText("Área del cuadrado: " + area);
            edtLado.setText("");
        }
    }

    private void calcularAreaCirculo() {
        if (validarEntrada(edtRadio)) {
            double radio = Double.parseDouble(edtRadio.getText().toString());
            double area = Math.PI * Math.pow(radio, 2);
            txtvResultado.setText("Área del círculo: " + area);
            edtRadio.setText("");
        }
    }

    private void calcularAreaTriangulo() {
        if (validarEntrada(edtBase) && validarEntrada(edtAltura)) {
            double base = Double.parseDouble(edtBase.getText().toString());
            double altura = Double.parseDouble(edtAltura.getText().toString());
            double area = (base * altura) / 2;
            txtvResultado.setText("Área del triángulo: " + area);
            edtBase.setText("");
            edtAltura.setText("");
        }
    }

    private void calcularAreaRectangulo() {
        if (validarEntrada(edtLargo) && validarEntrada(edtAncho)) {
            double largo = Double.parseDouble(edtLargo.getText().toString());
            double ancho = Double.parseDouble(edtAncho.getText().toString());
            double area = largo * ancho;
            txtvResultado.setText("Área del rectángulo: " + area);
            edtLargo.setText("");
            edtAncho.setText("");
        }
    }

    // Método para validar si la entrada es un número válido
    private boolean validarEntrada(EditText editText) {
        String input = editText.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Por favor, ingrese un valor.", Toast.LENGTH_SHORT).show();
            return false;
        }
        try {
            double value = Double.parseDouble(input);
            if (value <= 0) {
                Toast.makeText(this, "El valor debe ser mayor a 0.", Toast.LENGTH_SHORT).show();
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese un número válido.", Toast.LENGTH_SHORT).show();
            return false;
        }
    }
}
