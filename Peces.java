/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Usuario
 */
public class Peces {
    
    private int id ;
    private String nom;
    
    
    public Peces(int id , String nom){
        
        this.id =id;
        this.nom = nom;
    }
    public int getid(){
         return id;
   }
    public String getnom(){
        return nom;
    }
    
}
