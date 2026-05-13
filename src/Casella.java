

import java.awt.Color;

/**
 *
 * @author rolandosucco
 */
import java.io.Serializable;

/**
 *
 * @author Docente
 */
public class Casella implements Serializable {
    private static final long serialVersionUID = -6470090944414208496L;
 private int valore;
 private Color colore;
 public Casella(){
 setValore(0);
 
 }

    public int getValore() {
        return valore;
    }

    public void setValore(int valore) {
        this.valore = valore;
        setColore();
    }

    public Color getColore() {
        return colore;
    }

    private void setColore() {
        switch(valore){
            case 2:
             colore=new Color(224,224,224);
             break;
            case 4:
             colore=new Color(192,192,192);
             break;
            case 8:
              colore=new Color(255,204,153);
              break;
            case 16:
               colore=new Color(255,153,51);
               break;
            case 32:
                colore=new Color(200,0,0);
                break;
            case 64:
                colore=new Color(255,0,0);
                break;
            case 128:
              colore=new Color(255,255,51);
              break;
            case 256:
                colore=new Color(153,153,0);
                break;
            case 512:
              colore=new Color(186,193,76);
              break;
            case 1024:
                colore=new Color(162,171,46);
                break;
            case 2048:
                colore= new Color(102,0,102);
                break;
            default:
                 colore=new Color(128,128,128);
            
               break;
            
        }
    }
 public String toString(){
 if(valore==0)
     return "";
 return ""+valore;
 }
}
