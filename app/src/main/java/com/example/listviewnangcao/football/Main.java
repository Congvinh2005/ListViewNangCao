//package com.example.listviewnangcao;
//
//import android.os.Bundle;
//import android.os.PersistableBundle;
//import android.widget.ListView;
//
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AppCompatActivity;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class Main extends AppCompatActivity {
//    ListView lvCauThu;
//    List<Football> list;
//    FootballAdapter adapter;
//
//    @Override
//    public void onCreate(@Nullable Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.main);
//        lvCauThu = findViewById(R.id.lvCauThu);
//        list = new ArrayList<>();
//
//        list.add(new Football(R.drawable.ronando,"Nguyễn Ronaldo","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Quang Hải","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Văn Anh","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Chất","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Phải Chịu","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Khê","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Ronaldo","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Quang Hải","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Văn Anh","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Chất","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Phải Chịu","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Khê","29-12-1997","Juventus",R.drawable.covietnam));
//
//        adapter = new FootballAdapter(Main.this, R.layout.activity_line_football,list);
//        lvCauThu.setAdapter(adapter);
//    }
//}




package com.example.listviewnangcao.football;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.listviewnangcao.R;

import java.util.ArrayList;
import java.util.List;

public class Main extends AppCompatActivity {
    Button btnXemCT;
    ListView lvCauThu;
    List<Football> list;
    FootballAdapter adapter;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);


        mapping();
        btnXemCT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(Main.this,FootballAdapter.class);
//                startActivity(intent);
                adapter = new FootballAdapter(Main.this, R.layout.activity_line_football,list);
                lvCauThu.setAdapter(adapter);
            }
        });


    }

    private void mapping() {
        btnXemCT = findViewById(R.id.btnXemCT);
        lvCauThu = findViewById(R.id.lvCauThu);
        list = new ArrayList<>();

        list.add(new Football(R.drawable.ronando,"Nguyễn Ronaldo","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Quang Hải","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Văn Anh","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Chất","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Phải Chịu","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Khê","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Ronaldo","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Quang Hải","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Văn Anh","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Chất","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Phải Chịu","29-12-1997","Juventus",R.drawable.covietnam));
        list.add(new Football(R.drawable.ronando,"Nguyễn Khê","29-12-1997","Juventus",R.drawable.covietnam));
    }
}




//public class MainActivity extends AppCompatActivity {
//    Button btnXemCT;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_main);
//
//        btnXemCT = findViewById(R.id.btnXemCT);
//
//        btnXemCT.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MainActivity.this, CauthuActivity.class);
//                startActivity(intent);
//            }
//        });
//    }
//}
//
//public class CauthuActivity extends AppCompatActivity {
//    ListView lvCauThu;
//    List<Football> list;
//    FootballAdapter adapter;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_cauthu);
//
//        lvCauThu = findViewById(R.id.lvCauThu);
//        list = new ArrayList<>();
//
//        list.add(new Football(R.drawable.ronando,"Nguyễn Ronaldo","29-12-1997","Juventus",R.drawable.covietnam));
//        list.add(new Football(R.drawable.ronando,"Nguyễn Quang Hải","29-12-1997","PSG",R.drawable.covietnam));
//        // ... thêm dữ liệu
//
//        adapter = new FootballAdapter(this, R.layout.activity_line_football, list);
//        lvCauThu.setAdapter(adapter);
//    }
//}

