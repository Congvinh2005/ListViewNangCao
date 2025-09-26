package com.example.listviewnangcao.recycleview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.listviewnangcao.R;

import java.util.List;

public class ShrineAdapter extends RecyclerView.Adapter<ShrineAdapter.ViewHolder> {

    private Context context;
    private List<Shrine> shrineList;

    public ShrineAdapter(Context context, List<Shrine> shrineList) {
        this.context = context;
        this.shrineList = shrineList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_shrine, parent, false);
        return new ViewHolder(view);


    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Shrine shrine = shrineList.get(position);
        holder.imgProduct.setImageResource(shrine.getImage());
        holder.txtName.setText(shrine.getName());
        holder.txtPrice.setText(shrine.getPrice());
    }

    @Override
    public int getItemCount() {
        return shrineList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView txtName, txtPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            txtName = itemView.findViewById(R.id.txtName);
            txtPrice = itemView.findViewById(R.id.txtPrice);
        }
    }
}
