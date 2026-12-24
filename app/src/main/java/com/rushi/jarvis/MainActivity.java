package com.rushi.jarvis;

import android.app.Activity;
import android.app.SearchManager;
import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.speech.RecognizerIntent;
import android.widget.Button;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Button mic = new Button(this);
        mic.setText("🎤 Gaana bolo");
        mic.setOnClickListener(v -> listen());
        setContentView(mic);
    }

    void listen() {
