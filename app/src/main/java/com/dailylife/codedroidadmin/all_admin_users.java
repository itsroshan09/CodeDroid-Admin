package com.dailylife.codedroidadmin;

import android.graphics.Color;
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

public class all_admin_users extends Fragment {

    private DatabaseReference usersRef;
    private TableLayout tableLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_all_admin_users, container, false);

        // Initialize Firebase database reference
        usersRef = FirebaseDatabase.getInstance().getReference().child("admin");

        // Initialize TableLayout
        tableLayout = rootView.findViewById(R.id.tableLayout);


        // Load users from Firebase
        loadUsers();

        return rootView;
    }

    private void loadUsers() {
        // Query to retrieve all users
        Query query = usersRef.orderByKey();

        // Create a header row
        TableRow headerRow = new TableRow(getContext());

        // Add header labels
        TextView usernameHeader = new TextView(getContext());
        usernameHeader.setText("Username");
        usernameHeader.setGravity(Gravity.CENTER);
        usernameHeader.setTypeface(null, Typeface.BOLD);
        TableRow.LayoutParams usernameParams = new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT);
        usernameParams.setMargins(10, 10, 10, 10);
        usernameHeader.setLayoutParams(usernameParams);
        headerRow.addView(usernameHeader);

        TextView actionHeader = new TextView(getContext());
        actionHeader.setText("Action");
        actionHeader.setTypeface(null, Typeface.BOLD);
        actionHeader.setGravity(Gravity.CENTER);

        TableRow.LayoutParams actionParams = new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT);
        actionParams.setMargins(10, 10, 10, 10);
        actionHeader.setLayoutParams(actionParams);
        headerRow.addView(actionHeader);

        // Add the header row to the table layout
        tableLayout.addView(headerRow);

        // Add a separator line between header and data rows
        View separator = new View(getContext());
        separator.setBackgroundColor(Color.BLACK);
        TableRow.LayoutParams separatorParams = new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, 2);
        separator.setLayoutParams(separatorParams);
        tableLayout.addView(separator);

        // Fetch user data
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                // Iterate through each user
                for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                    String userId = userSnapshot.getKey();
                    String username = userSnapshot.child("username").getValue(String.class);

                    // Create a new row for each user
                    TableRow row = new TableRow(getContext());

                    // Add user's username to the row
                    TextView textView = new TextView(getContext());
                    textView.setText(username);
                    textView.setGravity(Gravity.CENTER);
                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT);
                    layoutParams.setMargins(10, 10, 10, 10);
                    textView.setLayoutParams(layoutParams);
                    row.addView(textView);

                    // Add delete button to delete the user
                    Button deleteButton = new Button(getContext());
                    deleteButton.setText("Delete");
                    deleteButton.setBackgroundResource(R.drawable.rounded_button);
                    deleteButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            deleteUser(userId);
                        }
                    });
                    row.addView(deleteButton);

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

    private void deleteUser(String userId) {
        // Delete the user from Firebase
        usersRef.child(userId).removeValue();
    }
}
