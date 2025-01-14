package com.dailylife.codedroidadmin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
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

public class allusers extends Fragment {

    private DatabaseReference usersRef;
    private LinearLayout linearLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_allusers, container, false);

        // Initialize Firebase database reference
        usersRef = FirebaseDatabase.getInstance().getReference().child("users");

        // Initialize LinearLayout
        linearLayout = rootView.findViewById(R.id.linear_layout);

        // Load users from Firebase
        loadUsers();

        return rootView;
    }

    private void loadUsers() {
        // Query to retrieve all users
        Query query = usersRef.orderByKey();

        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                // Clear the linear layout before populating it with new data
                linearLayout.removeAllViews();

                // Inflate the item layout for each user and add to the linear layout
                for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                    String userId = userSnapshot.getKey();
                    String username = userSnapshot.child("username").getValue(String.class);

                    // Inflate the item layout
                    View itemView = LayoutInflater.from(getContext()).inflate(R.layout.item_login, null);

                    // Set username
                    TextView usernameTextView = itemView.findViewById(R.id.username_text_view);
                    usernameTextView.setText(username);

                    // Set delete action
                    Button deleteButton = itemView.findViewById(R.id.delete_button);
                    deleteButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            deleteUser(userId);
                        }
                    });

                    // Add the item view to the linear layout
                    linearLayout.addView(itemView);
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
