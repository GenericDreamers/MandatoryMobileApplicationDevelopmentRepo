package com.example.lecture5;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

import java.io.InputStream;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

public class MyThread extends Thread {
    String imageUrl;
    Context context;

    public MyThread(String imageUrl, Context context) {
        this.imageUrl = imageUrl;
        this.context = context;
    }

    @Override
    public void run() {
        try {
            URL url = new URL(imageUrl);
            HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
            connection.connect();
            InputStream is = connection.getInputStream();
            Bitmap bitmap = BitmapFactory.decodeStream(is);
            ImageView imageView = ((Activity)context).findViewById(R.id.imageView);
            ((Activity)context).runOnUiThread(() -> { //Can't change views on a background task, have to call UiThread
                imageView.setImageBitmap(bitmap);
            });
            is.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
