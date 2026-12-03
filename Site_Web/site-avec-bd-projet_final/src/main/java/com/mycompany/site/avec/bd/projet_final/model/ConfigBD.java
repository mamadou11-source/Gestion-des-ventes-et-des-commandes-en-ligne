/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.site.avec.bd.projet_final.model;

/**
 *
 * @author hp
 */
public class ConfigBD {
    static{
    try{Class.forName("oracle.jdbc.OracleDriver");
    } catch (ClassNotFoundException e){throw new RuntimeException("Driver Oracle non trouvé", e);}
    }
}
private static final String URL="jdbc:oracle:thin:@//localhost:1521/FREEPDB1_MAMADOU";
private static final String USER="JF";// il faudra utiliser un user avec moins de permission
private static final String PASS="123";
private ConfigBD{
}// non instanciable à cause de private
public static Connection getConnection() 
        throws SQLException{return DriverManager.getConnection(URL,USER,PASS);}
