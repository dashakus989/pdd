package com.example.pdd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class page1 extends AppCompatActivity {

    private TextView wrongText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        wrongText = findViewById(R.id.wrongText);
        wrongText.setVisibility(View.GONE);
    }

    public void vopr1(View view) {
        setRedButton((Button) view);
    }

    public void vopr2(View view) {
        setRedButton((Button) view);
    }

    public void vopr3(View view) {
        Intent intent = new Intent(this, FinalActivity.class);
        startActivity(intent);
    }

    public void vopr4(View view) {
        setRedButton((Button) view);
    }

    private void setRedButton(Button clickedButton) {
        findViewById(R.id.buttonVopr1).setBackgroundColor(0xFFD3D3D3);
        findViewById(R.id.buttonVopr2).setBackgroundColor(0xFFD3D3D3);
        findViewById(R.id.buttonVopr4).setBackgroundColor(0xFFD3D3D3);

        clickedButton.setBackgroundColor(0xFFFF0000);
        wrongText.setVisibility(View.VISIBLE);
    }
}