package org.example;

import jakarta.mail.AuthenticationFailedException;
import jakarta.mail.MessagingException;
import jakarta.mail.SendFailedException;
import jakarta.mail.internet.AddressException;

import javax.swing.*;
import java.awt.*;

//This GUI was created with the help of AI since i am not very familiar with swing.

public class EPostGui {

    public static void main(String[] args){

        JFrame frame = new JFrame("Epost");
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JPanel fieldsPanel = new JPanel(new GridLayout(7, 2, 8, 8));

        JTextArea entriesArea = new JTextArea(10, 40);
        entriesArea.setEditable(false);
        entriesArea.setLineWrap(true);
        entriesArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(entriesArea);

        JFrame entriesFrame = new JFrame("Epost");
        entriesFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        entriesFrame.add(scrollPane);
        entriesFrame.setSize(600, 500);
        entriesFrame.setLocationRelativeTo(frame);

        JLabel server = new JLabel("Server");
        JLabel port = new JLabel("Port");
        JLabel username = new JLabel("Username");
        JLabel password = new JLabel("Password");
        JLabel from = new JLabel("From");
        JLabel to = new JLabel("To");
        JLabel subject = new JLabel("Subject");
        JLabel message = new JLabel("Message");

        JTextField serverField = new JTextField("smtp.gmail.com");

        JTextField portField = new JTextField("587");

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JTextField fromField = new JTextField();
        JTextField toField = new JTextField();
        JTextField subjectField = new JTextField();
        JTextArea messageArea = new JTextArea();


        JButton sendButton = new JButton();


        sendButton.addActionListener(event -> {
            try {
                String serverString = serverField.getText().strip();

                if (serverString.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Enter an SMTP server.");
                    return;
                }

                int portNumber;
                try {
                    portNumber = Integer.parseInt(portField.getText().strip());
                    if (portNumber < 1 || portNumber > 65535) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(frame, "Enter a port number from 1 to 65535.");
                    return;
                }

                EmailEntry entry = new EmailEntry(usernameField.getText(),new String(passwordField.getPassword()),
                        fromField.getText(), toField.getText(), subjectField.getText(), messageArea.getText());

                EmailSender.sendMessage(entry, serverString, portNumber);

                usernameField.setText("");
                passwordField.setText("");
                fromField.setText("");
                toField.setText("");
                subjectField.setText("");
                messageArea.setText("");

            } catch (AddressException e) {
                JOptionPane.showMessageDialog(frame, "One of the email adresses is incorrect!");
            } catch (AuthenticationFailedException e) {
                JOptionPane.showMessageDialog(frame, "Incorrect username or password!");
            } catch (SendFailedException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(frame, "The email could not be sent.");
            } catch (MessagingException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(frame, "A mail error occurred. Check the console for details.");
            }

        });


        fieldsPanel.add(server);
        fieldsPanel.add(serverField);
        fieldsPanel.add(port);
        fieldsPanel.add(portField);
        fieldsPanel.add(username);
        fieldsPanel.add(usernameField);
        fieldsPanel.add(password);
        fieldsPanel.add(passwordField);
        fieldsPanel.add(from);
        fieldsPanel.add(fromField);
        fieldsPanel.add(to);
        fieldsPanel.add(toField);
        fieldsPanel.add(subject);
        fieldsPanel.add(subjectField);
        panel.add(fieldsPanel, BorderLayout.NORTH);

        JPanel commentPanel = new JPanel(new BorderLayout(0, 4));
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        commentPanel.add(message, BorderLayout.NORTH);
        commentPanel.add(new JScrollPane(messageArea), BorderLayout.CENTER);
        panel.add(commentPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        sendButton.setText("Send");
        buttonPanel.add(sendButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);



        frame.setSize(600,500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setVisible(true);
    }

}

