package com.example.lecture5;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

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
        String[] imageUrls = {
                "https://cdnphoto.dantri.com.vn/dKwEgIQxv3uy11cnK2u6MzeHakA=/thumb_w/1920/2024/02/08/truong-dinh-minh-1707392151116.jpeg",
                "https://cdnphoto.dantri.com.vn/MYYEaximEv2miV5mHaPwIqMGCbs=/thumb_w/1920/2024/02/08/khanh-5-1707392071293.jpeg",
                "https://cdnphoto.dantri.com.vn/yMgz_lQ5ENSQ6Rt4IqMt9McMBD4=/thumb_w/1920/2024/02/08/nguyen-chi-nam-1707392151775.jpeg",
                "https://cdnphoto.dantri.com.vn/5DzKjBbhd0jlQYYiesx8l8wAIpE=/thumb_w/1920/2024/02/08/khanh-phan-1707392069747.jpeg",
                "https://cdnphoto.dantri.com.vn/5H40ie2jFK8vG7ZQr1coIN8cBTk=/thumb_w/1920/2024/02/08/chi-nam-1-1707392151754.jpeg",
                "https://cdnphoto.dantri.com.vn/8StTUh5H2ksYjb-On20KRSoV-24=/thumb_w/1920/2024/02/08/truong-minh-2-1707392151040.jpeg",
                "https://cdnphoto.dantri.com.vn/BUvPkO7gHuLPldq4ho3TO0BkSl4=/thumb_w/1920/2024/02/08/nguyen-chi-nam-1707408239678.jpeg",
                "https://cdnphoto.dantri.com.vn/y1e9r3JFky_sdgiADX4s1KxHAmc=/thumb_w/1920/2024/02/08/41783510043353411433580056253162888351545955n-1707392151094.jpeg"
        };
        int numberOfCores = Runtime.getRuntime().availableProcessors();
// Khởi tạo ThreadPool có số Thread cố định
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfCores);
        for (String url : imageUrls) {
            executorService.submit(new MyThread(url, this));
        }

        WorkRequest builder = new OneTimeWorkRequest.Builder(MyWorker.class).build();
        WorkRequest builder2 = new PeriodicWorkRequest.Builder( //minimum wait time between requests is 15 minutes
                MyWorker.class, 1, TimeUnit.DAYS
        ).build();
        WorkManager workManager = WorkManager.getInstance(this);
        workManager.enqueue(builder);
        workManager.enqueue(builder2);
        //services don't have UI and work in the background
    }
}