package com.example.comp2000_assessmenttwo;

public class EmployeeEntity extends UserEntity
{
    public static String Endpoint = "employees";

    public EmployeeEntity(int ID, String FirstName, String LastName, String Email)
    {
        super(ID, FirstName, LastName, Email);
    }
}
