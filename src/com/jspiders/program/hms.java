package com.jspiders.program;
import java.util.Scanner;
import java.lang.InterruptedException;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;

public class hms  {
	private static final String dburl="jdbc:mysql://localhost/hotel_db";
	private static final String user="root"; 
	private static final String password="gunal3152";
	public static void main(String[] args) throws Exception {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
		try {
			Connection con=DriverManager.getConnection(dburl,user,password);
			while(true) {
				System.out.println("    \t\t WELCOME TO      ");
				System.out.println("---\t TAJ GROUP OF HOTELS-----");
				Scanner scn=new Scanner(System.in);
				System.out.println("\t1.RESERVE A ROOM");
				System.out.println("\t2.VIEW ROOM RESERVATION");
				System.out.println("\t3.GET A ROOM NUMBER");
				System.out.println("\t4.UPDATE RESERVATION");
				System.out.println("\t5.DELETE RESERVATION");
				System.out.println("\t0.EXIT");
				System.out.println("CHOOSE AN OPTION");
				int choice=scn.nextInt();
				switch(choice) {
				case 1:reserveroom(con,scn);
				break;
				case 2:viewReservation(con);
				break;
				case 3:getRoomNumber(con,scn);
				break;
				case 4:updateReservation(con,scn);
				break;
				case 5:deleteReservation(con,scn);
				break;
				case 0:exit();
				scn.close();
				return;
				default : System.out.println("Invalid Choice!!!! Try Again!!!!");
				}
				
			}
			
		}
		catch(SQLException e) {
			System.out.println(e.getMessage());
		}
	}
private static void viewReservation(Connection con) {
	try {
		String query="SELECT r_id,guest_name,guest_contact,room_number,r_date FROM RESERVATION";
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		System.out.println("              Current Reservations          ");
		System.out.println("+----------|--------------------|---------------|-----------------|------------------+");
		System.out.println("|   R_ID   |      GUEST NAME    |    ROOMNUM    |     CONTACT     |        DATE      |");
		System.out.println("+----------|--------------------|---------------|-----------------|------------------+");
		
		while(rs.next()) {
			int id=rs.getInt("r_id");
			String guest=rs.getString("guest_name");
			int room=rs.getInt("room_number");
			String contact=rs.getString("guest_contact");
			String date=rs.getTimestamp("r_date").toString();
			
			System.out.printf("|  %-14d | %-15s | %-13d | %20s | %-19s |\n ",id,guest,room,contact,date);
		}
		
	}
	catch(Exception e) {
		e.printStackTrace(); //System.out.println(e.getMessage()): // use any one
	}
	System.out.println("+-------------------------------------------------------------------------------------+");
}

private static void getRoomNumber(Connection con,Scanner scn) {
	try {
		System.out.println("ENTER RESERVATION ID ");
		int id=scn.nextInt();
		System.out.println("ENTER GUEST NAME");
		String name=scn.next();
		String query="SELECT room_number FROM RESERVATION WHERE r_id="+id+" AND guest_name='"+name+"'";
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		if(rs.next()){
			int room=rs.getInt("room_number");
			System.out.println("ROOM NUMBER FOR GIVEN RESERVATION:"+room);
			System.out.println("Reservation ID =" +id+"\nGuest_Name :"+name);
		}
		else {
			System.out.println("WRONG INPUTS LIKE id,name"+id+" "+name); //" " --- for gap b/w id and name
		}
	}
	catch(Exception e){
		e.printStackTrace();
	}
	System.out.println("-------------+  HAVE A GREAT DAY!!!+----------------");
}

public static void updateReservation(Connection con,Scanner scn) {
	try {
	System.out.println("Enter Reservation ID");
	int id=scn.nextInt();
	if(! reservationExists(con,id)) {
		System.out.println("Reservation does not exist!!!");
		return;
	}
	System.out.println("Enter new guest name:");
	String name=scn.next();
	scn.nextLine();
	System.out.println("Enter new room number:");
	int room=scn.nextInt();
	System.out.println("Enter new contact number");
	String contact=scn.next();
	String query="UPDATE reservation SET guest_name='"+name+"',room_number="+room+",guest_contact='"+contact+"' WHERE r_id="+id+" ";
	Statement stmt=con.createStatement();
	int row=stmt.executeUpdate(query);
	if(row>0) {
		System.out.println("Update Reservation Done Succefully for /n");
		System.out.println("    Given id :"+ id);
	}
	else
	{
	  System.out.println("Update Reservation Failed for \n");
	  System.out.println("       Given id" + id);
	}
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}
public static void deleteReservation(Connection con,Scanner scn) {
	try {
	System.out.println("Enter Reservation ID");
	int id=scn.nextInt();
	if(! reservationExists(con,id)) {
		System.out.println("Reservation does not exist!!!");
		return;
	}
	String query="Delete from reservation  WHERE r_id="+id;
	Statement stmt=con.createStatement();
	int row=stmt.executeUpdate(query);
	if(row>0) {
		System.out.println("Reservation Deleted Succefully for \n");
		System.out.println("    Given id :"+ id);
	}
	else
	{
	  System.out.println("Reservation deleted is Failed for \n");
	  System.out.println("       Given id" + id);
	}
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}
private static boolean reservationExists(Connection con, int id) {
	try {
		String query="SELECT r_id FROM reservation WHERE r_id="+id;
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery(query);
		return rs.next();
	}
	catch(Exception e){
		System.out.println(e.getMessage());
		return false;
	}
}
public static void exit() throws InterruptedException{
	System.out.println("Existing from System");
	int i=5;
	while(i !=0) {
		System.out.println(" , ");
		Thread.sleep(2000);
		i--;
	}
	System.out.println();
	System.out.println("Thank you");
}
private static void reserveroom(Connection con,Scanner scn){
	try {
		System.out.println("ENTER GUEST NAME");
		String guestname=scn.next();
		scn.nextLine();
		System.out.println("ENTER CONTACT NUMBER");
		String contactnum=scn.next();
		System.out.println("ENTER ROOM NUMBER");
		int roomnum=scn.nextInt();
		String query="INSERT INTO reservation(guest_name,guest_contact,room_number)VALUES('"+guestname+"','"+contactnum+"',"+roomnum+")";
		Statement stmt=con.createStatement();
		int count=stmt.executeUpdate(query)
				
				;
		if(count>0) {
			System.out.println("RESERVATION DONE SUCCESSSFULLY");
		}
		else {
			System.out.println("RESERVATION FAILED .......TRY AGAIN!!!!");
		     }
		}
	catch(Exception e) {
		e.printStackTrace();
	}
}
}
