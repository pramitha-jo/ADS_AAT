import javax.swing.*;
import java.awt.*;

public class TreeGUI extends JFrame {

    TwoThreeTree tree = new TwoThreeTree();
    TreePanel panel = new TreePanel();
    JTextField input = new JTextField(25);

    public TreeGUI() {

        setTitle("2-3 Tree System");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tree.setListener(root -> {
            panel.setRoot(root);
            panel.repaint();
        });

        JPanel control = new JPanel(new GridLayout(2, 5));

        JButton insert = new JButton("Insert");
        JButton search = new JButton("Search");
        JButton delete = new JButton("Delete");

        JButton batchInsert = new JButton("Batch Insert");
        JButton batchSearch = new JButton("Batch Search");
        JButton batchDelete = new JButton("Batch Delete");

        JButton pInsert = new JButton("Parallel Insert");
        JButton pSearch = new JButton("Parallel Search");
        JButton pDelete = new JButton("Parallel Delete");

        JButton compare = new JButton("Compare");

        control.add(input);
        control.add(insert);
        control.add(search);
        control.add(delete);

        control.add(batchInsert);
        control.add(batchSearch);
        control.add(batchDelete);

        control.add(pInsert);
        control.add(pSearch);
        control.add(pDelete);

        control.add(compare);

        // ================= ACTIONS =================

        insert.addActionListener(e ->
                tree.insert(parseOne(input.getText()))
        );

        search.addActionListener(e ->
                msg(tree.search(parseOne(input.getText()))
                        ? "Found" : "Not Found")
        );

        delete.addActionListener(e ->
                msg(tree.delete(parseOne(input.getText())))
        );

        batchInsert.addActionListener(e ->
                tree.batchInsert(parse(input.getText()))
        );

        batchSearch.addActionListener(e ->
                msg(tree.batchSearch(parse(input.getText())).toString())
        );

        batchDelete.addActionListener(e ->
                msg(tree.batchDelete(parse(input.getText())).toString())
        );

        pInsert.addActionListener(e ->
                tree.parallelInsert(parse(input.getText()))
        );

        pSearch.addActionListener(e ->
                msg(tree.parallelSearch(parse(input.getText())).toString())
        );

        pDelete.addActionListener(e ->
                msg(tree.parallelDelete(parse(input.getText())).toString())
        );

        compare.addActionListener(e -> {
            int[] arr = parse(input.getText());
            msg(tree.compareInsert(arr));
        });

        add(control, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    private int[] parse(String s) {
        String[] p = s.split(",");
        int[] a = new int[p.length];
        for (int i = 0; i < p.length; i++)
            a[i] = Integer.parseInt(p[i].trim());
        return a;
    }

    private int parseOne(String s) {
        return Integer.parseInt(s.trim());
    }

    private void msg(String m) {
        JOptionPane.showMessageDialog(this, m);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TreeGUI::new);
    }
}