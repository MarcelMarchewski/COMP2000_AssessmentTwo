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

public class EmployeeService
{
    // GET methods
    public static void GetAllEmployees(Context ctx, Consumer<List<EmployeeEntity>> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = employees ->
            {
                for (EmployeeEntity employee : employees)
                {
                    OutputEmployeeInfo(employee);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("EmployeeServiceError", "Error while retrieving all employees: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(GetAllEmployeesRequest(successCallback, errorCallback));
    }

    public static void GetEmployeeByID(Context ctx, int id, Consumer<EmployeeEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = EmployeeService::OutputEmployeeInfo;
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("EmployeeServiceError", "Error while retrieving employee by ID: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(GetEmployeeByIDRequest(id, successCallback, errorCallback));
    }

    public static void GetEmployeeByEmail(Context ctx, String email, Consumer<EmployeeEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        if (successCallback == null)
        {
            successCallback = EmployeeService::OutputEmployeeInfo;
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("EmployeeServiceError", "Error while retrieving employee by email: " + error.getMessage());
            };
        }

        final Consumer<EmployeeEntity> finalSuccessCallback = successCallback;

        Consumer<List<EmployeeEntity>> getAllSuccess = employees ->
        {
            for (EmployeeEntity employee : employees)
            {
                if (Objects.equals(employee.GetEmail(), email))
                {
                    finalSuccessCallback.accept(employee);

                    return;
                }
            }

            finalSuccessCallback.accept(null);
        };

        GetAllEmployees(ctx, getAllSuccess, errorCallback);
    }

    // POST methods
    public static void AddEmployee(Context ctx, EmployeeEntity employee, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("EmployeeServiceInfo", "Successfully added new employee with ID " + employee.GetID());
                }

                else
                {
                    Log.d("EmployeeServiceInfo", message);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("EmployeeServiceError", "Error while attempting to add new employee: " + error.getMessage());
            };
        }

        APIManager.RQueue.add(AddEmployeeRequest(employee, successCallback, errorCallback));
    }

    // PUT methods
    public static void UpdateEmployee(Context ctx, int id, EmployeeEntity employee, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("EmployeeServiceInfo", "Successfully updated employee with ID " + id);
                }

                else
                {
                    Log.d("EmployeeServiceInfo", message);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("EmployeeServiceError", "Error while attempting to update employee with id " + id + ": " + error.getMessage());
            };
        }

        APIManager.RQueue.add(UpdateEmployeeRequest(id, employee, successCallback, errorCallback));
    }

    // DELETE methods
    public static void DeleteEmployee(Context ctx, int id, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        APIManager.InitialiseRequestQueue(ctx);

        // Make default callback cases in scenarios where they are null

        if (successCallback == null)
        {
            successCallback = message ->
            {
                if (message == null || message.isEmpty())
                {
                    Log.d("EmployeeServiceInfo", "Successfully deleted employee with ID " + id);
                }

                else
                {
                    Log.d("EmployeeServiceInfo", message);
                }
            };
        }

        if (errorCallback == null)
        {
            errorCallback = error ->
            {
                Log.e("EmployeeServiceError", "Error while attempting to delete employee with id " + id + ": " + error.getMessage());
            };
        }

        APIManager.RQueue.add(DeleteEmployeeRequest(id, successCallback, errorCallback));
    }

    // GET requests
    private static JsonArrayRequest GetAllEmployeesRequest(Consumer<List<EmployeeEntity>> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + EmployeeEntity.Endpoint;

        Response.Listener<JSONArray> successResponse = new Response.Listener<JSONArray>()
        {
            @Override
            public void onResponse(JSONArray response)
            {
                Type responseType = new TypeToken<List<EmployeeEntity>>() {}.getType();

                List<EmployeeEntity> employees = APIManager.GSON.fromJson(response.toString(), responseType);

                successCallback.accept(employees);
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

    private static JsonObjectRequest GetEmployeeByIDRequest(int id, Consumer<EmployeeEntity> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + EmployeeEntity.Endpoint + "/" + id;

        Response.Listener<JSONObject> successResponse = new Response.Listener<JSONObject>()
        {
            @Override
            public void onResponse(JSONObject response)
            {
                EmployeeEntity employee = APIManager.GSON.fromJson(response.toString(), EmployeeEntity.class);

                successCallback.accept(employee);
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
    private static JsonObjectRequest AddEmployeeRequest(EmployeeEntity employee, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + EmployeeEntity.Endpoint;

        try
        {
            JSONObject jsonRequest = new JSONObject(APIManager.GSON.toJson(employee));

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
            Log.e("EmployeeServiceError", "Invalid JSON format: " + e.getMessage());

            return null;
        }
    }

    // PUT requests
    private static JsonObjectRequest UpdateEmployeeRequest(int id, EmployeeEntity employee, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + EmployeeEntity.Endpoint + "/" + id;

        try
        {
            JSONObject jsonRequest = new JSONObject(APIManager.GSON.toJson(employee));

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
            Log.e("EmployeeServiceError", "Invalid JSON format: " + e.getMessage());

            return null;
        }
    }

    // DELETE requests
    private static StringRequest DeleteEmployeeRequest(int id, Consumer<String> successCallback, Consumer<VolleyError> errorCallback)
    {
        String url = APIManager.URL + EmployeeEntity.Endpoint + "/" + id;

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
    private static void OutputEmployeeInfo(EmployeeEntity employee)
    {
        String output =
                "Employee ID: "
                + employee.GetID()
                + ", Employee Name: "
                + employee.GetFirstName()
                + " "
                + employee.GetLastName()
                + ", Employee Email: "
                + employee.GetEmail();

        Log.d("EmployeeServiceInfo", output);
    }
}
