package com.hackaton.algorithmknows.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hackaton.algorithmknows.R;

import java.util.List;
import java.util.Map;

public class InterestMapAdapter extends RecyclerView.Adapter<InterestMapAdapter.ViewHolder> {

    private final List<Map.Entry<String, Integer>> domainEntries;

    public InterestMapAdapter(List<Map.Entry<String, Integer>> domainEntries) {
        this.domainEntries = domainEntries;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_interest_map, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Map.Entry<String, Integer> entry = domainEntries.get(position);
        holder.tvDomainName.setText(entry.getKey());
        holder.tvMatchPercent.setText(entry.getValue() + "% Match");
        holder.pbDomainMatch.setProgress(entry.getValue());
    }

    @Override
    public int getItemCount() {
        return domainEntries != null ? domainEntries.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDomainName, tvMatchPercent;
        ProgressBar pbDomainMatch;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDomainName = itemView.findViewById(R.id.tv_domain_name);
            tvMatchPercent = itemView.findViewById(R.id.tv_match_percent);
            pbDomainMatch = itemView.findViewById(R.id.pb_domain_match);
        }
    }
}
