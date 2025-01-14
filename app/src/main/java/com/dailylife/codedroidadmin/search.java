package com.dailylife.codedroidadmin;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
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

public class search extends Fragment {

    private DatabaseReference usersRef;
    private LinearLayout linearLayout;
    private EditText searchEditText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_search, container, false);

        // Initialize Firebase database reference
        usersRef = FirebaseDatabase.getInstance().getReference().child("users");

        // Initialize views
        linearLayout = rootView.findViewById(R.id.linear_layout);
        searchEditText = rootView.findViewById(R.id.search_edit_text);

        // Add text change listener to search EditText
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                searchUsers(charSequence.toString().toLowerCase());
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });

        return rootView;
    }

    private void searchUsers(String searchText) {
        Query query = usersRef.orderByChild("username")
                .startAt(searchText.toLowerCase())
                .endAt(searchText.toLowerCase() + "\uf8ff");

        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                // Clear the linear layout before populating it with new data
                linearLayout.removeAllViews();

                // Iterate through each user
                for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                    String userId = userSnapshot.getKey();
                    String username = userSnapshot.child("username").getValue(String.class);

                    // Convert both search text and username to lowercase for case-insensitive comparison
                    String searchTextLower = searchText.toLowerCase();
                    String usernameLower = username.toLowerCase();

                    // Check if the username contains the search text
                    if (usernameLower.contains(searchTextLower)) {
                        // Create a new row for each user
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
