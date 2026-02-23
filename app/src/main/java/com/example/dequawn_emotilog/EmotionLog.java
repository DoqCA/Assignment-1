package com.example.dequawn_emotilog;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


// This class defines the Emotion Log objec
// Implements serializable in order to allow EmotionLog to be passed between activities
public class EmotionLog implements Serializable {
    private String name;
    private String emoji;
    private Date timestamp;

    public EmotionLog(String name, String emoji, Date timestamp) {
        this.name = name;
        this.emoji = emoji;
        this.timestamp = timestamp;
    }

    public String getName() {
        return name;
    }

    public String getEmoji() {
        return emoji;
    }

    // Returns the time in a yyyy-MM:dd format for day comparison
    public String getDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
    }

    // Returns the time in a HH:mm 24-hour format
    public String getFormattedTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm", Locale.getDefault());
        return sdf.format(timestamp);
    }
}