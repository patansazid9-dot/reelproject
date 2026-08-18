package com.hackaton.algorithmknows.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hackaton.algorithmknows.R;
import com.hackaton.algorithmknows.models.InteractionItem;
import com.hackaton.algorithmknows.models.Recommendation;

import java.util.List;

public class RecommendationAdapter extends RecyclerView.Adapter<RecommendationAdapter.ViewHolder> {

    public interface OnPlayClickListener {
        void onPlayClick(InteractionItem item);
    }

    private final List<Recommendation> items;
    private final OnPlayClickListener listener;

    public RecommendationAdapter(List<Recommendation> items, OnPlayClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recommendation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Recommendation rec = items.get(position);
        InteractionItem reel = rec.getRecommendedItem();

        holder.tvCategory.setText(rec.getCategory() + " • " + rec.getDifficulty());
        holder.tvScore.setText(rec.getMatchScore() + "% Match");
        holder.tvTitle.setText(reel != null ? reel.getTitle() : "Recommended Reel");
        holder.tvCreator.setText(reel != null ? "by " + reel.getCreator() : "");
        holder.tvReason.setText(rec.getWhyThisRecommendation());

        holder.btnPlay.setOnClickListener(v -> {
            if (listener != null && reel != null) {
                listener.onPlayClick(reel);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory, tvScore, tvTitle, tvCreator, tvReason;
        Button btnPlay;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tv_rec_category);
            tvScore = itemView.findViewById(R.id.tv_rec_score);
            tvTitle = itemView.findViewById(R.id.tv_rec_title);
            tvCreator = itemView.findViewById(R.id.tv_rec_creator);
            tvReason = itemView.findViewById(R.id.tv_rec_reason);
            btnPlay = itemView.findViewById(R.id.btn_play_recommendation);
        }
    }
}
