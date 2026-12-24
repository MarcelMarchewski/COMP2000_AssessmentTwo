package com.example.comp2000_assessmenttwo;

// Represents the user's serverside account locally
public class UserEntity
{
    // User data
    private String _id;
    private String username;
    private String password;
    private String firstname;
    private String lastname;
    private String email;
    private String contact;
    private String usertype;

    public UserEntity() {  }

    public UserEntity(String Username, String Password, String FirstName, String LastName, String Email, String Contact, String Usertype)
    {
        username = Username;
        password = Password;

        firstname = FirstName;
        lastname = LastName;

        email = Email;

        contact = Contact;
        usertype = Usertype;
    }

    // Getters

    public String GetUsername()
    {
        return this.username;
    }

    public String GetPassword()
    {
        return this.password;
    }

    public String GetFirstName() { return this.firstname; }

    public String GetLastName()
    {
        return this.lastname;
    }

    public String GetEmail()
    {
        return this.email;
    }

    public String GetContact()
    {
        return this.contact;
    }

    public String GetUsertype()
    {
        return this.usertype;
    }

    // Setters

    public void SetUsername(String username) { this.username = username; }

    public void SetPassword(String password) { this.password = password; }

    public void SetFirstName(String firstName)
    {
        this.firstname = firstName;
    }

    public void SetLastName(String lastName)
    {
        this.lastname = lastName;
    }

    public void SetEmail(String email)
    {
        this.email = email;
    }

    public void SetContact(String contact) { this.contact = contact; }

    // Private to prevent hooking methods from giving users elevated permissions
    private void SetUsertype(String usertype) { this.usertype = usertype; }
}
