package tus.ie;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ResaleMarketPlace extends JFrame {

	private String loggedInUser;
	private TicketManager ticketManager;
	private ArrayList<ResaleTicket> displayedTickets;
	private PaymentProcessor paymentProcessor;

	public ResaleMarketPlace(String loggedInUser) {

		this.loggedInUser = loggedInUser;
		this.ticketManager = new TicketManager();
		this.displayedTickets = new ArrayList<>();
		this.paymentProcessor = new PaymentProcessor();

		setTitle("EventPass - Resale Marketplace");
		setSize(750, 500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
		mainPanel.setBackground(new Color(245, 247, 250));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		JLabel heading = new JLabel("Resale Marketplace");
		heading.setFont(new Font("Arial", Font.BOLD, 25));
		heading.setForeground(new Color(25, 45, 80));

		JLabel subtitle = new JLabel("Browse tickets listed by other users");
		subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

		JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));
		headingPanel.setBackground(new Color(245, 247, 250));
		headingPanel.add(heading);
		headingPanel.add(subtitle);

		mainPanel.add(headingPanel, BorderLayout.NORTH);

		DefaultListModel<String> listModel = new DefaultListModel<>();
		JList<String> resaleList = new JList<>(listModel);
		resaleList.setFont(new Font("Arial", Font.PLAIN, 14));
		resaleList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		loadResaleTickets(listModel);

		JScrollPane scrollPane = new JScrollPane(resaleList);
		mainPanel.add(scrollPane, BorderLayout.CENTER);

		JButton purchaseButton = new JButton("Purchase Selected Ticket");
		JButton closeButton = new JButton("Close");

		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(245, 247, 250));
		buttonPanel.add(purchaseButton);
		buttonPanel.add(closeButton);

		purchaseButton.addActionListener(e -> purchaseSelectedTicket(resaleList, listModel));
		closeButton.addActionListener(e -> dispose());

		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		add(mainPanel);
	}

	private void loadResaleTickets(DefaultListModel<String> listModel) {

		listModel.clear();
		displayedTickets.clear();

		ArrayList<ResaleTicket> resaleTickets = ticketManager.getResaleTickets();

		for (ResaleTicket ticket : resaleTickets) {

			if (!ticket.getOwnerUsername().equals(loggedInUser)) {

				displayedTickets.add(ticket);

				String details = "Event:" + ticket.getEventName() + " | Date:" + ticket.getEventDate() + " | Seat:"
						+ ticket.getSeatID() + " | Price:" + ticket.getOriginalPrice();

				listModel.addElement(details);
			}
		}

		if (listModel.isEmpty()) {
			listModel.addElement("No resale tickets currently available");
		}

	}

	private void purchaseSelectedTicket(JList<String> resaleList, DefaultListModel<String> listModel) {

		int selectedIndex = resaleList.getSelectedIndex();

		if (selectedIndex == -1) {
			JOptionPane.showMessageDialog(this, "Please select a ticket to purchase.");
			return;
		}

		if (selectedIndex >= displayedTickets.size()) {
			return;
		}

		ResaleTicket selectedTicket = displayedTickets.get(selectedIndex);
		double price = selectedTicket.getOriginalPrice();

		int confirm = JOptionPane.showConfirmDialog(this,
				"Purchase" + selectedTicket.getEventName() + " for " + price + "?", "Confirm Purchase",
				JOptionPane.YES_NO_OPTION);

		if (confirm != JOptionPane.YES_OPTION) {
			return;
		}

		if (paymentProcessor.getBalance() < price) {
			JOptionPane.showMessageDialog(this, "Insufficent balance to purchase this ticket.");
			return;
		}

		boolean purchased = ticketManager.purchaseTicket(selectedTicket.getTicketID(), loggedInUser);

		if (purchased) {

			paymentProcessor.processPayment(price);

			JOptionPane.showMessageDialog(this,
					"Purchase successful! The ticket has been transferred to your account.");

			loadResaleTickets(listModel);

		} else

		{
			JOptionPane.showMessageDialog(this, "This ticket is no longer available.");

			loadResaleTickets(listModel);
		}
	}
}
