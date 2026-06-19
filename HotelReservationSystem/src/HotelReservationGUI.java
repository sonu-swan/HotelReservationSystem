
import javax.swing.*;
import java.awt.*;

public class HotelReservationGUI extends JFrame{
 JTextField name=new JTextField();
 JComboBox<String> type=new JComboBox<>(new String[]{"Standard","Deluxe","Suite"});
 JTextArea out=new JTextArea();
 ReservationManager manager=new ReservationManager();

 public HotelReservationGUI(){
   setTitle("Hotel Reservation System");
   setSize(700,500);
   setDefaultCloseOperation(EXIT_ON_CLOSE);
   setLayout(new BorderLayout());

   JPanel top=new JPanel(new GridLayout(3,2,8,8));
   top.add(new JLabel("Customer Name"));
   top.add(name);
   top.add(new JLabel("Room Type"));
   top.add(type);
   JButton book=new JButton("Book Room");
   JButton clear=new JButton("Clear");
   top.add(book); top.add(clear);

   out.setEditable(false);
   add(top,BorderLayout.NORTH);
   add(new JScrollPane(out),BorderLayout.CENTER);

   book.addActionListener(e->{
      String res=manager.book(name.getText(),type.getSelectedItem().toString());
      out.append(res+"\n----------------------\n");
   });
   clear.addActionListener(e->{name.setText("");out.setText("");});
   setLocationRelativeTo(null);
   setVisible(true);
 }
}
