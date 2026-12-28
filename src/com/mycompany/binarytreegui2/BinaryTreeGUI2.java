package com.mycompany.binarytreegui2;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class BinaryTreeGUI2 extends JFrame {

    private final BinarySearchTree tree;
    private final TreePanel view;
    private final JTextField inputField;

    public BinaryTreeGUI2() {

        tree = new BinarySearchTree();
        view = new TreePanel(tree);
        inputField = new JTextField(10);

        JButton insertBtn = new JButton("Insert");
        JButton deleteBtn = new JButton("Delete");
        JButton searchBtn = new JButton("Search");

        JPanel panel = new JPanel();

        panel.add(new JLabel("Enter Integer: "));
        panel.add(inputField);
        panel.add(insertBtn);
        panel.add(deleteBtn);
        panel.add(searchBtn);

        setLayout(new BorderLayout());
        add(view, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // INSERT BUTTON
        insertBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int value = Integer.parseInt(
                        inputField.getText().trim()
                    );

                    tree.insert(value);
                    view.repaint();
                    inputField.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        BinaryTreeGUI2.this,
                        "Please enter a valid numeric integer."
                    );
                }
            }
        });

        // DELETE BUTTON
        deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int value = Integer.parseInt(
                        inputField.getText().trim()
                    );

                    tree.delete(value);
                    view.setHighlightedKey(null);
                    view.repaint();
                    inputField.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        BinaryTreeGUI2.this,
                        "Please enter a valid numeric integer."
                    );
                }
            }
        });

        // SEARCH BUTTON
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int value = Integer.parseInt(
                        inputField.getText().trim()
                    );

                    if (tree.search(value)) {

                        view.setHighlightedKey(value);

                        JOptionPane.showMessageDialog(
                            BinaryTreeGUI2.this,
                            "Value " + value + " was found in the tree."
                        );

                    } else {

                        view.setHighlightedKey(null);

                        JOptionPane.showMessageDialog(
                            BinaryTreeGUI2.this,
                            "Value " + value + " was not found in the tree."
                        );
                    }

                    inputField.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        BinaryTreeGUI2.this,
                        "Please enter a valid numeric integer."
                    );
                }
            }
        });

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            BinaryTreeGUI2 frame = new BinaryTreeGUI2();

            frame.setTitle("Binary Tree Visualization GUI");
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

        });
    }
}
