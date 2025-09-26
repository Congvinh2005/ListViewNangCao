package com.example.listviewnangcao.datnuoc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.listviewnangcao.R;
import com.example.listviewnangcao.hoaqua.HoaQua;
import com.example.listviewnangcao.hoaqua.HoaQuaAdapter;
import com.example.listviewnangcao.hoaqua.MainHoaQua;

import java.util.ArrayList;
import java.util.List;

public class MainDatNuoc extends AppCompatActivity {
    Button btnDatNuoc;
    ListView lvDatNuoc;
    List<DatNuoc> list;
    DatNuocAdapter adapter;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_datnuoc);


        mapping();
        btnDatNuoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(Main.this,FootballAdapter.class);
//                startActivity(intent);
                adapter = new DatNuocAdapter(MainDatNuoc.this, R.layout.activity_line_datnuoc,list);
                lvDatNuoc.setAdapter(adapter);
            }
        });



    }

    private void mapping() {
        btnDatNuoc = findViewById(R.id.btnXemDatNuoc);
        lvDatNuoc = findViewById(R.id.lvDatNuoc);
        list = new ArrayList<>();


        list.add(new DatNuoc(R.drawable.covietnam, "Việt Nam", 1000000, 331690));
        list.add(new DatNuoc(R.drawable.hanquoc, "Hàn Quốc", 200000, 2000));
        list.add(new DatNuoc(R.drawable.trungquoc, "Trung Quốc", 3000000, 99000));
        list.add(new DatNuoc(R.drawable.campuchia, "CamPuChia", 400000, 80000));
        list.add(new DatNuoc(R.drawable.argentina, "Argentina", 600000, 700000));
        list.add(new DatNuoc(R.drawable.covietnam, "Việt Nam", 1000000, 331690));
        list.add(new DatNuoc(R.drawable.hanquoc, "Hàn Quốc", 200000, 2000));
        list.add(new DatNuoc(R.drawable.trungquoc, "Trung Quốc", 3000000, 99000));
        list.add(new DatNuoc(R.drawable.campuchia, "CamPuChia", 400000, 80000));
        list.add(new DatNuoc(R.drawable.argentina, "Argentina", 600000, 700000));
        list.add(new DatNuoc(R.drawable.covietnam, "Việt Nam", 1000000, 331690));
        list.add(new DatNuoc(R.drawable.hanquoc, "Hàn Quốc", 200000, 2000));
        list.add(new DatNuoc(R.drawable.trungquoc, "Trung Quốc", 3000000, 99000));
        list.add(new DatNuoc(R.drawable.campuchia, "CamPuChia", 400000, 80000));
        list.add(new DatNuoc(R.drawable.argentina, "Argentina", 600000, 700000));
        list.add(new DatNuoc(R.drawable.covietnam, "Việt Nam", 1000000, 331690));
        list.add(new DatNuoc(R.drawable.hanquoc, "Hàn Quốc", 200000, 2000));
        list.add(new DatNuoc(R.drawable.trungquoc, "Trung Quốc", 3000000, 99000));
        list.add(new DatNuoc(R.drawable.campuchia, "CamPuChia", 400000, 80000));
        list.add(new DatNuoc(R.drawable.argentina, "Argentina", 600000, 700000));


    }
}
