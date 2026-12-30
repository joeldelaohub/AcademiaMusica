/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.CardLayout;
import javax.swing.JPanel;

/**
 * Esta clase es encargada de hacer los cambios entre paneles.
 * <br></br>
 * se usa bastante cuando se intenta cambiar de panel entre el panel de autenticacion
 * <br></br>
 * y el panel de Administrador o Colaborador.
 * <br></br>
 * Esta clase nos ahorra el estar pasando instancias entre los constructores
 * <br></br>
 * de los paneles y solo pasamos una instancia del navegador.
 * <br></br>
 * esto hace que cada instancia que se cree de la clase de Navegador, se encargue
 * <br></br>
 * unicamente de una tarea en especifico. Por ejemplo un Navegador, que cambie solo
 * entre el panel de Autenticacion y paneles de los Usuarios.
 * <br></br>
 * Otro Navegador, que se encargue de cambiar unicamente entre el login y registro.
 * @author joeld
 */
public class Navegador {
    private final CardLayout card = new CardLayout();
    private final JPanel panel = new JPanel(card);
    private boolean hayCambios = false;

    public void agregar(JPanel panel, String nombre) {
        this.panel.add(nombre, panel);
    }
    
    public void mostrar(String nombre) {
        card.show(panel, nombre);
    }
    
    public JPanel getPanel() {
        return this.panel;
    }
    
    public void marcarCambios() {
        this.hayCambios = true;
    }
    
    public boolean getHayCambios() {
        return this.hayCambios;
    }
    
    public void setCambios(boolean cambios) {
        this.hayCambios = cambios;
    }
}
