package com.example.appiagi2_26;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PaysAdapter extends RecyclerView.Adapter<PaysAdapter.ViewHolder> {

    ArrayList<String> paysList;
    Context context;

    public PaysAdapter(ArrayList<String> paysList, Context context) {
        this.paysList = paysList;
        this.context = context;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textPays;

        public ViewHolder(View itemView) {
            super(itemView);
            textPays = itemView.findViewById(R.id.textPays);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pays, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        holder.textPays.setText(paysList.get(position));

        // Modifier si clique
        holder.textPays.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Modifier pays");

            EditText input = new EditText(context);
            input.setText(paysList.get(position));
            builder.setView(input);

            builder.setPositiveButton("Modifier", (dialog, which) -> {
                paysList.set(position, input.getText().toString());
                notifyDataSetChanged();
            });

            builder.show();
        });

        // Supprimer si long click
        holder.textPays.setOnLongClickListener(v -> {
            paysList.remove(position);
            notifyDataSetChanged();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return paysList.size();
    }
}