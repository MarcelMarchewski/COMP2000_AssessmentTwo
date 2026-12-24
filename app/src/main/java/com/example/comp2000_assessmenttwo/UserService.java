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
import java.util.Objects;
import java.util.function.Consumer;

public class UserService
{
    // GET methods
    public static void GetAllUsers(Context ctx, Consumer<List<UserEntity>> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = Users ->
            {
                for (UserEntity User : Users)
                {
                    OutputUserInfo(User);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("UserServiceError", "Error while retrieving all Users: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(GetAllUsersRequest(successCallback, errorCallback));
    }

    public static void GetUserByUsername(Context ctx, String username, Consumer<UserEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = UserService::OutputUserInfo;
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("UserServiceError", "Error while retrieving User by username: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(GetUserByUsernameRequest(username, successCallback, errorCallback));
    }

    public static void GetUserByEmail(Context ctx, String email, Consumer<UserEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        if (successCallback == null)
        {
            successCallback = UserService::OutputUserInfo;
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("UserServiceError", "Error while retrieving User by email: " + error.getMessage());
            };
        }

        final Consumer<UserEntity> finalSuccessCallback = successCallback;

        Consumer<List<UserEntity>> getAllSuccess = Users ->
        {
            for (UserEntity User : Users)
            {
                if (Objects.equals(User.GetEmail(), email))
                {
                    finalSuccessCallback.accept(User);

                    return;
                }
            }

            finalSuccessCallback.accept(null);
        };

        GetAllUsers(ctx, getAllSuccess, errorCallback);
    }

    // POST methods
    public static void AddUser(Context ctx, UserEntity User, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("UserServiceInfo", "Successfully added new User with username: " + User.GetUsername());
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
                Log.e("UserServiceError", "Error while attempting to add new User: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(AddUserRequest(User, successCallback, errorCallback));
    }

    // PUT methods
    public static void UpdateUser(Context ctx, String username, UserEntity User, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("UserServiceInfo", "Successfully updated User with username " + username);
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
                Log.e("UserServiceError", "Error while attempting to update User with username " + username + ": " + error.getMessage());
            };
        }

        APIManager.RQueue.add(UpdateUserRequest(username, User, successCallback, errorCallback));
    }

    // DELETE methods
    public static void DeleteUser(Context ctx, String username, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("UserServiceInfo", "Successfully deleted User with username " + username);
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
                Log.e("UserServiceError", "Error while attempting to delete User with username " + username + ": " + error.getMessage());
            };
        }

        APIManager.RQueue.add(DeleteUserRequest(username, successCallback, errorCallback));
    }

    // GET requests
    private static JsonObjectRequest GetAllUsersRequest(Consumer<List<UserEntity>> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + "read_all_users/" + APIManager.StudentID;

        Response.Listener<JSONObject> successResponse = new Response.Listener<JSONObject>()
        {
            @Override
            public void onResponse(JSONObject response)
            {
                try
                {
                    JSONArray usersArray = response.getJSONArray("users");

                    Type responseType = new TypeToken<List<UserEntity>>(){}.getType();

                    List<UserEntity> users = APIManager.GSON.fromJson(usersArray.toString(), responseType);

                    successCallback.accept(users);
                }

                catch (JSONException e)
                {
                    Log.e("UserServiceError", "Failed to parse users array: " + e.getMessage());
                }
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

    private static JsonObjectRequest GetUserByUsernameRequest(String username, Consumer<UserEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + "read_user/" + APIManager.StudentID + "/" + username;

        Response.Listener<JSONObject> successResponse = new Response.Listener<JSONObject>()
        {
            @Override
            public void onResponse(JSONObject response)
            {
                JSONObject UserObject = response.optJSONObject("user");

                if (UserObject == null)
                {
                    Log.e("UserServiceError", "Response from API for GetUserByUsername was invalid.");

                    return;
                }

                UserEntity User = APIManager.GSON.fromJson(UserObject.toString(), UserEntity.class);

                successCallback.accept(User);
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
    private static JsonObjectRequest AddUserRequest(UserEntity User, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + "create_user/" + APIManager.StudentID;

        try
        {
            JSONObject jsonRequest = new JSONObject(APIManager.GSON.toJson(User));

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
            Log.e("UserServiceError", "Invalid JSON format: " + e.getMessage());

            return null;
        }
    }

    // PUT requests
    private static JsonObjectRequest UpdateUserRequest(String username, UserEntity User, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + "update_user/" + APIManager.StudentID + "/" + username;

        try
        {
            JSONObject jsonRequest = new JSONObject(APIManager.GSON.toJson(User));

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
            Log.e("UserServiceError", "Invalid JSON format: " + e.getMessage());

            return null;
        }
    }

    // DELETE requests
    private static StringRequest DeleteUserRequest(String username, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + "delete_user/" + APIManager.StudentID + "/" + username;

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
    private static void OutputUserInfo(UserEntity User)
    {
        String output =
                        "User Name: "
                        + User.GetFirstName()
                        + " "
                        + User.GetLastName()
                        + ", User Email: "
                        + User.GetEmail();

        Log.d("UserServiceInfo", output);
    }
}
