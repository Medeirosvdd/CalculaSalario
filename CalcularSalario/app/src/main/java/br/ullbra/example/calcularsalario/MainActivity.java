package br.ullbra.example.calcularsalario;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtSalario;
    RadioGroup rgPercentual;
    RadioButton rb40, rb45, rb50;
    Button btnCalcular;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtSalario = findViewById(R.id.edtSalario);
        rgPercentual = findViewById(R.id.rgPercentual);
        rb40 = findViewById(R.id.rb40);
        rb45 = findViewById(R.id.rb45);
        rb50 = findViewById(R.id.rb50);
        btnCalcular = findViewById(R.id.btnCalcular);
        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double salario = Double.parseDouble(edtSalario.getText().toString());
                double novoSalario = 0;

                if (rb40.isChecked()) {
                    novoSalario = salario + (salario * 0.40);
                } else if (rb45.isChecked()) {
                    novoSalario = salario + (salario * 0.45);
                } else if (rb50.isChecked()) {
                    novoSalario = salario + (salario * 0.50);
                }

                txtResultado.setText("Novo salário: R$ " + String.format("%.2f", novoSalario));
            }
        });
    }
}
