package com.exceptionhandling;

import java.io.Closeable;
import java.io.IOException;


    class databaseResource implements AutoCloseable
    {
        @Override
        public void close() throws Exception
        {
            System.out.println("Database Resource Closed Successfully");
        }
    }

    class FileResource implements Closeable
    {

        @Override
        public void close() throws IOException
        {
            System.out.println("File Resource closed successfully");
        }
    }
    public class TryWithResources1
    {
        public static void main(String[] args) throws Exception
        {
            databaseResource dr = new databaseResource();
            FileResource fr = new FileResource();
            try(dr;fr)
            {

                System.out.println(10/0);
            }
            catch(ArithmeticException e)
            {
                System.out.println("Divide by Zero problem");
            }
        }
}
