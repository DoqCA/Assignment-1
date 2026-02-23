package com.example.dequawn_emotilog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Date;

// Main activity class. Handles interaction, logging and launching summary dialog
public class MainActivity extends AppCompatActivity {

    // Stores all logged emotions
    private ArrayList<EmotionLog> emotionDataList;

    // Custom Adapter used to display EmotionLog objects in the ListView
    private LogAdapter logAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize data and connect to adapter
        emotionDataList = new ArrayList<>();
        logAdapter = new LogAdapter(this, emotionDataList);

        // Attach adapter to ListView
        ListView listView = findViewById(R.id.log_list);
        listView.setAdapter(logAdapter);

        // Set up Grid Buttons
        setUpButton(R.id.btn_happy, "Happy", "🙂");
        setUpButton(R.id.btn_sad, "Sad", "😞");
        setUpButton(R.id.btn_grateful, "Grateful", "😌");
        setUpButton(R.id.btn_angry, "Angry", "😡");
        setUpButton(R.id.btn_excited, "Excited", "🤩");
        setUpButton(R.id.btn_anxious, "Anxious", "😰");

        // Set up summary button to launch SummaryFragment dialog
        Button summaryBtn = findViewById(R.id.button_summary);
        summaryBtn.setOnClickListener(v -> {
            SummaryFragment fragment = SummaryFragment.newInstance(emotionDataList);
            fragment.show(getSupportFragmentManager(), "Summary");
        });
    }

    // Sets up an emotion button to create and log a new EmotionLog entry when clicked
    private void setUpButton(int id, String name, String emoji) {
        Button btn = findViewById(id);
        btn.setOnClickListener(v -> {
            EmotionLog newLog = new EmotionLog(name, emoji, new Date());
            // Add to top of list
            emotionDataList.add(0, newLog);

            // Notify adapter that data changed so ListView refreshes
            logAdapter.notifyDataSetChanged();

            // Confirmation message
            Toast.makeText(this, "Logged: " + name, Toast.LENGTH_SHORT).show();
        });
    }
}