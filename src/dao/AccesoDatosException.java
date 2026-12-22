/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author joeld
 */
public class AccesoDatosException extends Exception{

    public AccesoDatosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
    
    public AccesoDatosException(String mensaje) {
        super(mensaje);
    }
}
