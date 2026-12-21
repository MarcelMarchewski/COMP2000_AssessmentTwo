package com.example.comp2000_assessmenttwo;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Consumer;

public class ManagerService
{
    // GET methods
    public static void GetAllManagers(Context ctx, Consumer<List<ManagerEntity>> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = Managers ->
            {
                for (ManagerEntity Manager : Managers)
                {
                    OutputManagerInfo(Manager);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("ManagerServiceError", "Error while retrieving all Managers: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(GetAllManagersRequest(successCallback, errorCallback));
    }

    public static void GetManagerByID(Context ctx, int id, Consumer<ManagerEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = ManagerService::OutputManagerInfo;
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("ManagerServiceError", "Error while retrieving Manager by ID: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(GetManagerByIDRequest(id, successCallback, errorCallback));
    }

    // POST methods
    public static void AddManager(Context ctx, ManagerEntity Manager, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("ManagerServiceInfo", "Successfully added new Manager with ID " + Manager.GetID());
                }

                else
                {
                    Log.d("ManagerServiceInfo", message);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("ManagerServiceError", "Error while attempting to add new Manager: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(AddManagerRequest(Manager, successCallback, errorCallback));
    }

    // PUT methods
    public static void UpdateManager(Context ctx, int id, ManagerEntity Manager, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("ManagerServiceInfo", "Successfully updated Manager with ID " + id);
                }

                else
                {
                    Log.d("ManagerServiceInfo", message);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("ManagerServiceError", "Error while attempting to update Manager with id " + id + ": " + error.getMessage());
            };
        }

        APIManager.RQueue.add(UpdateManagerRequest(id, Manager, successCallback, errorCallback));
    }

    // DELETE methods
    public static void DeleteManager(Context ctx, int id, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("ManagerServiceInfo", "Successfully deleted Manager with ID " + id);
                }

                else
                {
                    Log.d("ManagerServiceInfo", message);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("ManagerServiceError", "Error while attempting to delete Manager with id " + id + ": " + error.getMessage());
            };
        }

        APIManager.RQueue.add(DeleteManagerRequest(id, successCallback, errorCallback));
    }

    // GET requests
    private static JsonArrayRequest GetAllManagersRequest(Consumer<List<ManagerEntity>> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + ManagerEntity.Endpoint;

        Response.Listener<JSONArray> successResponse = new Response.Listener<JSONArray>()
        {
            @Override
            public void onResponse(JSONArray response)
            {
                Type responseType = new TypeToken<List<ManagerEntity>>() {}.getType();

                List<ManagerEntity> Managers = APIManager.GSON.fromJson(response.toString(), responseType);

                successCallback.accept(Managers);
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

        return new JsonArrayRequest(Request.Method.GET, url, null, successResponse, errorResponse);
    }

    private static JsonObjectRequest GetManagerByIDRequest(int id, Consumer<ManagerEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + ManagerEntity.Endpoint + "/" + id;

        Response.Listener<JSONObject> successResponse = new Response.Listener<JSONObject>()
        {
            @Override
            public void onResponse(JSONObject response)
            {
                ManagerEntity Manager = APIManager.GSON.fromJson(response.toString(), ManagerEntity.class);

                successCallback.accept(Manager);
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

        return new JsonObjectRequest(Request.Method.GET, url, null, successResponse, errorResponse);
    }

    // POST Requests
    private static JsonObjectRequest AddManagerRequest(ManagerEntity Manager, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + ManagerEntity.Endpoint;

        try
        {
            JSONObject jsonRequest = new JSONObject(APIManager.GSON.toJson(Manager));

            Response.Listener<JSONObject> successResponse = new Response.Listener<JSONObject>()
            {
                @Override
                public void onResponse(JSONObject response)
                {
                    successCallback.accept(response.optString("message"));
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

            return new JsonObjectRequest(Request.Method.POST, url, jsonRequest, successResponse, errorResponse);
        }

        catch (JSONException e)
        {
            Log.e("ManagerServiceError", "Invalid JSON format: " + e.getMessage());

            return null;
        }
    }

    // PUT requests
    private static JsonObjectRequest UpdateManagerRequest(int id, ManagerEntity Manager, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + ManagerEntity.Endpoint + "/" + id;

        try
        {
            JSONObject jsonRequest = new JSONObject(APIManager.GSON.toJson(Manager));

            Response.Listener<JSONObject> successResponse = new Response.Listener<JSONObject>()
            {
                @Override
                public void onResponse(JSONObject response)
                {
                    successCallback.accept(response.optString("message"));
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

            return new JsonObjectRequest(Request.Method.PUT, url, jsonRequest, successResponse, errorResponse);
        }

        catch (JSONException e)
        {
            Log.e("ManagerServiceError", "Invalid JSON format: " + e.getMessage());

            return null;
        }
    }

    // DELETE requests
    private static StringRequest DeleteManagerRequest(int id, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + ManagerEntity.Endpoint + "/" + id;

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

        return new StringRequest(Request.Method.DELETE, url, successResponse, errorResponse);
    }

    // Helper methods
    private static void OutputManagerInfo(ManagerEntity Manager)
    {
        String output =
                "Manager ID: "
                        + Manager.GetID()
                        + ", Manager Name: "
                        + Manager.GetFirstName()
                        + " "
                        + Manager.GetLastName()
                        + ", Manager Email: "
                        + Manager.GetEmail();

        Log.d("ManagerServiceInfo", output);
    }
}
