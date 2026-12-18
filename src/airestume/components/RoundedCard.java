
package airestume.components;

import javax.swing.*;
import java.awt.*;

public class RoundedCard extends JPanel {

    private final int radius;
    private final Color cardColor;

    public RoundedCard(int radius, Color cardColor) {
        this.radius = radius;
        this.cardColor = cardColor;

        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(cardColor);

        g2.fillRoundRect(
                0, 0,
                getWidth(),
                getHeight(),
                radius,
                radius
        );

        g2.dispose();

        super.paintComponent(g);
    }
}
