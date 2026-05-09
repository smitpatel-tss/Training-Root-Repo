package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }
}

//public static void BookTicket() {
//
//    try {
//        Connection connection = DriverManager.getConnection();
//
//        // start transaction
//        connection.setAutoCommit(false);
//
//
//        PreparedStatement reserveSeat = connection.prepareStatement(
//                "UPDATE seats SET is_available = false WHERE seat_id = ?"
//        );
//        reserveSeat.setInt(1, 1);
//        reserveSeat.executeUpdate();
//
//        PreparedStatement insertTicket = connection.prepareStatement(
//                "INSERT INTO tickets(seat_id, customer_name) VALUES (?, ?)"
//        );
//        insertTicket.setInt(1, 1);
//        insertTicket.setString(2, "Rahul");
//        insertTicket.executeUpdate();
//
//        PreparedStatement updateSeat = connection.prepareStatement(
//                "UPDATE seats SET is_available = false WHERE seat_id = ?"
//        );
//        updateSeat.setInt(1, 1);
//        updateSeat.executeUpdate();
//
//        // commit if all succeed
//        connection.commit();
//
//        System.out.println("Ticket booked");
//
//    } catch (Exception e) {
//        e.printStackTrace();
//    }
//}
