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




package com.example.listviewnangcao.hoaqua;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.listviewnangcao.R;

import java.util.ArrayList;
import java.util.List;

public class MainHoaQua extends AppCompatActivity {
    Button btnHoaQua;
    ListView lvHoaQua;
    List<HoaQua> list;
    HoaQuaAdapter adapter;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_hoaqua);


        mapping();
        btnHoaQua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(Main.this,FootballAdapter.class);
//                startActivity(intent);
                adapter = new HoaQuaAdapter(MainHoaQua.this, R.layout.activity_line_hoaqua,list);
                lvHoaQua.setAdapter(adapter);
            }
        });


    }

    private void mapping() {
        btnHoaQua = findViewById(R.id.btnXemHoaQua);
        lvHoaQua = findViewById(R.id.lvHoaQua);
        list = new ArrayList<>();


        list.add(new HoaQua(R.drawable.tao, "Táo", "Quả táo đỏ ngọt, giàu vitamin C"));
        list.add(new HoaQua(R.drawable.nho, "Nho", "Chùm nho tím mọng nước, vị chua ngọt"));
        list.add(new HoaQua(R.drawable.chuoi, "Chuối", "Quả chuối chín vàng, nhiều kali tốt cho sức khỏe"));
        list.add(new HoaQua(R.drawable.cachua, "Cà chua", "Cà chua đỏ tươi, thường dùng làm salad"));
        list.add(new HoaQua(R.drawable.nho, "Nho xanh", "Nho xanh giòn ngọt, giàu chất chống oxy hóa"));
        list.add(new HoaQua(R.drawable.chuoi, "Chuối sứ", "Chuối sứ chín, thích hợp để nấu chè"));
        list.add(new HoaQua(R.drawable.tao, "Táo xanh", "Táo xanh chua nhẹ, giòn mát"));
        list.add(new HoaQua(R.drawable.nho, "Nho khô", "Nho phơi khô, thường dùng làm bánh kẹo"));
        list.add(new HoaQua(R.drawable.chuoi, "Chuối tiêu", "Chuối tiêu dài, thơm ngọt, dễ ăn"));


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

