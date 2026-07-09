package com.example.completeserver;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
        EditText etName, etPhone, etEmail;
        Button btnLoad;
        ListView listView;
        MyAdapter myAdapter = new MyAdapter();
        HashMap<String, String> hashMapOne = new HashMap<>();
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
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

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        btnLoad = findViewById(R.id.btnLoad);
        listView = findViewById(R.id.listView);
        dataCenter();
        listView.setAdapter(myAdapter);

    } //lastBracketFirst
    public class MyAdapter extends BaseAdapter{
        LayoutInflater layoutInflater;
        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            layoutInflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View myView = layoutInflater.inflate(R.layout.layout,parent,false);
            ImageView imageLayout = myView.findViewById(R.id.imageLayout);
            TextView nameLayout = myView.findViewById(R.id.nameLayout);
            TextView phoneLayout = myView.findViewById(R.id.phoneLayout);
            TextView emailLayout = myView.findViewById(R.id.emailLayout);
            TextView itemNumberLayout = myView.findViewById(R.id.itemNumberLayout);

            HashMap<String, String> hashMapTwo = arrayList.get(position);
            String imageStringConnectionOne = hashMapTwo.get("imageDataCenter");
            String nameStringConnectionOne = hashMapTwo.get("nameDataCenter");
            String phoneStringConnectionOne = hashMapTwo.get("phoneDataCenter");
            String emailStringConnectionOne = hashMapTwo.get("emailDataCenter");

            Glide.with(MainActivity.this).load(imageStringConnectionOne).into(imageLayout);
            nameLayout.setText(nameStringConnectionOne);
            phoneLayout.setText(phoneStringConnectionOne);
            emailLayout.setText(emailStringConnectionOne);
            itemNumberLayout.setText("" + (position + 1));

            return myView;
        }
    } //myAdapterLast
    public void dataCenter(){
        btnLoad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String image = "https://i.pinimg.com/736x/d1/70/43/d1704363a554f380c7630facf50ff78b.jpg"; // ডামি ইমেজ

                if (name.isEmpty() || phone.isEmpty() || email.isEmpty()){
                    return;
                }

                String insertURL = "http://192.168.0.107/professional/insertion.php";
                StringRequest insertRequest = new StringRequest(Request.Method.POST, insertURL, new Response.Listener<String>() {
                    @Override
                    public void onResponse(String s) {
                        etName.setText("");
                        etPhone.setText("");
                        etEmail.setText("");
                        dataCenter(); // ইনসার্ট শেষে লিস্ট রিফ্রেশ করার জন্য আবার কল করা হলো
                    }
                }, new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        volleyError.printStackTrace();
                    }
                })
                {
                    @Override
                    protected java.util.Map<String, String> getParams() {
                        HashMap<String, String> params = new HashMap<>();
                        params.put("namePHP", name);
                        params.put("phonePHP", phone);
                        params.put("emailPHP", email);
                        params.put("imagePHP", image);
                        return params;
                    }
                };
                RequestQueue insertQueue = Volley.newRequestQueue(MainActivity.this);
                insertQueue.add(insertRequest);
            }
        }); //buttonLoadLast

        RequestQueue queue = Volley.newRequestQueue(this);
        String url = "http://192.168.0.107/professional/fetch.php";
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONArray jsonArray = new JSONArray(response);
                            arrayList.clear();
                            for (int i=0; i<jsonArray.length(); i++){
                                JSONObject jsonObject = jsonArray.getJSONObject(i);

                                String imageStringConnectionTwo = jsonObject.getString("imagePHP");
                                String nameStringConnectionTwo = jsonObject.getString("namePHP");
                                String phoneStringConnectionTwo = jsonObject.getString("phonePHP");
                                String emailStringConnectionTwo = jsonObject.getString("emailPHP");

                                hashMapOne = new HashMap<>();
                                hashMapOne.put("imageDataCenter", imageStringConnectionTwo);
                                hashMapOne.put("nameDataCenter", nameStringConnectionTwo);
                                hashMapOne.put("phoneDataCenter", phoneStringConnectionTwo);
                                hashMapOne.put("emailDataCenter", emailStringConnectionTwo);
                                arrayList.add(hashMapOne);

                            }
                            myAdapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
            }
        });
        queue.add(stringRequest);

    } //dataCenterLast
} //lastBracketLast