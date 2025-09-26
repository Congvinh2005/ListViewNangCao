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




package com.example.listviewnangcao.weather;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.listviewnangcao.R;

import java.util.ArrayList;
import java.util.List;

public class MainWeather extends AppCompatActivity {
    Button btnXemWeather;
    ListView lvWeather;
    List<Weather> list;
    WeatherAdapter adapter;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_weather);


        mapping();
        btnXemWeather.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(Main.this,FootballAdapter.class);
//                startActivity(intent);
                adapter = new WeatherAdapter(MainWeather.this, R.layout.activity_line_wether,list);
                lvWeather.setAdapter(adapter);
            }
        });


    }

    private void mapping() {
        btnXemWeather = findViewById(R.id.btnXemWeather);
        lvWeather = findViewById(R.id.lvWeather);
        list = new ArrayList<>();

        list.add(new Weather(R.drawable.comua,"Việt Nam","Có mưa nhẹ","23"));
        list.add(new Weather(R.drawable.coset,"Lon Don","Mây giông kèm theo sét","24"));
        list.add(new Weather(R.drawable.nang_mua,"Thái Lan","Nắng mưa thất thươờng","25"));
        list.add(new Weather(R.drawable.nhieu_may,"Hàn Quốc","Trời nhiều mây không mưa","22"));
        list.add(new Weather(R.drawable.troinang,"Trung Quốc","Trời nắng đẹp","28"));
        list.add(new Weather(R.drawable.comua,"Mỹ","Có mưa rải rác","21"));
        list.add(new Weather(R.drawable.troinang,"Nhật Bản","Trời quang nắng đẹp","26"));
        list.add(new Weather(R.drawable.comua,"Việt Nam","Có mưa nhẹ","23"));
        list.add(new Weather(R.drawable.coset,"Lon Don","Mây giông kèm theo sét","24"));
        list.add(new Weather(R.drawable.nang_mua,"Thái Lan","Nắng mưa thất thươờng","25"));
        list.add(new Weather(R.drawable.nhieu_may,"Hàn Quốc","Trời nhiều mây không mưa","22"));
        list.add(new Weather(R.drawable.troinang,"Trung Quốc","Trời nắng đẹp","28"));
        list.add(new Weather(R.drawable.comua,"Mỹ","Có mưa rải rác","21"));
        list.add(new Weather(R.drawable.troinang,"Nhật Bản","Trời quang nắng đẹp","26"));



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

