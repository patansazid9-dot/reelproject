package com.hackaton.algorithmknows.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hackaton.algorithmknows.R;
import com.hackaton.algorithmknows.models.InteractionItem;

import java.util.List;

public class InteractionAdapter extends RecyclerView.Adapter<InteractionAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(InteractionItem item);
    }

    private final List<InteractionItem> items;
    private final OnItemClickListener listener;

    public InteractionAdapter(List<InteractionItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_interaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        InteractionItem item = items.get(position);
        holder.tvCategory.setText(item.getCategory());
        holder.tvWatchPercent.setText(Math.round(item.getWatchPercentage()) + "% Watched");
        holder.tvTitle.setText(item.getTitle());
        holder.tvCreator.setText("by " + item.getCreator());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvWatchPercent, tvTitle, tvCreator;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tv_category);
            tvWatchPercent = itemView.findViewById(R.id.tv_watch_percent);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvCreator = itemView.findViewById(R.id.tv_creator);
        }
    }
}
