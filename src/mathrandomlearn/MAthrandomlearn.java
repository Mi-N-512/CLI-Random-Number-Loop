/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mathrandomlearn;

/**
 *
 * @author Contributor
 */
public class MAthrandomlearn {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        do {            
            randomnum();
        } while (randomnum() != 998);

        
        
    }
    public static int randomnum(){
        
        int num =0;
               
 num = (int) ( Math.random()*899 + 100);
        System.out.println(num);
 return num;
    }
        
    
}
