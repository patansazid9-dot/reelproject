package com.hackaton.algorithmknows.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.hackaton.algorithmknows.R;

public class AnalysisActivity extends AppCompatActivity {

    private TextView tvStepTitle;
    private TextView tvStepDesc;
    private ProgressBar pbStepProgress;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private int currentStep = 0;

    private final String[] steps = {
            "Analyzing interaction history...",
            "Finding semantic relationships...",
            "Calculating technology interests...",
            "Applying anti-hype & quality filter...",
            "Generating recommendations..."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analysis);

        tvStepTitle = findViewById(R.id.tv_analysis_step_title);
        tvStepDesc = findViewById(R.id.tv_analysis_step_desc);
        pbStepProgress = findViewById(R.id.pb_analysis_step_progress);

        runNextStep();
    }

    private void runNextStep() {
        if (currentStep < steps.length) {
            tvStepDesc.setText(steps[currentStep]);
            int progress = (int) (((currentStep + 1) / (float) steps.length) * 100);
            pbStepProgress.setProgress(progress);

            currentStep++;
            handler.postDelayed(this::runNextStep, 700);
        } else {
            // Pipeline complete -> Launch ProfileActivity
            Intent intent = new Intent(AnalysisActivity.this, ProfileActivity.class);
            startActivity(intent);
            finish();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
