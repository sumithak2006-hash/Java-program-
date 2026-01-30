import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

/*
<applet code="SmartHomeApplet" width=300 height=200>
</applet>
*/

public class SmartHomeApplet extends Applet implements ActionListener {
    Button on = new Button("ON"), off = new Button("OFF");

    public void init() {
        add(on); add(off);
        on.addActionListener(this);
        off.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        setBackground(e.getSource() == on ? Color.YELLOW : Color.BLACK);
    }
}