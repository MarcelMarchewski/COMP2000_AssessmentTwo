package com.example.comp2000_assessmenttwo;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityEmployeeLogin extends AppCompatActivity {

    private boolean isPasswordVisible = false;

    private EditText emailInput;
    private EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button backButton = (Button) findViewById(R.id.backButton);

        backButton.setOnClickListener(x -> OnBackButtonClick());

        Button submitButton = (Button) findViewById(R.id.submitButton);

        submitButton.setOnClickListener(x -> OnSubmitButtonClick(emailInput));

        Button showPasswordButton = (Button) findViewById(R.id.showPasswordButton);

        passwordInput = (EditText) findViewById(R.id.passwordInput);

        showPasswordButton.setOnClickListener(x -> OnShowPasswordClick(showPasswordButton));

        Button forgotPasswordButton = (Button) findViewById(R.id.forgotPasswordButton);

        forgotPasswordButton.setOnClickListener(x -> OnForgotPasswordClick());

        if (savedInstanceState != null)
        {
            isPasswordVisible = savedInstanceState.getBoolean("passwordVisible", false);

            if (isPasswordVisible) { SetPasswordVisibility(showPasswordButton, true); }
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState)
    {
        super.onSaveInstanceState(outState);

        outState.putBoolean("passwordVisible", isPasswordVisible);
    }

    private void OnBackButtonClick()
    {
        finish();
    }

    private void OnSubmitButtonClick(EditText emailInput)
    {
        // todo - check with employee service if this input is valid

        EmployeeService.GetEmployeeByEmail(this, "Annie41@yahoo.com", null, null);

        /*
        Intent intent = new Intent(this, EmployeeView.class);

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);
         */
    }

    private void OnShowPasswordClick(Button showPasswordButton)
    {
        isPasswordVisible = !isPasswordVisible;

        SetPasswordVisibility(showPasswordButton, isPasswordVisible);
    }

    private void SetPasswordVisibility(Button showPasswordButton, boolean state)
    {
        Typeface original = passwordInput.getTypeface();
        int cursorPos = passwordInput.getSelectionStart();

        if (state)
        {
            showPasswordButton.setBackground(getDrawable(R.drawable.hide_password_icon_img));

            passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        }

        else
        {
            showPasswordButton.setBackground(getDrawable(R.drawable.show_password_icon_img));

            passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        }

        passwordInput.setTypeface(original);
        passwordInput.setSelection(cursorPos);
    }

    private void OnForgotPasswordClick()
    {
        Intent intent = new Intent(this, ForgotPassword.class);

        startActivity(intent);
    }
}