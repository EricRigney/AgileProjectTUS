package tus.ie;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;;

public class MyTicketsGUI extends JFrame {

	private String loggedInUser;
	private TicketManager ticketManager;

	private final Color NAVY = new Color(18, 32, 58);
	private final Color LIGHT = new Color(245, 247, 252);
	private final Color BLUE = new Color(45, 105, 230);

	public MyTicketsGUI(String loggedInUser) {
		
		this.loggedInUser = loggedInUser;
		ticketManager = new TicketManager();
		
		setTitle("EventPass - My Tickets");
		setSize(650, 500);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		
		setLayout(new BorderLayout());
		
		// Header
		JPanel headerPanel = new JPanel(new BorderLayout());
		headerPanel.setBackground(NAVY);
		headerPanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
		
		JLabel titleLabel = new JLabel("MY TICKETS", SwingConstants.CENTER);
		titleLabel.setFont( new Font("Arial", Font.BOLD,28));
		titleLabel.setForeground(Color.WHITE);
		
		headerPanel.add(titleLabel, BorderLayout.CENTER);
		add(headerPanel, BorderLayout.NORTH);
		
		// Tickets List
		JPanel mainPanel = new JPanel(new BorderLayout(10,10));
		mainPanel.setBackground(LIGHT);
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
		
		JLabel description = new JLabel("Your purchased EventPass tickets");
		description.setFont(new Font("Arial", Font.BOLD,16));
		
		DefaultListModel<String> ticketModel = new DefaultListModel<>();
		
		ArrayList<ResaleTicket> userTickets = ticketManager.getUserTickets(loggedInUser);
		
		for (ResaleTicket ticket : userTickets) {
			
			String ticketDetails = "Ticket ID: " + ticket.getTicketID() + " | Event: " + ticket.getEventName() + " | Date: " + ticket.getEventDate() + " | Seat: " + ticket.getSeatID() + " | Price:" + String.format("%.2f", ticket.getOriginalPrice()) + " | Resale: " + (ticket.getAvailableForResale() ? "Listed" : "Not Listed");
		
		ticketModel.addElement(ticketDetails);
		} 
		
		JList<String> ticketList = new JList<>(ticketModel);
		ticketList.setFont(new Font("Arial", Font.PLAIN, 13));
		ticketList.setFixedCellHeight(55);
		
		JScrollPane scrollPane = new JScrollPane(ticketList);
		
		// List for Resale Button 
		JButton resaleButton = new JButton("List Selected Ticket for Resale");
		resaleButton.setFont(new Font("Arial", Font.BOLD, 14));
		resaleButton.setForeground(BLUE);
		
		resaleButton.addActionListener(e -> {
			
			int selectedIndex = ticketList.getSelectedIndex();
			
			if (selectedIndex == -1) {
			
			JOptionPane.showMessageDialog(this, "Please select a ticket first.", "No ticket Selected", JOptionPane.WARNING_MESSAGE);
			
			return;
		}
			ResaleTicket selectedTicket = userTickets.get(selectedIndex);

			if (selectedTicket.getAvailableForResale()) {
				
				JOptionPane.showMessageDialog(this, "This ticket is already listed for resale", "Already Listed", JOptionPane.INFORMATION_MESSAGE);
				
				return;
			}
			
			int confirm = JOptionPane.showConfirmDialog(this, "List the ticket for resale at its original price of " + String.format("%.2f", selectedTicket.getOriginalPrice()) + "?", "Confirm Resale", JOptionPane.YES_NO_OPTION);
			
			boolean listed = ticketManager.listTicket(selectedTicket.getTicketID(), loggedInUser, selectedTicket.getOriginalPrice());
			
			if (listed) {
				
				JOptionPane.showMessageDialog(this, "Your ticket has been listed for resale!");
				
				dispose();
				
				MyTicketsGUI ticketsWindow = new MyTicketsGUI(loggedInUser);
				
				ticketsWindow.setVisible(true);
				
			} else {
				
				JOptionPane.showMessageDialog(this, "Unable to list the ticket for resale.", "Resale Failed", JOptionPane.ERROR_MESSAGE);
				
			}
		}
	});

	// Close Button
	JButton closeButton = new JButton("Close");
	closeButton.setFont(new Font("Arial",Font.BOLD,14));
	closeButton.setForeground(BLUE);

	closeButton.addActionListener(e-> dispose());
		
	JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,15,5));
	
		buttonPanel.setBackground(LIGHT);
		buttonPanel.add(resaleButton);
		buttonPanel.add(closeButton);
		
		mainPanel.add(description, BorderLayout.NORTH);
		mainPanel.add(scrollPane, BorderLayout.CENTER);
		mainPanel.add(buttonButton, BorderLayout.SOUTH);
		
		add(mainPanel, BorderLayout.CENTER);

		
		
		if (userTickets.isEmpty()) {
			JOptionPane.showMessageDialog(this, "You have not purchased any tickets yet", "No tickets Found", JOptionPane.INFORMATION_MESSAGE);
		}
	}
}
