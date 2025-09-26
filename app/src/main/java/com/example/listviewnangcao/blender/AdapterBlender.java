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

public class AdapterBlender extends BaseAdapter {
    private Context context;
    private int layout;
    private List<Blender> list;

    public AdapterBlender(Context context, int layout, List<Blender> list) {
        this.context = context;
        this.layout = layout;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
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
        RatingBar ratingBar = view.findViewById(R.id.ratingBar);
        TextView txtSoDanhGia = view.findViewById(R.id.txtSoDanhGia);
        TextView txtTrangThai = view.findViewById(R.id.txtTrangThai);
        TextView txtViTri = view.findViewById(R.id.txtViTri);
        TextView txtGia = view.findViewById(R.id.txtGia);

        // Gán dữ liệu
        Blender sp = list.get(i);
        imgAvt.setImageResource(sp.getHinh());
        txtTen.setText(sp.getTen());
        ratingBar.setRating(sp.getRating());
        txtSoDanhGia.setText("(" + sp.getSoDanhGia() + ")");
        txtTrangThai.setText(sp.getTrangThai());
        txtViTri.setText(sp.getViTri());
        txtGia.setText("$" + sp.getGia());

        return view;
    }
}
