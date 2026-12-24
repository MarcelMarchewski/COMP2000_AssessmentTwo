package com.example.comp2000_assessmenttwo;

import android.content.Context;
import android.security.keystore.KeyProperties;
import android.util.Log;
import android.widget.Toast;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class AuthenticationService
{
    // Source - https://stackoverflow.com/a/7166240
    // Posted by erickson, modified by community. See post 'Timeline' for change history
    // Retrieved 2026-12-24, License - CC BY-SA 4.0
    private static String BinaryToHex(byte[] data)
    {
        StringBuilder hex = new StringBuilder(data.length * 2);

        for (byte b : data)
        {
            hex.append(String.format("%02x", b & 0xFF));
        }

        return hex.toString();
    }

    // Converts given password to its hash equivalent
    public static String GetHashedPassword(String password)
    {
        if (password == null) { return null; }

        try
        {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));

            return BinaryToHex(hashBytes);
        }

        catch (Exception e)
        {
            Log.e("AuthenticationServiceError", "SHA-256 hashing process failed: " + e.getMessage());

            return null;
        }
    }

    public static Toast FailAuthToast(Context ctx)
    {
        return Toast.makeText(ctx, "Username or password was incorrect", Toast.LENGTH_SHORT);
    }

    public static Toast PasswordInvalidToast(Context ctx)
    {
        return Toast.makeText(ctx, "Password cannot be empty", Toast.LENGTH_SHORT);
    }

    public static Toast UsernameInvalidToast(Context ctx)
    {
        return Toast.makeText(ctx, "Username cannot be empty", Toast.LENGTH_SHORT);
    }

    public static Toast UsernameNotExistToast(Context ctx)
    {
        return Toast.makeText(ctx, "User with the given username does not exist", Toast.LENGTH_SHORT);
    }

    public static Toast UseEmployeeLoginToast(Context ctx)
    {
        return Toast.makeText(ctx, "Please use the employee login page instead", Toast.LENGTH_SHORT);
    }

    public static Toast UseManagerLoginToast(Context ctx)
    {
        return Toast.makeText(ctx, "Please use the manager login page instead", Toast.LENGTH_SHORT);
    }
}
