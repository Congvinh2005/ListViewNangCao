package com.example.listviewnangcao.football;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.listviewnangcao.R;

import java.util.List;

public class FootballAdapter extends BaseAdapter {
    Context context;
    int layout;
    List<Football> list;

    public FootballAdapter(Context context, int layout, List<Football> list) {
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
        TextView txtHoTen = view.findViewById(R.id.txtvHoTen);
        TextView txtMoTa = view.findViewById(R.id.txtvMoTa);
//        TextView txtNgaySinh = convertView.findViewById(R.id.txtvNgaySinh);
//        TextView txtClub = convertView.findViewById(R.id.txtvClub);
        ImageView imgFlag = view.findViewById(R.id.imgFlag);
        Football football = list.get(i);
        imaAvatars.setImageResource(football.getImgAvatar());
        txtHoTen.setText(football.getHoTen());
//        txtNgaySinh.setText(football.getNgaySinh());
//        txtClub.setText(football.getClub());
        txtMoTa.setText(football.getNgaySinh() + " " + football.getClub());
        imgFlag.setImageResource(football.getFlag());
        return view;
    }
}
