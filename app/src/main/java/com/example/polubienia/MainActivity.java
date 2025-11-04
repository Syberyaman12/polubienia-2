package com.example.polubienia;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    private int polubienia = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageView imageHolder = findViewById(R.id.imageView);
        imageHolder.setImageResource(R.drawable.obraz);
        TextView likeCounter = findViewById(R.id.likesCounter);
        Button polub, usun;
        polub = findViewById(R.id.polub);
        usun = findViewById(R.id.usuń);

        likeCounter.setText(polubienia + " polubień");
        polub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                polubienia += 1;
                likeCounter.setText(polubienia + " polubień");
            }
        });

        usun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(polubienia > 0){
                    polubienia -= 1;
                    likeCounter.setText(polubienia + " polubień");
                }
            }
        });

    }
}