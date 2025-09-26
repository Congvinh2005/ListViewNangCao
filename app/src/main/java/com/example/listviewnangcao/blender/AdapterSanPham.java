package com.example.listviewnangcao.blender;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.example.listviewnangcao.R;

import java.util.List;

public class  AdapterSanPham extends BaseAdapter {
    private Context context;
    private int layout;
    private List<SanPham> listSP;

    public AdapterSanPham(Context context, int layout, List<SanPham> list) {
        this.context = context;
        this.layout = layout;
        this.listSP = list;
    }

    @Override
    public int getCount() {
        return listSP.size();
    }

    @Override
    public Object getItem(int position) {
        return listSP.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(layout, null);
        }

        // Ánh xạ
        ImageView imgAvt = view.findViewById(R.id.imgSanPham);
        TextView txtTen = view.findViewById(R.id.txtTen);
        TextView txtGia = view.findViewById(R.id.txtGia);
        TextView txtMoTa = view.findViewById(R.id.txtMoTa);

        // Gán dữ liệu
        SanPham sp = listSP.get(i);
        imgAvt.setImageResource(sp.getHinh());
        txtTen.setText(sp.getTen());
        txtGia.setText("$" + sp.getGia());
        txtMoTa.setText(sp.getMoTa());

        return view;
    }
}

