package org.studentrecord.management;

import studentrecordmanagement_Utility.Hibernate_Utility;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        Hibernate_Utility.getsessionfactory();
    }
}
