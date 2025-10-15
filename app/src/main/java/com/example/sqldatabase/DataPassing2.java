package com.example.sqldatabase;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;

public class DataPassing2 extends Activity {
    Button btnOk;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.datapassing2);

        btnOk = findViewById(R.id.okay);

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = getIntent();
                String name = in.getStringExtra("Name");
                String phone = in.getStringExtra("Phone");
                startActivity(in);
            }
        });
    }
}
