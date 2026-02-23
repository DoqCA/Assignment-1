package com.example.dequawn_emotilog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Date;


// DialogFragment for displaying a summary of EmotionLog entries within
// a specified time range.
public class SummaryFragment extends DialogFragment {

    private ArrayList<EmotionLog> logList;

    // Same as in ListyCity
    // Creates a new instance of SummaryFragment with the provided list of EmotionLog
    // objects passed as arguments.
    public static SummaryFragment newInstance(ArrayList<EmotionLog> logs) {
        Bundle args = new Bundle();
        args.putSerializable("logs", logs);
        SummaryFragment fragment = new SummaryFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        // Same as in ListyCity
        // Retrieve the passed log list from the fragment arguments
        if (getArguments() != null) {
            logList = (ArrayList<EmotionLog>) getArguments().getSerializable("logs");
        }

        // Inflate the summary dialog layout
        View view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_summary, null);

        EditText editStart = view.findViewById(R.id.edit_start_time);
        EditText editEnd = view.findViewById(R.id.edit_end_time);
        Button btnCalc = view.findViewById(R.id.btn_refresh_summary);
        TextView resultsText = view.findViewById(R.id.text_summary_results);

        // Recalculate the summary when the calc button is clicked
        btnCalc.setOnClickListener(v -> {
            String startStr = editStart.getText().toString();
            String endStr = editEnd.getText().toString();
            resultsText.setText(generateSummary(startStr, endStr));
        });

        // Auto calculate summary for the full day by default
        resultsText.setText(generateSummary("00:00", "23:59"));

        // Building and returning the AlertDialog with the custom view
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        return builder
                .setView(view)
                .setNegativeButton("Close", null)
                .create();
    }

    // Generates a summary of emotion logs within the specified time range by
    // counting occurrences of each emotion and returning a formatted result.
    private String generateSummary(String startStr, String endStr) {
        if (logList == null || logList.isEmpty()) return "No logs found.";

        // Converting HH:mm strings into integer values for comparisons
        int startVal = parseTime(startStr);
        int endVal = parseTime(endStr);

        Map<String, Integer> counts = new HashMap<>();
        int total = 0;

        String todayDate = new SimpleDateFormat("yyyy-MM-dd",
                Locale.getDefault()).format(new Date());
        // Iterate through every log and record the entries if they are within the time range
        for (EmotionLog log : logList) {

            // Excludes logs not within the day (to achieve a daily summary)
            if (!log.getDate().equals(todayDate)) {continue;}

            int logTimeVal = parseTime(log.getFormattedTime()); // Converting to int

            if (logTimeVal >= startVal && logTimeVal <= endVal) {
                String key = log.getEmoji() + " " + log.getName();
                counts.put(key, counts.getOrDefault(key, 0) + 1);
                total++;
            }
        }

        // Using StringBuilder to build result efficiently (since I am using a loop)
        StringBuilder sb = new StringBuilder();
        sb.append("Total Logs: ").append(total).append("\n\n");
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        if(total == 0) return "No logs in this time range.";

        return sb.toString();
    }

    // Converts a time string in HH:mm into an integer for comparison
    private int parseTime(String time) {
        // Removes : and converts to int. like 12:30 -> 1230. 09:05 -> 905
        try {
            return Integer.parseInt(time.replace(":", "").trim());
        } catch (Exception e) {
            return -1; // Return -1 if parsing fails (which should result in that log being excluded as well)
        }
    }
}