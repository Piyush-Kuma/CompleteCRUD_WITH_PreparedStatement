package com.piyush;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        //CREATE
        CRUDWithPreparedStatement.insertStudent(1,"piyush",95);

        //GET
        CRUDWithPreparedStatement.getStudent(13);

        //UPDATE
        CRUDWithPreparedStatement.updateStudent(1,"piyush Sharma",98);

        //GET
        CRUDWithPreparedStatement.getStudent(1);

        //DELETE
        CRUDWithPreparedStatement.deleteStudent(1);

        //GET
        CRUDWithPreparedStatement.getStudent(1);
    }
}
