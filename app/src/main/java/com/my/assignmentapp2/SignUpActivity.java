package com.my.assignmentapp2;

import static com.my.assignmentapp2.R.id.*;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    private EditText editTextFullName;
    private EditText editTextSignUpEmail;
    private EditText editTextSignUpPassword;
    private RadioGroup radioGroupGender;
    private RadioButton radioButtonMale;
    private RadioButton radioButtonFemale;
    private CheckBox checkBoxTerms;
    private Button buttonSignUp;
    private TextView textViewBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize views
        initializeViews();

        // Set click listeners
        setClickListeners();
    }

    private void initializeViews() {
       
        editTextFullName = findViewById(R.id.editTextFullName);
        editTextSignUpEmail = findViewById(R.id.editTextSignUpEmail);
        editTextSignUpPassword = findViewById(R.id.editTextSignUpPassword);
        radioGroupGender = findViewById(R.id.radioGroupGender);
        radioButtonMale = findViewById(R.id.radioButtonMale);
        radioButtonFemale = findViewById(R.id.radioButtonFemale);
        checkBoxTerms = findViewById(R.id.checkBoxTerms);
        buttonSignUp = findViewById(R.id.buttonSignUp);
        textViewBackToLogin = findViewById(R.id.textViewBackToLogin);
    }

    private void setClickListeners() {
        buttonSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performSignUp();
            }
        });

        textViewBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateBackToLogin();
            }
        });
    }

    private void performSignUp() {
        String fullName = editTextFullName.getText().toString().trim();
        String email = editTextSignUpEmail.getText().toString().trim();
        String password = editTextSignUpPassword.getText().toString().trim();

        // Validation
        if (fullName.isEmpty()) {
            editTextFullName.setError("Full name is required");
            editTextFullName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            editTextSignUpEmail.setError("Email is required");
            editTextSignUpEmail.requestFocus();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextSignUpEmail.setError("Please enter a valid email");
            editTextSignUpEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            editTextSignUpPassword.setError("Password is required");
            editTextSignUpPassword.requestFocus();
            return;
        }

        if (password.length() < 4) {
            editTextSignUpPassword.setError("Password must be at least 4 characters");
            editTextSignUpPassword.requestFocus();
            return;
        }

        // Check if gender is selected
        int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
        if (selectedGenderId == -1) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if terms are accepted
        if (!checkBoxTerms.isChecked()) {
            Toast.makeText(this, "Please accept the Terms and Conditions", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get selected gender
        String selectedGender = "";
        if (selectedGenderId == R.id.radioButtonMale) {
            selectedGender = "Male";
        } else if (selectedGenderId == R.id.radioButtonFemale) {
            selectedGender = "Female";
        }

        // Show success toast
        Toast.makeText(this, "Sign up successful!", Toast.LENGTH_SHORT).show();

        // Navigate to User Details screen
        Intent intent = new Intent(SignUpActivity.this, UserDetailsActivity.class);
        intent.putExtra("user_name", fullName);
        intent.putExtra("user_email", email);
        intent.putExtra("user_gender", selectedGender);
        startActivity(intent);
    }

    private void navigateBackToLogin() {
        Toast.makeText(this, "Navigating back to Login", Toast.LENGTH_SHORT).show();
        finish(); // Close this activity and return to previous one
    }
}
