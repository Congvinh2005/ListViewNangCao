package com.example.listviewnangcao.blender;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.listviewnangcao.R;

import java.util.ArrayList;

public class MainBlender extends AppCompatActivity {
    ListView lvBlender;
    ArrayList<Blender> list;
    AdapterBlender adapter;
    ListView lvSanPham;
    ArrayList<SanPham> listSP;
    AdapterSanPham adapterSP;

    Button btnTimKiem;
    EditText edtSearch;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shop_main);

        mapping();
        mapping2();

        btnTimKiem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String searchText = edtSearch.getText().toString().trim().toLowerCase();

                if (searchText.equals("blender")) {
                    adapter = new AdapterBlender(MainBlender.this, R.layout.activity_line_blender, list);
                    lvBlender.setAdapter(adapter);

                } else if (searchText.equals("quanao")) {
                    adapterSP = new AdapterSanPham(MainBlender.this, R.layout.activity_line_sanpham, listSP);
                    lvBlender.setAdapter(adapterSP);

                } else {
                    Toast.makeText(MainBlender.this,
                            "Vui lòng nhập từ khóa phù hợp",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private void mapping(){
        lvBlender = findViewById(R.id.lvBlender);
        btnTimKiem = findViewById(R.id.btnTimKiem);
        edtSearch = findViewById(R.id.edtSearch);

        list = new ArrayList<>();
        list.add(new Blender(R.drawable.may_xay_1, "Oster Designed for Life 7-Speed Blender", 59.88, 4.0f, 204, "In Stock", "Aisle H1"));
        list.add(new Blender(R.drawable.may_xay_2, "Ninja Professional Blender", 89.00, 4.5f, 11, "In Stock", "Aisle H1"));
        list.add(new Blender(R.drawable.may_xay_3, "Rival 6-Speed Blender, Black", 13.47, 3.5f, 50, "In Stock", "Aisle H1"));
        list.add(new Blender(R.drawable.may_xay_4, "Rival 6-Speed Blender, Black", 13.47, 3.5f, 50, "In Stock", "Aisle H1"));
        list.add(new Blender(R.drawable.may_xay_1, "Oster Designed for Life 7-Speed Blender", 59.88, 4.0f, 204, "In Stock", "Aisle H1"));
        list.add(new Blender(R.drawable.may_xay_2, "Ninja Professional Blender", 89.00, 4.5f, 11, "In Stock", "Aisle H1"));
        list.add(new Blender(R.drawable.may_xay_3, "Rival 6-Speed Blender, Black", 13.47, 2.5f, 50, "Lost Stock", "Aisle H1"));
        list.add(new Blender(R.drawable.may_xay_4, "Rival 6-Speed Blender, Black", 13.47, 1.5f, 50, "In Stock", "Aisle H1"));;

//        adapter = new AdapterBlender(this, R.layout.activity_line_blender, list);
//        lvSanPham.setAdapter(adapter);
    }

    private void mapping2(){

//        lvSanPham = findViewById(R.id.lvSanPham);
//        btnTimKiem = findViewById(R.id.btnTimKiem);
//        edtSearch = findViewById(R.id.edtSearch);

        listSP = new ArrayList<>();
        listSP.add(new SanPham(R.drawable.vay, "Oster Designed for Life 7-Speed Blender", "59.88", "Aisle H1"));
        listSP.add(new SanPham(R.drawable.mu_vanh, "Oster Designed for Life 7-Speed Blender", "59.88", "Aisle H1"));
        listSP.add(new SanPham(R.drawable.quan, "Ninja Professional Blender", "89.00", "Aisle H2"));
        listSP.add(new SanPham(R.drawable.ao_khoac, "Rival 6-Speed Blender, Black", "13.47", "Aisle H3"));
        listSP.add(new SanPham(R.drawable.giay ,"Hamilton Beach Power Elite Blender", "39.99", "Aisle H4"));
        listSP.add(new SanPham(R.drawable.guoc_di, "KitchenAid 5-Speed Diamond Blender", "99.95", "Aisle H5"));
        listSP.add(new SanPham(R.drawable.khan_quang_co, "Black+Decker Crush Master 10-Speed Blender", "29.95", "Aisle H6"));
        listSP.add(new SanPham(R.drawable.mu_vanh, "Cuisinart SmartPower Duet Blender", "79.99", "Aisle H7"));
        listSP.add(new SanPham(R.drawable.quan, "NutriBullet Pro Plus Personal Blender", "119.00", "Aisle H8"));
        listSP.add(new SanPham(R.drawable.vay, "Breville Fresh & Furious Blender", "199.95", "Aisle H9"));
    }
}
