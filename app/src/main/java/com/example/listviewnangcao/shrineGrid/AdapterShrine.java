package com.example.listviewnangcao.shrineGrid;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.listviewnangcao.R;

import java.util.List;
public class AdapterShrine extends BaseAdapter {
    Context context;
    int layout;
    List<Shrine> list;   //  sửa lại thành Shrine

    public AdapterShrine(Context context, int layout, List<Shrine> list) {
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
        return list.get(position);   //  trả về Shrine
    }

    @Override
    public long getItemId(int position) {
        return position;  // trả về id theo vị trí
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(layout, null);
            holder = new ViewHolder();
            holder.imgProduct = convertView.findViewById(R.id.imgProduct);
            holder.txtName = convertView.findViewById(R.id.txtName);
            holder.txtPrice = convertView.findViewById(R.id.txtPrice);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        //  lấy dữ liệu từ Shrine
        Shrine product = list.get(position);
        holder.imgProduct.setImageResource(product.getImage());
        holder.txtName.setText(product.getName());
        holder.txtPrice.setText(product.getPrice());

        return convertView;


        
    }

    private class ViewHolder {
        ImageView imgProduct;
        TextView txtName, txtPrice;
    }
}
