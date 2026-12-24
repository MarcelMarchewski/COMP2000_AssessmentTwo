package com.example.comp2000_assessmenttwo;

import android.content.Context;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;

// Container for the RequestQueue, shared by multiple services
public class APIManager
{
    public static final String URL = "http://10.240.72.28/comp2000/coursework/";
    public static final String StudentID = "25119088";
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
