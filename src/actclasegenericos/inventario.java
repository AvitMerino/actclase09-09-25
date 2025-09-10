/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actclasegenericos;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author avitm
 * @param <T>
 */
public class inventario <T extends MaterialDigital>{
public List<T> materiales= new ArrayList<>();

public void Agarrar (T material){
materiales.add(material);

}

public void mostrarinventario(){
    for (T m:materiales){
        m.ShowInfo();
    }
}

}
