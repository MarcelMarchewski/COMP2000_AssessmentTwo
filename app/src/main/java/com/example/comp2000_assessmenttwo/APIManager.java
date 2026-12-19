package com.example.comp2000_assessmenttwo;

import android.content.Context;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

public class APIManager
{
    private static String URL = "http://10.240.72.28/comp2000/coursework/";
    public static RequestQueue RQueue;

    public static void InitialiseQueue(Context ctx)
    {
        if (RQueue == null)
        {
            RQueue = Volley.newRequestQueue(ctx.getApplicationContext());
        }
    }
}
