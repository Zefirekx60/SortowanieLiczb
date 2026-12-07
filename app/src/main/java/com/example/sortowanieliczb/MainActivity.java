package com.example.sortowanieliczb;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtLiczby;
    private Button btnSortuj;
    private Button btnWyczysc;
    private TextView tvWynik;
    private TextView tvBlad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtLiczby = findViewById(R.id.txtLiczby);
        btnSortuj = findViewById(R.id.btnSortuj);
        btnWyczysc = findViewById(R.id.btnWyczysc);
        tvWynik = findViewById(R.id.tvWynik);
        tvBlad = findViewById(R.id.tvBlad);

        btnSortuj.setOnClickListener(v -> sortuj());

        btnWyczysc.setOnClickListener(v -> {
            txtLiczby.setText("");
            tvWynik.setText("");
            tvBlad.setText("");
        });
    }

    private void sortuj() {
        tvBlad.setText("");
        tvWynik.setText("");

        String tekst = txtLiczby.getText().toString().trim();
        if (tekst.isEmpty()) {
            tvBlad.setText("Wpisz 10 liczb całkowitych.");
            return;
        }

        String[] kawalki = tekst.replace(",", " ").trim().split(" ");
        int[] liczby = new int[10];
        int licznik = 0;

        for (String element : kawalki) {
            if (element.isEmpty()) {
                continue;
            }
            if (licznik >= 10) {
                tvBlad.setText("Podaj dokładnie 10 liczb (podano za dużo)!");
                return;
            }
            try{
                liczby[licznik] = Integer.parseInt(element);
                licznik++;
            } catch (NumberFormatException e) {
                tvBlad.setText("Błędna liczba: " + element);
                return;
            }
        }

        if (licznik != 10) {
            tvBlad.setText("Podaj dokładnie 10 liczb (podano: " + licznik + ")!");
            return;
        }

        for(int i = 0; i < liczby.length - 1; i++){
            for(int j = 0; j < liczby.length - 1 - i; j++){
                if(liczby[j] < liczby[j + 1]){
                    int temp = liczby[j];
                    liczby[j] = liczby[j + 1];
                    liczby[j + 1] = temp;
                }
            }
        }

        String wynik = "";
        for(int i = 0; i < liczby.length; i++) {
            wynik += liczby[i];
            if (i < liczby.length - 1) {
                wynik += ", ";
            }
        }
        tvWynik.setText(wynik);
    }
}