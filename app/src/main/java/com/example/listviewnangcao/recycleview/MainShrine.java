package com.example.listviewnangcao.recycleview;


import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.listviewnangcao.R;

import java.util.ArrayList;

public class MainShrine extends AppCompatActivity {
    RecyclerView recyclerView;
    ArrayList<Shrine> list;
    ShrineAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_recycleview);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 5)); // hiển thị 2 cột

        list = new ArrayList<>();
        list.add(new Shrine(R.drawable.mu_vanh, "Vagabond", "$120.00"));
        list.add(new Shrine(R.drawable.vay, "Stella", "$58.00"));
        list.add(new Shrine(R.drawable.ao_khoac, "Whitney", "$35.00"));
        list.add(new Shrine(R.drawable.giay, "Garden", "$98.00"));
        list.add(new Shrine(R.drawable.khan_quang_co, "Strut", "$45.00"));
        list.add(new Shrine(R.drawable.guoc_di, "Varsity", "$25.00"));

        adapter = new ShrineAdapter(this, list);
        recyclerView.setAdapter(adapter);
    }
}
