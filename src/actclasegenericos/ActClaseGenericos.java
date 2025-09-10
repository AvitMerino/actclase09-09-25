/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actclasegenericos;

/**
 *
 * @author avitm
 */
public class ActClaseGenericos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     inventario<revista> inventario1 = new inventario<>();
       revista erer = new revista("halo","avit",2020,"hgh");      
       Libro xdxd = new Libro("verde20","antonio",2555);
          inventario1.Agarrar(erer);   
//          inventario1.Agarrar(xdxd);
          
    }
    
}
