package com.example.listviewnangcao.weather;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.listviewnangcao.R;

import java.util.List;

public class WeatherAdapter extends BaseAdapter {
    Context context;
    int layout;
    List<Weather> list;

    public WeatherAdapter(Context context, int layout, List<Weather> list) {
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
        TextView txtDiaChi = view.findViewById(R.id.txtvDiaChi);
        TextView txtMoTa = view.findViewById(R.id.txtvMoTa);
        TextView txtNhietDo = view.findViewById(R.id.txtvNhietDo);
        Weather weather = list.get(i);
        imaAvatars.setImageResource(weather.getImgAvatar());
        txtDiaChi.setText(weather.getDiaChi());
        txtMoTa.setText(weather.getMota());
        txtNhietDo.setText(weather.getNhietDo());


        return view;
    }
}
