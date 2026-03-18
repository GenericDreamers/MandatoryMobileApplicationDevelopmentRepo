package com.example.myapplication;

import static android.Manifest.permission.READ_MEDIA_IMAGES;

import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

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
        //local storage
        if (checkAndRequestPermission()) {
            readImages();
        }
        String fileContents = "Nội dung trong file thuộc thư mục của ứng dụng";
        try {
            FileOutputStream fos = openFileOutput("data.txt", MODE_PRIVATE); //remember to close the stream to avoid memory leaks
            fos.write(fileContents.getBytes());
            fos.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (FileInputStream fis = openFileInput("data.txt")) { //put file streams in the try statement to automatically close them
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader reader = new BufferedReader(isr);
            String data = reader.readLine();
            Toast.makeText(this,data,Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //shared prefs (should be used)
        SharedPreferences pref = getPreferences(MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.putString("dulieu", "Gia tri luu tru trong Pref").apply(); //need .apply() or it won't edit
        String s = pref.getString("dulieu","Default value (Not found)");
        //Log.d("SharedPref",s);
        Toast.makeText(this,s,Toast.LENGTH_LONG).show();

        //database (Room)
        AppDatabase db = AppDatabase.getInstance(this);

        // Ghi dữ liệu
        db.personDao().insert(new Person("John", 30));
        db.personDao().insert(new Person("Alice", 25));

        // Đọc dữ liệu
        List<Person> personList = db.personDao().getAll();
        for (Person p : personList) {
            Log.d("Person", "ID: " + p.id + ", Name: " + p.name + ", Age: " + p.age);
        }
    }
    private static final int REQUEST_CODE_READ_MEDIA_IMAGES = 101;
    private boolean checkAndRequestPermission() { //need permission (in Android Manifest)
        if (checkSelfPermission(READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{READ_MEDIA_IMAGES}, REQUEST_CODE_READ_MEDIA_IMAGES);
            return false;
        } else {
            return true;
        }
    }
    private void readImages() {
        List<String> images = new ArrayList<>();
        Uri uri = MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL);
        ContentResolver contentResolver = getContentResolver();
        Cursor cursor = contentResolver.query(uri, null, null, null, null);
        if (cursor != null) {
            try {
                while (cursor.moveToNext()) {
                    String imagePath = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA));
                    images.add(imagePath);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                cursor.close();
            }
        }
        Toast.makeText(this, "images: " + images.size(), Toast.LENGTH_LONG).show();
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE_READ_MEDIA_IMAGES) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                readImages();
            } else {
                Toast.makeText(this, "Permission denied. Cannot read images.", Toast.LENGTH_LONG).show();
            }
        }
    }
}