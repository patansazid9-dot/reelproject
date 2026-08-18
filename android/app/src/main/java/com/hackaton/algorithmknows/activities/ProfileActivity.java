package com.hackaton.algorithmknows.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hackaton.algorithmknows.R;
import com.hackaton.algorithmknows.adapters.EvolutionAdapter;
import com.hackaton.algorithmknows.adapters.RecommendationAdapter;
import com.hackaton.algorithmknows.adapters.RejectedAdapter;
import com.hackaton.algorithmknows.engine.RecommendationEngine;
import com.hackaton.algorithmknows.models.InterestProfile;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvPrimary;
    private TextView tvConfidence;
    private RecyclerView rvRecommendations;
    private RecyclerView rvRejected;
    private RecyclerView rvEvolution;
    private Button btnNavDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        initViews();
        setupProfileData();
        setupListeners();
    }

    private void initViews() {
        tvPrimary = findViewById(R.id.tv_profile_primary);
        tvConfidence = findViewById(R.id.tv_profile_confidence);
        rvRecommendations = findViewById(R.id.rv_recommendations);
        rvRejected = findViewById(R.id.rv_rejected);
        rvEvolution = findViewById(R.id.rv_evolution);
        btnNavDashboard = findViewById(R.id.btn_nav_dash_from_profile);

        rvRecommendations.setLayoutManager(new LinearLayoutManager(this));
        rvRejected.setLayoutManager(new LinearLayoutManager(this));
        rvEvolution.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupProfileData() {
        InterestProfile profile = RecommendationEngine.getInterestProfile();

        tvPrimary.setText(profile.getPrimaryInterest());
        tvConfidence.setText(Math.round(profile.getConfidence() * 100) + "% Confidence • Learning Intent: " + profile.getLearningIntent());

        // Recommendations Adapter
        RecommendationAdapter recAdapter = new RecommendationAdapter(
                RecommendationEngine.getRecommendations(),
                item -> {
                    Intent intent = new Intent(ProfileActivity.this, VideoPlayerActivity.class);
                    intent.putExtra("REEL_ITEM", item);
                    startActivity(intent);
                }
        );
        rvRecommendations.setAdapter(recAdapter);

        // Rejected Anti-Hype Adapter
        RejectedAdapter rejectedAdapter = new RejectedAdapter(RecommendationEngine.getRejectedRecommendations());
        rvRejected.setAdapter(rejectedAdapter);

        // Evolution Timeline Adapter
        EvolutionAdapter evolutionAdapter = new EvolutionAdapter(RecommendationEngine.getEvolutionTimeline());
        rvEvolution.setAdapter(evolutionAdapter);
    }

    private void setupListeners() {
        btnNavDashboard.setOnClickListener(v -> finish());
    }
}
