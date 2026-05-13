

/*
 * @author rolandosucco
 */

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author rolandosucco
 */
public class Salvataggio {
    File f=new File("partita.dat");
    FileOutputStream out=null;
    ObjectOutputStream output=null;
    FileInputStream in=null;
    ObjectInputStream input=null;
    public Salvataggio(){
       
    }
        public void scrivi(Casella[][] c){
             try {
            out=new FileOutputStream(f);
            output=new ObjectOutputStream(out);
        
            output.writeObject(c);
            output.flush();
            out.close();
            output.close();
        } catch (IOException ex) {
            Logger.getLogger(Salvataggio.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        }
        public Casella[][] leggi(){
        if(f.exists()){
            try {
                in=new FileInputStream(f);
                input=new ObjectInputStream(in);
            
         Casella[][] c= new Casella[4][4];
          
                Object b;
                b=input.readObject();
                c=(Casella[][])b;
                System.out.println("ok");
                in.close();
                input.close();
                return c;
            } catch (IOException ex) {
            System.out.println("null io");
              
                return null;    
            } catch (ClassNotFoundException ex) {
             System.out.println("null c");
              
                return null;    
            }
        }
        return null;
        } 
    }
    

