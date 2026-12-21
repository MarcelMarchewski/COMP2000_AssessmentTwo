package com.example.comp2000_assessmenttwo;

// Parent class for roles held by a given user
public class UserEntity
{
    public static String Endpoint;

    // Unique identifier for user
    private int id;

    // User data
    private String firstName;
    private String lastName;

    private String email;

    public UserEntity(int ID, String FirstName, String LastName, String Email)
    {
        id = ID;

        firstName = FirstName;
        lastName = LastName;

        email = Email;
    }

    // Getters
    public int GetID()
    {
        return this.id;
    }

    public String GetFirstName()
    {
        return this.firstName;
    }

    public String GetLastName()
    {
        return this.lastName;
    }

    public String GetEmail()
    {
        return this.email;
    }

    // Setters

    public void SetID(int id)
    {
        this.id = id;
    }

    public void SetFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public void SetLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public void SetEmail(String email)
    {
        this.email = email;
    }
}
