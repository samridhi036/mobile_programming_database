package com.example.sqldatabase;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;


public class mainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    RecyclerViewAdapter adapter;
    RecyclerView.LayoutManager layoutManager, layoutManager1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.recyclesql);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecyclerViewAdapter(this, new ArrayList<>());
        recyclerView.setAdapter(adapter);

        sqlDisplay();
    }

    private void sqlDisplay() {
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        String url = "http://192.168.1.111/test/getData.php";

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    Log.d("Response", response);
                    ResponseDisplay(response);
                },
                error -> Log.d("Volley Error", error.toString()));

        requestQueue.add(stringRequest);
    }

    private void ResponseDisplay(String response) {
        try {
            ArrayList<dataModel> dataList = new ArrayList<>();
            JSONObject jsonObject = new JSONObject(response);
            JSONArray array = jsonObject.getJSONArray("data");  //yo thau na database ko name rakhana hae//

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                int id = obj.getInt("sid");     //Changed from "id" to "sid"
                String name = obj.getString("name");
                String address = obj.getString("address");

                dataList.add(new dataModel(id, name, address));
            }

            layoutManager = new LinearLayoutManager(this);
//            layoutManager1 = new GridLayoutManager(this,2);
            recyclerView.setLayoutManager(layoutManager);
            adapter = new RecyclerViewAdapter(mainActivity.this, dataList);
            recyclerView.setAdapter(adapter);

        } catch (JSONException e) {
            Log.d("JSON Error", e.toString());
        }
    }
}

