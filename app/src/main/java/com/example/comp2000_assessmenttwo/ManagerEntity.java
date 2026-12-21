package com.example.comp2000_assessmenttwo;

public class ManagerEntity extends UserEntity
{
    public static String Endpoint = "managers";

    public ManagerEntity(int ID, String FirstName, String LastName, String Email)
    {
        super(ID, FirstName, LastName, Email);
    }
}
