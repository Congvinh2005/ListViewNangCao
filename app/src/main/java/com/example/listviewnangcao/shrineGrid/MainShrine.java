package com.example.listviewnangcao.shrineGrid;

import android.os.Bundle;
import android.widget.GridView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.listviewnangcao.R;

import java.util.ArrayList;

public class MainShrine extends AppCompatActivity {
    GridView gridView;
    ArrayList<Shrine> list;
    AdapterShrine adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_shrine);

        gridView = findViewById(R.id.gridView);
        list = new ArrayList<>();

        list.add(new Shrine(R.drawable.mu_vanh, "Vagabond", "$120.00"));
        list.add(new Shrine(R.drawable.vay, "Stella", "$58.00"));
        list.add(new Shrine(R.drawable.ao_khoac, "Whitney", "$35.00"));
        list.add(new Shrine(R.drawable.giay, "Garden", "$98.00"));
        list.add(new Shrine(R.drawable.khan_quang_co, "Strut", "$45.00"));
        list.add(new Shrine(R.drawable.guoc_di, "Varsity", "$25.00"));

        adapter = new AdapterShrine(this, R.layout.activti_grid_shrine, list);
        gridView.setAdapter(adapter);
    }
}
