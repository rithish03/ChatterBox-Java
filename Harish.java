import java.awt.*;
import java.awt.event.*;
import java.net.*;
import java.io.*;

public class Harish extends Frame implements ActionListener, Runnable{
    String client2;

    Label label;

    TextField textField;
    TextArea textArea;
    Button send;

    DataInputStream dataInputStream;
    DataOutputStream dataOutputStream;

    Thread chatWaiting;

    Socket socket;

    Harish(String client2){
        this.client2 = client2;
        setVisible(true);
        setBackground(new Color(60,144,189));

        label = new Label("Chatter Box");
        label.setBounds(180, 70, 150, 20);
        label.setFont(new Font("Poppins", Font.BOLD, 24));
        label.setForeground(new Color(14,68,115));

        textField = new TextField();
        textField.setBounds(150, 110, 140, 30);
        textField.setFont(new Font("Serif", Font.PLAIN,16));
        textField.setBackground(new Color(235, 240, 255));  // customizing the background color
        textField.setForeground(new Color(30, 30, 70));     // Customizing the font color

        textArea = new TextArea("", 10, 40, TextArea.SCROLLBARS_VERTICAL_ONLY);     // (TextToBeDisplayed, noOfRowsDisplayed, noOfColumnsDisplayer, methodsToEnableOrDisableScrollbars)
        textArea.setBounds(130, 150, 300, 250);
        textArea.setFont(new Font("Times New Roman", Font.BOLD, 14));
        textArea.setBackground(new Color(250, 250, 253));
        textArea.setForeground(new Color(40, 40, 60));

        send = new Button("Send");
        send.setBounds(300, 110, 40, 30);
        send.addActionListener(this);


        try {
            socket = new Socket("localhost",9876);

            dataInputStream = new DataInputStream(socket.getInputStream());         // Receives the message and stores it in the getInputStream
            dataOutputStream = new DataOutputStream(socket.getOutputStream());      // Makes the getOutputStream prepared to send the message to the server
        }
        catch(IOException io){
            System.out.println(io);
        }

        chatWaiting = new Thread(this);
        chatWaiting.setDaemon(true);            // Sets the higher priority for this thread
        chatWaiting.start();

        add(label);
        add(textField);
        add(textArea);
        add(send);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setSize(500,500);
        setLayout(null);
        setTitle(client2 + " ChatBox");
    }

    public static void main(String[] args) {
        String name = "Harish";
        new Harish(name);
    }

    public void actionPerformed(ActionEvent e){
        String msg = textField.getText();       // Getting the text from textField and storing it in msg
        textArea.append(client2 + ": " + msg + "\n");  // Displaying the text in the textArea
        textField.setText("");          // After sending the text to the textArea, set the textField empty.

        try {
            dataOutputStream.writeUTF(msg);     // The message from the textField are sent to the server
            dataOutputStream.flush();           // Sends the message immediately without keeping it in the buffer and then send
        }
        catch(IOException E){
            System.out.println(E);
        }
    }

    public void run(){
        while(true){
            try {
                String msg = dataInputStream.readUTF();
                textArea.append("Rithish: " + msg + "\n");
            }
            catch(IOException io){
                System.out.println(io);
            }
        }
    }
}
