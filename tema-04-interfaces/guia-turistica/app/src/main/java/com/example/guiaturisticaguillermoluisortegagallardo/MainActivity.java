package com.example.guiaturisticaguillermoluisortegagallardo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rvDestinos = findViewById(R.id.rvDestinos);
        rvDestinos.setLayoutManager(new LinearLayoutManager(this));

        List<Destino> destinos = crearDestinos();
        DestinoAdapter adapter = new DestinoAdapter(this, destinos);
        rvDestinos.setAdapter(adapter);
        rvDestinos.post(() -> rvDestinos.scrollToPosition(0));
    }

    private List<Destino> crearDestinos() {
        List<Destino> lista = new ArrayList<>();

        Calendar cal1 = Calendar.getInstance();
        cal1.set(2026, Calendar.MAY, 15);

        Calendar cal2 = Calendar.getInstance();
        cal2.set(2026, Calendar.JULY, 22);

        Calendar cal3 = Calendar.getInstance();
        cal3.set(2026, Calendar.OCTOBER, 10);

        lista.add(new Destino(
                getString(R.string.destino1_nombre),
                getString(R.string.destino1_pais),
                getString(R.string.destino1_desc),
                19.00,
                cal1.getTimeInMillis(),
                R.drawable.destino1
        ));

        lista.add(new Destino(
                getString(R.string.destino2_nombre),
                getString(R.string.destino2_pais),
                getString(R.string.destino2_desc),
                22.00,
                cal2.getTimeInMillis(),
                R.drawable.destino2
        ));

        lista.add(new Destino(
                getString(R.string.destino3_nombre),
                getString(R.string.destino3_pais),
                getString(R.string.destino3_desc),
                34.80,
                cal3.getTimeInMillis(),
                R.drawable.destino3
        ));

        return lista;
    }
}