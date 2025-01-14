package com.dailylife.codedroidadmin;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class message extends Fragment {

    private DatabaseReference feedbackRef;
    private TableLayout tableLayout;
    private TableRow headerRow;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_message, container, false);

        // Initialize Firebase database reference
        feedbackRef = FirebaseDatabase.getInstance().getReference().child("feedback");

        // Initialize TableLayout
        tableLayout = rootView.findViewById(R.id.tableLayout);

        // Create and add header row
        createHeaderRow();

        // Load feedback from Firebase
        loadFeedback();

        return rootView;
    }

    private void createHeaderRow() {
        headerRow = new TableRow(getContext());

        TableRow.LayoutParams params = new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT);

        // Add header labels
        addHeaderTextView("Name", params);
        addHeaderTextView("Mobile Number", params);
        addHeaderTextView("Message", params);
        addHeaderTextView("Action", params);

        // Add the header row to the table layout
        tableLayout.addView(headerRow);
    }

    private void addHeaderTextView(String text, TableRow.LayoutParams params) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setLayoutParams(params);
        textView.setTypeface(null, Typeface.BOLD);
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(10, 10, 10, 10);
        headerRow.addView(textView);
    }

    private void loadFeedback() {
        // Query to retrieve all feedback
        Query query = feedbackRef.orderByKey();

        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                // Clear the table layout before populating it with new data
                tableLayout.removeViews(1, tableLayout.getChildCount() - 1);

                // Iterate through each feedback entry
                for (DataSnapshot feedbackSnapshot : dataSnapshot.getChildren()) {
                    String feedbackId = feedbackSnapshot.getKey();
                    String name = feedbackSnapshot.child("name").getValue(String.class);
                    String mobile = feedbackSnapshot.child("mobileNumber").getValue(String.class);
                    String message = feedbackSnapshot.child("message").getValue(String.class);

                    // Create a new row for each feedback entry
                    TableRow row = new TableRow(getContext());
                    TableRow.LayoutParams lp = new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT);
                    row.setLayoutParams(lp);

                    // Add feedback details to the row
                    addRowTextView(name, row);
                    addRowTextView(mobile, row);
                    addRowTextView(message, row);

                    // Add delete button to delete the feedback entry
                    Button deleteButton = new Button(getContext());
                    deleteButton.setText("Delete");
                    deleteButton.setBackgroundResource(R.drawable.rounded_button);
                    deleteButton.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT));

                    deleteButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            deleteFeedback(feedbackId);
                        }
                    });
                    row.addView(deleteButton);

                    // Add reply button to open intent and put data
                    Button replyButton = new Button(getContext());
                    replyButton.setText("Reply");
                    replyButton.setBackgroundResource(R.drawable.rounded_button);
                    replyButton.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT));

                    replyButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            // Open intent and put data
                            Intent intent = new Intent(getContext(), SendMessage.class);
                            intent.putExtra("name", name);
                            intent.putExtra("mobile", mobile);
                            intent.putExtra("message", message);
                            startActivity(intent);
                        }
                    });
                    row.addView(replyButton);

                    // Add the row to the table layout
                    tableLayout.addView(row);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // Handle errors
                Toast.makeText(getContext(), "Error: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void addRowTextView(String text, TableRow row) {
        TextView textView = new TextView(getContext());
        textView.setText(text);
        textView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1));
        textView.setGravity(Gravity.CENTER);
        row.addView(textView);
    }

    private void deleteFeedback(String feedbackId) {
        // Delete the feedback entry from Firebase
        feedbackRef.child(feedbackId).removeValue();
    }
}
