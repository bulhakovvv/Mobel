import java.awt.Shape;
import java.awt.geom.GeneralPath;
import java.awt.geom.Rectangle2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
/**
 * Beschreiben Sie hier die Klasse Mšbel.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public abstract class Mšbel 
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    protected int xPosition;
    protected int yPosition;
    protected int orientierung;
    protected String farbe;
    protected boolean istSichtbar;
    protected int breite;
    protected int tiefe;

    /**
     * Konstruktor fŸr Objekte der Klasse Mšbel
     */
    public Mšbel()
    {
        // Instanzvariable initialisieren
       
    }

    protected abstract Shape gibAktuelleFigur();
    public void zeige() {
        if (!istSichtbar) {
            istSichtbar = true;
            zeichne();
        }
    }
    
    /**
     * Mache dieses Objekt unsichtbar. Wenn es bereits unsichtbar ist, tue nichts.
     */
    public void verberge() {
        loesche(); // "tue nichts" wird in loesche() abgefangen.
        istSichtbar = false;
    }
    
    /**
     * Drehe auf den angegebenen Winkel
     */
    public void dreheAuf(int neuerWinkel) {
        while(neuerWinkel > 0)
    { loesche();
     orientierung=orientierung+1;/*yposition++*/
     zeichne();
     neuerWinkel=neuerWinkel-1;
      try
      {
          Thread.sleep(10);
      }
      catch (InterruptedException ie)
      {
          ie.printStackTrace();
      }
      while(neuerWinkel < 0)
    { loesche();
     orientierung=orientierung-1;/*yposition++*/
     zeichne();
     neuerWinkel=neuerWinkel+1;
      try
      {
          Thread.sleep(10);
      }
      catch (InterruptedException ie)
      {
          ie.printStackTrace();
      }
                  
        
        
       
        }
    }
}
    
    /**
     * Bewege dieses Objekt horizontal um 'entfernung' Bildschirmpunkte.
     */
    public void bewegeHorizontal(int entfernung) {
        while(entfernung > 0)
    { loesche();
     xPosition=xPosition+1;/*yposition++*/
     zeichne();
     entfernung=entfernung-1;
      try
      {
          Thread.sleep(10);
      }
      catch (InterruptedException ie)
      {
          ie.printStackTrace();
      }
      while(entfernung < 0)
    { loesche();
     xPosition=xPosition-1;/*yposition++*/
     zeichne();
     entfernung=entfernung+1;
      try
      {
          Thread.sleep(10);
      }
      catch (InterruptedException ie)
      {
          ie.printStackTrace();
      }
                  
        
        
       
        }
    }
}
    
    /**
     * Bewege dieses objekt vertikal um 'entfernung' Bildschirmpunkte.
     */
    public void bewegeVertikal(int entfernung) {
    while(entfernung > 0)
    { loesche();
     yPosition=yPosition+1;/*yposition++*/
     zeichne();
     entfernung=entfernung-1;
      try
      {
          Thread.sleep(10);
      }
      catch (InterruptedException ie)
      {
          ie.printStackTrace();
      }
      while(entfernung < 0)
    { loesche();
     yPosition=yPosition-1;/*yposition++*/
     zeichne();
     entfernung=entfernung+1;
      try
      {
          Thread.sleep(10);
      }
      catch (InterruptedException ie)
      {
          ie.printStackTrace();
      }
                  
        
        
       
        }
    }
}
    
    
    /**
     * Aendere die Farbe dieses Objektes in 'neueFarbe'.
     * Gueltige Angaben sind "rot", "gelb", "blau", "gruen",
     * "lila" und "schwarz".
     */
    public void aendereFarbe(String neueFarbe) {
        loesche();
        farbe = neueFarbe;
        zeichne();
    }
    
    /**
     * Zeichne dieses Objekt mit seinen aktuellen Werten auf den Bildschirm.
     */
    private void zeichne() {
        if (istSichtbar) {
            Shape figur = gibAktuelleFigur();
            Leinwand leinwand = Leinwand.gibLeinwand();
            leinwand.zeichne (
              this,           // leinwand kennt das Objekt
              farbe,          // definiert seine Zeichenfarbe
              figur);         // definiert seinen grafischen Aspekt
            leinwand.warte(10);
        }
    }
    
    /**
     * Loesche dieses Objekt vom Bildschirm.
     */
    private void loesche() {
        if (istSichtbar){
            Leinwand leinwand = Leinwand.gibLeinwand();
            leinwand.entferne(this);
        }
    }
}
