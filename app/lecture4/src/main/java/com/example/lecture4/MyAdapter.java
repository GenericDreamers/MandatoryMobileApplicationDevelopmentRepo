package com.example.lecture4;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyViewHolder>  { //used to adapt the contents of a database to the views
    ArrayList list;
    Context context;
    MyAdapter(ArrayList list, Context context){
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_row, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.title.setText(list.get(position).toString());
        //alert dialog demonstration
        holder.title.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Student Information");
            builder.setMessage(list.get(position).toString());
            builder.setPositiveButton("Yes",(dialog, which) -> {});
            builder.setNegativeButton("No",(dialog, which) -> {});
            builder.setNeutralButton("Cancel",(dialog, which) -> {});
            builder.create().show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
