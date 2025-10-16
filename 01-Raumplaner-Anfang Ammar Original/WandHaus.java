
import java.awt.Shape;
import java.awt.geom.GeneralPath;
import java.awt.geom.Rectangle2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.Rectangle;

/**
 * Beschreiben Sie hier die Klasse WandHaus.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class WandHaus
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen protected int xPosition;
    protected int yPosition;
    protected int xPosition;
    protected int orientierung;
    protected String farbe;
    protected boolean istSichtbar;
    /**
     * Konstruktor für Objekte der Klasse WandHaus
     */
    public WandHaus()
    {
        // Instanzvariable initialisieren
        xPosition=0;
        yPosition=0;
        farbe = "schwarz";
        orientierung = 0 ;
        istSichtbar= true;
    }

   protected Shape gibAktuelleFigur() {
   
       Rectangle Wand = new Rectangle(50, 50, 1150, 900);
   
   
        AffineTransform Cypher= new AffineTransform();
        Cypher.translate(xPosition, yPosition);
        Rectangle2D umriss = Wand.getBounds2D();
        Cypher.rotate(Math.toRadians(orientierung),umriss.getX()+umriss.getWidth()/2,umriss.getY()+umriss.getHeight()/2);
        return  Cypher.createTransformedShape(Wand);
   
    
    
    }
   
    

    public String gibFarbe() {
        return farbe;
    }
    
}
