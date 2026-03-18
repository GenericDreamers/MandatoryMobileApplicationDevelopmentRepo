package com.example.lecture5;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class MyWorker extends Worker { //Use Workers when we want the app to do stuff even when the user isn't using the app
    public MyWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        Log.d("debug","Đồng bộ dữ liệu");
        return Result.success();
    }
}
