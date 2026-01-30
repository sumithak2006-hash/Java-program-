Import java.applet.Applet; 
Import java.awt.Graphics; 
Public class Blueprint extends Applet { 
    Public void paint(Graphics g) { 
        g.drawRect(50, 50, 200, 100);     // Room 
        g.drawOval(300, 70, 50, 50);      // Vent 
        g.drawLine(50, 200, 250, 200);    // Wall 
        g.drawLine(50, 200, 50, 300); 
    } 
} 