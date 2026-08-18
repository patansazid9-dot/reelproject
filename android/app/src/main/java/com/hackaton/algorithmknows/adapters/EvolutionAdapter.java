package com.hackaton.algorithmknows.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hackaton.algorithmknows.R;
import com.hackaton.algorithmknows.models.InterestEvolutionStep;

import java.util.List;

public class EvolutionAdapter extends RecyclerView.Adapter<EvolutionAdapter.ViewHolder> {

    private final List<InterestEvolutionStep> items;

    public EvolutionAdapter(List<InterestEvolutionStep> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_evolution, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        InterestEvolutionStep step = items.get(position);
        holder.tvDay.setText(step.getDay());
        holder.tvLabel.setText(step.getLabel() + " • " + step.getPrimaryDomain());
        holder.tvTrigger.setText("Trigger: \"" + step.getKeyTrigger() + "\"");
    }

    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDay, tvLabel, tvTrigger;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDay = itemView.findViewById(R.id.tv_evo_day);
            tvLabel = itemView.findViewById(R.id.tv_evo_label);
            tvTrigger = itemView.findViewById(R.id.tv_evo_trigger);
        }
    }
}
