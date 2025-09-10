/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actclasegenericos;

/**
 *
 * @author avitm
 */
public class Libro extends MaterialDigital{
    
    public Libro(String titulo, String autor, int anodepublicacon) {
        super(titulo, autor, anodepublicacon);
    }
    public void ShowInfo() {
        System.out.println("titulo:"+this.titulo+"autor:"+this.autor+"año de publicacion:"+this.anodepublicacon);
    }
    
  
    
}
