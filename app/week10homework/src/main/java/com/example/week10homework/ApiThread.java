package com.example.week10homework;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiThread extends Thread {
    MainActivity activity;
    public ApiThread(MainActivity activity) {
        this.activity = activity;
    }

    @Override
    public void run() {
        try {
            URL url = new URL("https://dummyjson.com/quotes/random");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            InputStream inputStream = connection.getInputStream();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream)
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject quote = new JSONObject(response.toString());
            String content = quote.getString("quote");
            String author = quote.getString("author");

            String result = '"' + content + '"' + "\n - " + author;

            activity.runOnUiThread(() -> {
                activity.textViewQuote.setText(result);
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}