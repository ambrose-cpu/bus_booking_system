import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BusTicketSystem extends JFrame implements ActionListener {

    JTextField nameField;
    JComboBox<String> routeBox;
    JComboBox<Integer> seatBox;
    JButton bookButton;
    JTextArea ticketArea;

    public BusTicketSystem(){

        setTitle("Bus Ticket Booking System");
        setSize(400,400);
        setLayout(new FlowLayout());

        // Passenger name
        add(new JLabel("Passenger Name:"));
        nameField = new JTextField(15);
        add(nameField);

        // Route selection
        add(new JLabel("Select Route:"));
        String routes[] = {
                "Nairobi → Kisumu",
                "Nairobi → Mombasa",
                "Nairobi → Nakuru",
                "Nairobi → Eldoret"
        };
        routeBox = new JComboBox<>(routes);
        add(routeBox);

        // Seat selection
        add(new JLabel("Seat Number:"));
        Integer seats[] = new Integer[20];
        for(int i=0;i<20;i++){
            seats[i] = i+1;
        }

        seatBox = new JComboBox<>(seats);
        add(seatBox);

        // Book button
        bookButton = new JButton("Book Ticket");
        bookButton.addActionListener(this);
        add(bookButton);

        // Ticket display
        ticketArea = new JTextArea(8,25);
        add(ticketArea);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String name = nameField.getText();
        String route = (String) routeBox.getSelectedItem();
        int seat = (Integer) seatBox.getSelectedItem();

        int fare = 1200;

        String ticket =
                "------ BUS TICKET ------\n" +
                "Passenger: " + name + "\n" +
                "Route: " + route + "\n" +
                "Seat: " + seat + "\n" +
                "Fare: KES " + fare + "\n" +
                "------------------------";

        ticketArea.setText(ticket);
    }

    public static void main(String[] args){
        new BusTicketSystem();
    }
}