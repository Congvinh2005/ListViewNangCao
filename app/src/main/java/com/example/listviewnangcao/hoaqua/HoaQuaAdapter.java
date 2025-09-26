package com.example.listviewnangcao.hoaqua;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.listviewnangcao.R;
import com.example.listviewnangcao.weather.Weather;

import java.util.List;

public class HoaQuaAdapter extends BaseAdapter {
    Context context;
    int layout;
    List<HoaQua> list;

    public HoaQuaAdapter(Context context, int layout, List<HoaQua> list) {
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
        // ánh xạ các control trên view đấy


        ImageView imaAvatars = view.findViewById(R.id.imgAvatar);
        TextView txtvTenQua= view.findViewById(R.id.txtvTenQua);
        TextView txtvMoTa = view.findViewById(R.id.txtvMoTa);
        // gán dữ liệu vào các control trên view
        imaAvatars.setImageResource(list.get(i).getImgAvatar());
        txtvTenQua.setText(list.get(i).getTenQua());
        txtvMoTa.setText(list.get(i).getMoTa());



        return view;
    }
}
