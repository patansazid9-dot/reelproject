package com.hackaton.algorithmknows.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hackaton.algorithmknows.R;
import com.hackaton.algorithmknows.adapters.InteractionAdapter;
import com.hackaton.algorithmknows.adapters.InterestMapAdapter;
import com.hackaton.algorithmknows.engine.RecommendationEngine;
import com.hackaton.algorithmknows.models.InteractionItem;
import com.hackaton.algorithmknows.models.InterestProfile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvInterestMap;
    private RecyclerView rvInteractions;
    private Button btnRunAnalysis;
    private Button btnNavProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupInterestMap();
        setupInteractionHistory();
        setupListeners();
    }

    private void initViews() {
        rvInterestMap = findViewById(R.id.rv_interest_map);
        rvInteractions = findViewById(R.id.rv_interactions);
        btnRunAnalysis = findViewById(R.id.btn_run_analysis);
        btnNavProfile = findViewById(R.id.btn_nav_profile);

        rvInterestMap.setLayoutManager(new LinearLayoutManager(this));
        rvInteractions.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
    }

    private void setupInterestMap() {
        InterestProfile profile = RecommendationEngine.getInterestProfile();
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(profile.getDomainMatchScores().entrySet());
        
        InterestMapAdapter adapter = new InterestMapAdapter(entries);
        rvInterestMap.setAdapter(adapter);
    }

    private void setupInteractionHistory() {
        List<InteractionItem> seedReels = RecommendationEngine.getSeedReels();

        InteractionAdapter adapter = new InteractionAdapter(seedReels, item -> {
            // Open Video Player Activity
            Intent intent = new Intent(MainActivity.this, VideoPlayerActivity.class);
            intent.putExtra("REEL_ITEM", item);
            startActivity(intent);
        });

        rvInteractions.setAdapter(adapter);
    }

    private void setupListeners() {
        btnRunAnalysis.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AnalysisActivity.class);
            startActivity(intent);
        });

        btnNavProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }
}
