package com.example.dequawn_emotilog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class LogAdapter extends ArrayAdapter<EmotionLog> {

    // Initializing the adapter with a context and list of EmotionLog objects
    public LogAdapter(Context context, ArrayList<EmotionLog> logs) {
        super(context, 0, logs);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view;
        // Inflating item log xml into a view object if no reusable view object is available
        if (convertView == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_log, parent, false);
        } else {
            view = convertView;
        }

        // Getting emotion log for current position
        EmotionLog log = getItem(position);

        TextView emotionText = view.findViewById(R.id.row_emotion_text);
        TextView timestampText = view.findViewById(R.id.row_timestamp);

        emotionText.setText(log.getEmoji() + " " + log.getName());
        timestampText.setText(log.getFormattedTime());

        return view;
    }
}