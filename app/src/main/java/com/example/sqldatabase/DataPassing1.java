package com.example.sqldatabase;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class DataPassing1 extends Activity {
    EditText edname, edphone;
    Button btnSubmit;
    TextView tvResult;

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.datapassing1);

        edname = findViewById(R.id.Name);
        edphone = findViewById(R.id.Phone);
        btnSubmit = findViewById(R.id.Submit);
        tvResult = findViewById(R.id.Result);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(DataPassing1.this, DataPassing2.class);

                in.putExtra("Name", edname.getText().toString());
                in.putExtra("Phone", Integer.parseInt(edphone.getText().toString()));
                startActivity(in);
            }
        });
    }
}
