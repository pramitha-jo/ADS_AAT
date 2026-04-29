import javax.swing.*;
import java.awt.*;

class TreePanel extends JPanel {

    Node root;

    public void setRoot(Node root) {
        this.root = root;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (root != null) {
            drawNode(g, root, getWidth() / 2, 60, getWidth() / 4);
        }
    }

    private void drawNode(Graphics g, Node node, int x, int y, int gap) {

        if (node == null) return;

        String text = (node.numKeys == 1)
                ? "[" + node.key1 + "]"
                : "[" + node.key1 + "|" + node.key2 + "]";

        g.setColor(new Color(135, 206, 250));
        g.fillRoundRect(x - 30, y - 20, 60, 30, 10, 10);

        g.setColor(Color.BLACK);
        g.drawRoundRect(x - 30, y - 20, 60, 30, 10, 10);
        g.drawString(text, x - 15, y);

        if (!node.isLeaf) {

            if (node.left != null) {
                g.drawLine(x, y, x - gap, y + 80);
                drawNode(g, node.left, x - gap, y + 80, gap / 2);
            }

            if (node.middle != null) {
                g.drawLine(x, y, x, y + 80);
                drawNode(g, node.middle, x, y + 80, gap / 2);
            }

            if (node.numKeys == 2 && node.right != null) {
                g.drawLine(x, y, x + gap, y + 80);
                drawNode(g, node.right, x + gap, y + 80, gap / 2);
            }
        }
    }
}