package com.example.listviewnangcao.datnuoc;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.listviewnangcao.R;
import com.example.listviewnangcao.datnuoc.DatNuoc;
import com.example.listviewnangcao.weather.Weather;

import java.util.List;

public class DatNuocAdapter extends BaseAdapter {
    Context context;
    int layout;
    List<DatNuoc> list;

    public DatNuocAdapter(Context context, int layout, List<DatNuoc> list) {
        this.context = context;
        this.layout = layout;
        this.list = list;
    }

    @Override
    // trả về số lượng item trong list
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        view = inflater.inflate(layout, null);

        ImageView imaAvatars = view.findViewById(R.id.imgAvatar);
        TextView txtvTenNuoc = view.findViewById(R.id.txtvTenNuoc);
        TextView txtvDanSo = view.findViewById(R.id.txtvDanSo);       // chỗ hiển thị dân số
        TextView txtvDienTich = view.findViewById(R.id.txtvDienTich); // chỗ hiển thị diện tích

        DatNuoc dn = list.get(i);

        imaAvatars.setImageResource(dn.getImgAvatar());
        txtvTenNuoc.setText(dn.getTenNuoc());
        txtvDanSo.setText(String.valueOf(dn.getPopulation()));   // ép sang String
        txtvDienTich.setText(String.valueOf(dn.getArea()));      // ép sang String




        return view;
    }

}
