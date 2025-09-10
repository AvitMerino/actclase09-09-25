/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actclasegenericos;

/**
 *
 * @author avitm
 */
public class revista extends MaterialDigital{
    public String fotografo;

    public revista(String titulo, String autor, int anodepublicacon,String fotografo1) {
        super(titulo, autor, anodepublicacon);
        this.fotografo=fotografo1;
    }
       public void ShowInfo() {
        System.out.println("titulo:"+this.titulo+"autor:"+this.autor+"año de publicacion:"+this.anodepublicacon);
    }
    
}

