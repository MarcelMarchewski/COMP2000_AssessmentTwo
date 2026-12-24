package com.example.comp2000_assessmenttwo;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.VolleyError;

public class ActivityManagerLogin extends AppCompatActivity {

    private boolean isPasswordVisible = false;

    private EditText usernameInput;
    private EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manager_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button backButton = (Button) findViewById(R.id.backButton);

        backButton.setOnClickListener(x -> OnBackButtonClick());

        Button submitButton = (Button) findViewById(R.id.submitButton);

        submitButton.setOnClickListener(x -> OnSubmitButtonClick());

        Button showPasswordButton = (Button) findViewById(R.id.showPasswordButton);

        usernameInput = (EditText) findViewById(R.id.usernameInput);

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

    private void OnSubmitButtonClick()
    {
        if (String.valueOf(usernameInput.getText()).isEmpty())
        {
            UsernameInvalidToast().show();

            return;
        }

        if (String.valueOf(passwordInput.getText()).isEmpty())
        {
            PasswordInvalidToast().show();

            return;
        }

        UserService.GetUserByUsername(this, String.valueOf(usernameInput.getText()), this::OnMatchingUserFound, this::OnMatchingUserNotFound);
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
            showPasswordButton.setBackground(AppCompatResources.getDrawable(this, R.drawable.hide_password_icon_img));

            passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
        }

        else
        {
            showPasswordButton.setBackground(AppCompatResources.getDrawable(this, R.drawable.show_password_icon_img));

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

    private void CreateUser()
    {
        if (String.valueOf(usernameInput.getText()).isEmpty())
        {
            return;
        }

        UserEntity user = new UserEntity(String.valueOf(usernameInput.getText()), AuthenticationService.GetHashedPassword(String.valueOf(passwordInput.getText())), "Test", "User", "test.user@gmail.com", "01189998819991197253", "manager");

        UserService.AddUser(this, user, null, null);
    }

    private void OnMatchingUserFound(UserEntity user)
    {
        if (user == null) { return; }

        if (AuthenticationService.GetHashedPassword(String.valueOf(passwordInput.getText())).equals(user.GetPassword()))
        {
            Intent intent = new Intent(this, EmployeeView.class);

            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
        }

        else
        {
            FailAuthToast().show();
        }
    }

    private void OnMatchingUserNotFound(VolleyError e)
    {
        if (e.networkResponse.statusCode == 422 || e.networkResponse.statusCode == 404)
        {
            UsernameNotExistToast().show();

            return;
        }

        else
        {
            FailAuthToast().show();
        }

        Log.e("UserServiceError", "Error while retrieving User by username: " + e.getMessage());
    }

    private Toast FailAuthToast()
    {
        return Toast.makeText(this, "Username or password was incorrect", Toast.LENGTH_SHORT);
    }

    private Toast PasswordInvalidToast()
    {
        return Toast.makeText(this, "Password cannot be empty", Toast.LENGTH_SHORT);
    }

    private Toast UsernameInvalidToast()
    {
        return Toast.makeText(this, "Username cannot be empty", Toast.LENGTH_SHORT);
    }

    private Toast UsernameNotExistToast()
    {
        return Toast.makeText(this, "User with the given username does not exist", Toast.LENGTH_SHORT);
    }
}