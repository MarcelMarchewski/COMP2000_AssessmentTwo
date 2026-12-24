package com.example.comp2000_assessmenttwo;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.function.Consumer;

public class APIDBCreator
{
    public static void CreateDatabase(Context ctx, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("UserServiceInfo", "Successfully created DB");
                }

                else
                {
                    Log.d("UserServiceInfo", message);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("UserServiceError", "Error while attempting create DB: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(CreateDatabaseRequest(successCallback, errorCallback));
    }

    private static StringRequest CreateDatabaseRequest(Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + "create_student/" + APIManager.StudentID;

        Response.Listener<String> successResponse = new Response.Listener<String>()
        {
            @Override
            public void onResponse(String response)
            {
                successCallback.accept(response);
            }
        };

        Response.ErrorListener errorResponse = new Response.ErrorListener()
        {
            @Override
            public void onErrorResponse(VolleyError error)
            {
                errorCallback.accept(error);
            }
        };

        return new StringRequest(Request.Method.POST, url, successResponse, errorResponse);
    }
}
