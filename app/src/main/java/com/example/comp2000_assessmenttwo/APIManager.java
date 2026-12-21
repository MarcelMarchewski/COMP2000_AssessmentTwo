package com.example.comp2000_assessmenttwo;

import android.content.Context;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;

// Container for the RequestQueue, shared by multiple services
public class APIManager
{
    public static final String URL = "https://6b28b7744c7d6cb62fd29cf7.mockapi.io/";
    public static RequestQueue RQueue;
    public static final Gson GSON = new Gson();

    public static void InitialiseRequestQueue(Context ctx)
    {
        if (RQueue == null)
        {
            RQueue = Volley.newRequestQueue(ctx.getApplicationContext());
        }
    }
}
