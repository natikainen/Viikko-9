package com.example.v9t1;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
public class NoteViewHolder extends RecyclerView.ViewHolder {
    TextView NoteIdText;
     TextView NoteTimeAndDateText;
     TextView NoteTitleText;
     TextView NoteContentText;

    public NoteViewHolder(@NonNull View itemView) {
        super(itemView);
        NoteIdText = itemView.findViewById(R.id.NoteIdText);
        NoteTimeAndDateText = itemView.findViewById(R.id.NoteTimeAndDateText);
        NoteTitleText = itemView.findViewById(R.id.NoteTitleText);
        NoteContentText = itemView.findViewById(R.id.NoteContentText);
    }
}