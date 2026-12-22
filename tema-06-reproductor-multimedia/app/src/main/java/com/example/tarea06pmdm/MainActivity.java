package com.example.tarea06pmdm;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private VideoView videoView;
    private MediaPlayer mediaPlayer;
    private boolean detenido = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Reproducción automática de vídeo con VideoView y MediaController
        videoView = findViewById(R.id.videoView);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        Uri uriVideo = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video);
        videoView.setVideoURI(uriVideo);
        videoView.start();

        // Reproducción automática de audio desde res/raw con MediaPlayer
        iniciarAudio();

        // Botones de control de audio
        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnPausa = findViewById(R.id.btnPausa);
        Button btnContinuar = findViewById(R.id.btnContinuar);
        Button btnDetener = findViewById(R.id.btnDetener);

        btnPlay.setOnClickListener(v -> {
            if (mediaPlayer == null || detenido) {
                iniciarAudio();
            } else if (!mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        });

        btnPausa.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });

        btnContinuar.setOnClickListener(v -> {
            if (mediaPlayer != null && !mediaPlayer.isPlaying() && !detenido) {
                mediaPlayer.start();
            }
        });

        btnDetener.setOnClickListener(v -> {
            if (mediaPlayer != null && !detenido) {
                mediaPlayer.stop();
                detenido = true;
            }
        });
    }

    private void iniciarAudio() {
        liberarAudio();
        mediaPlayer = MediaPlayer.create(this, R.raw.audio1);
        if (mediaPlayer != null) {
            detenido = false;
            mediaPlayer.start();
        }
    }

    private void liberarAudio() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        liberarAudio();
    }
}