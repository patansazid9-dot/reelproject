package com.hackaton.algorithmknows.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hackaton.algorithmknows.R;
import com.hackaton.algorithmknows.models.RejectedRecommendation;

import java.util.List;

public class RejectedAdapter extends RecyclerView.Adapter<RejectedAdapter.ViewHolder> {

    private final List<RejectedRecommendation> items;

    public RejectedAdapter(List<RejectedRecommendation> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rejected, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RejectedRecommendation item = items.get(position);
        holder.tvTitle.setText(item.getItem() != null ? item.getItem().getTitle() : "Clickbait Reel");
        holder.tvBadge.setText("REJECTED (" + item.getHypeScore() + "% Hype)");
        holder.tvReason.setText(item.getRejectionReason());
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvBadge, tvReason;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_rejected_title);
            tvBadge = itemView.findViewById(R.id.tv_rejected_badge);
            tvReason = itemView.findViewById(R.id.tv_rejected_reason);
        }
    }
}
