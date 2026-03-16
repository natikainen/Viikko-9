package com.example.v9t1;

import java.util.Calendar;
public class Note {
    public int Id;
    public String title;
    public String content;
    public String timeAndDate;
    private static int noteCount = 0;
    public Note(String title, String content) {
        noteCount++;
        this.Id = noteCount;
        this.title = title;
        this.content = content;
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int minute = cal.get(Calendar.MINUTE);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int month = cal.get(Calendar.MONTH) + 1;
        int year = cal.get(Calendar.YEAR);
        this.timeAndDate = hour + ":" + String.format("%02d", minute) + " " + day + "." + month + "." + year;
    }
}
