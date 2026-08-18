package com.hackaton.algorithmknows.activities;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.hackaton.algorithmknows.R;
import com.hackaton.algorithmknows.models.InteractionItem;

import java.util.Locale;

public class VideoPlayerActivity extends AppCompatActivity {

    private VideoView vvPlayer;
    private TextView tvCategory;
    private TextView tvTitle;
    private ImageButton btnClose;
    private ImageButton btnCenterPlay;
    private ProgressBar pbLoading;
    private LinearLayout llErrorState;
    private Button btnRetry;
    private SeekBar sbProgress;
    private TextView tvCurrentTime;
    private TextView tvTotalDuration;
    private ImageButton btnPlayPause;
    private ImageButton btnMuteUnmute;
    private ImageButton btnFullscreen;
    private TextView tvCaption;
    private TextView tvMetrics;

    private InteractionItem reelItem;
    private MediaPlayer mediaPlayer;
    private boolean isPlaying = false;
    private boolean isMuted = false;

    private final Handler progressHandler = new Handler(Looper.getMainLooper());
    private final Runnable updateProgressTask = new Runnable() {
        @Override
        public void run() {
            if (vvPlayer != null && vvPlayer.isPlaying()) {
                int current = vvPlayer.getCurrentPosition();
                sbProgress.setProgress(current);
                tvCurrentTime.setText(formatTime(current));
                progressHandler.postDelayed(this, 500);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        reelItem = (InteractionItem) getIntent().getSerializableExtra("REEL_ITEM");

        initViews();
        setupMetadata();
        setupListeners();
        loadVideoSource();
    }

    private void initViews() {
        vvPlayer = findViewById(R.id.vv_player);
        tvCategory = findViewById(R.id.tv_player_category);
        tvTitle = findViewById(R.id.tv_player_title);
        btnClose = findViewById(R.id.btn_close_player);
        btnCenterPlay = findViewById(R.id.btn_center_play);
        pbLoading = findViewById(R.id.pb_video_loading);
        llErrorState = findViewById(R.id.ll_error_state);
        btnRetry = findViewById(R.id.btn_retry_video);
        sbProgress = findViewById(R.id.sb_video_progress);
        tvCurrentTime = findViewById(R.id.tv_current_time);
        tvTotalDuration = findViewById(R.id.tv_total_duration);
        btnPlayPause = findViewById(R.id.btn_play_pause);
        btnMuteUnmute = findViewById(R.id.btn_mute_unmute);
        btnFullscreen = findViewById(R.id.btn_fullscreen);
        tvCaption = findViewById(R.id.tv_player_caption);
        tvMetrics = findViewById(R.id.tv_player_metrics);
    }

    private void setupMetadata() {
        if (reelItem != null) {
            tvCategory.setText(reelItem.getCategory());
            tvTitle.setText("\"" + reelItem.getTitle() + "\"");
            tvCaption.setText("Caption: \"" + reelItem.getCaption() + "\"");
            tvMetrics.setText("Engagement Score: " + Math.round(reelItem.getEngagementScore())
                    + " | Watched: " + Math.round(reelItem.getWatchPercentage()) + "%");
        }
    }

    private void loadVideoSource() {
        pbLoading.setVisibility(View.VISIBLE);
        llErrorState.setVisibility(View.GONE);
        btnCenterPlay.setVisibility(View.GONE);

        Uri videoUri = resolveVideoUri();

        if (videoUri != null) {
            vvPlayer.setVideoURI(videoUri);
        } else {
            showErrorState("Video resource is unavailable on local storage.");
        }
    }

    private Uri resolveVideoUri() {
        if (reelItem == null) return null;

        // Map category to raw resources if available
        String cat = reelItem.getCategory().toLowerCase();
        int rawId = 0;

        if (cat.contains("meme") || cat.contains("programming")) {
            rawId = getResources().getIdentifier("programming", "raw", getPackageName());
        } else if (cat.contains("career")) {
            rawId = getResources().getIdentifier("career", "raw", getPackageName());
        } else if (cat.contains("dsa")) {
            rawId = getResources().getIdentifier("dsa", "raw", getPackageName());
        } else if (cat.contains("hardware")) {
            rawId = getResources().getIdentifier("hardware", "raw", getPackageName());
        } else if (cat.contains("ai")) {
            rawId = getResources().getIdentifier("ai", "raw", getPackageName());
        } else if (cat.contains("system")) {
            rawId = getResources().getIdentifier("system", "raw", getPackageName());
        }

        if (rawId != 0) {
            return Uri.parse("android.resource://" + getPackageName() + "/" + rawId);
        }

        // Fallback: If URL provided
        if (reelItem.getVideoUrl() != null && reelItem.getVideoUrl().startsWith("http")) {
            return Uri.parse(reelItem.getVideoUrl());
        }

        return null;
    }

    private void setupListeners() {
        btnClose.setOnClickListener(v -> finish());

        btnRetry.setOnClickListener(v -> loadVideoSource());

        btnPlayPause.setOnClickListener(v -> togglePlayPause());
        btnCenterPlay.setOnClickListener(v -> togglePlayPause());

        btnMuteUnmute.setOnClickListener(v -> toggleMute());

        vvPlayer.setOnPreparedListener(mp -> {
            mediaPlayer = mp;
            pbLoading.setVisibility(View.GONE);
            int duration = vvPlayer.getDuration();
            sbProgress.setMax(duration);
            tvTotalDuration.setText(formatTime(duration));

            vvPlayer.start();
            isPlaying = true;
            btnPlayPause.setImageResource(R.drawable.ic_pause);
            progressHandler.post(updateProgressTask);
        });

        vvPlayer.setOnCompletionListener(mp -> {
            isPlaying = false;
            btnPlayPause.setImageResource(R.drawable.ic_play);
            btnCenterPlay.setVisibility(View.VISIBLE);
            progressHandler.removeCallbacks(updateProgressTask);
        });

        vvPlayer.setOnErrorListener((mp, what, extra) -> {
            pbLoading.setVisibility(View.GONE);
            showErrorState("Unable to load or stream video media.");
            return true; // Error handled gracefully without crash
        });

        sbProgress.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    vvPlayer.seekTo(progress);
                    tvCurrentTime.setText(formatTime(progress));
                }
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void togglePlayPause() {
        if (vvPlayer.isPlaying()) {
            vvPlayer.pause();
            isPlaying = false;
            btnPlayPause.setImageResource(R.drawable.ic_play);
            btnCenterPlay.setVisibility(View.VISIBLE);
            progressHandler.removeCallbacks(updateProgressTask);
        } else {
            vvPlayer.start();
            isPlaying = true;
            btnPlayPause.setImageResource(R.drawable.ic_pause);
            btnCenterPlay.setVisibility(View.GONE);
            progressHandler.post(updateProgressTask);
        }
    }

    private void toggleMute() {
        if (mediaPlayer != null) {
            isMuted = !isMuted;
            if (isMuted) {
                mediaPlayer.setVolume(0f, 0f);
                btnMuteUnmute.setImageResource(R.drawable.ic_volume_off);
            } else {
                mediaPlayer.setVolume(1f, 1f);
                btnMuteUnmute.setImageResource(R.drawable.ic_volume_up);
            }
        }
    }

    private void showErrorState(String msg) {
        pbLoading.setVisibility(View.GONE);
        llErrorState.setVisibility(View.VISIBLE);
    }

    private String formatTime(int ms) {
        int seconds = (ms / 1000) % 60;
        int minutes = (ms / (1000 * 60)) % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (vvPlayer != null && vvPlayer.isPlaying()) {
            vvPlayer.pause();
        }
        progressHandler.removeCallbacks(updateProgressTask);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (vvPlayer != null) {
            vvPlayer.stopPlayback();
        }
        progressHandler.removeCallbacks(updateProgressTask);
    }
}
