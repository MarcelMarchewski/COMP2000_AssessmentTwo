package com.example.comp2000_assessmenttwo;

import android.security.keystore.KeyProperties;
import android.util.Log;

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
}
