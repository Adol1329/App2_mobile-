package com.my.assignmentapp2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class UserDetailsActivity extends AppCompatActivity {

    private TextView textViewUserName;
    private TextView textViewUserEmail;
    private TextView textViewUserGender;
    private Button buttonLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_details);

        // Initialize views
        textViewUserName = findViewById(R.id.textViewUserName);
        textViewUserEmail = findViewById(R.id.textViewUserEmail);
        textViewUserGender = findViewById(R.id.textViewUserGender);
        buttonLogout = findViewById(R.id.buttonLogout);

        // Get data from Intent
        Intent intent = getIntent();
        String userName = intent.getStringExtra("user_name");
        String userEmail = intent.getStringExtra("user_email");
        String userGender = intent.getStringExtra("user_gender");

        // Set data to TextViews
        if (userName != null) {
            textViewUserName.setText(userName);
        }
        if (userEmail != null) {
            textViewUserEmail.setText(userEmail);
        }
        if (userGender != null) {
            textViewUserGender.setText(userGender);
        }

        // Set click listener for logout button
        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLogout();
            }
        });
    }

    private void performLogout() {
        // Navigate back to LoginActivity and clear task stack
        Intent intent = new Intent(UserDetailsActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish(); // Close UserDetailsActivity
    }
}
