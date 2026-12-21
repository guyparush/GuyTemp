package com.katza.guyprojectapplication;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class FootballApi {

    private static final String API_KEY = "743698cfeb0d9b64a21a7131a2a1e9af";
    private static final String BASE_URL =
            "https://v3.football.api-sports.io/";

    private RequestQueue requestQueue;

    public FootballApi(Context context) {
        requestQueue = Volley.newRequestQueue(context);
    }

    public void getPlayers() {

        String url = BASE_URL +
                "players?league=383&season=2026&page=1";

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        Log.d("FootballApi", "Response: " + response);

                        int results = response.getInt("results");
                        Log.d("FootballApi", "Players found: " + results);

                    } catch (Exception e) {
                        Log.e("FootballApi", "Parsing error", e);
                    }
                },
                error -> {
                    Log.e("FootballApi", "API error", error);
                }
        ) {
            @Override
            public java.util.Map<String, String> getHeaders() {
                java.util.Map<String, String> headers =
                        new java.util.HashMap<>();
                headers.put("x-apisports-key", API_KEY);
                return headers;
            }
        };

        requestQueue.add(request);
    }
}