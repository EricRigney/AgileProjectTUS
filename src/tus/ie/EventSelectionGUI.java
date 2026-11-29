package tus.ie;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class EventSelectionGUI extends JFrame {

	private JComboBox<String> eventComboBox;
	private JTextField dateField;
	private JButton calendarButton;
	private JButton searchButton;

	private Calendar selectedDate;
	private Calendar displayedMonth;

	private JPopupMenu calendarPopup;
	private JPanel calendarPanel;

	private String loggedInUser;

	private SeatAvailability seatAvailability;

	private final Color NAVY = new Color(18, 32, 58);
	private final Color BLUE = new Color(45, 105, 230);
	private final Color LIGHT = new Color(245, 247, 252);
	private final Color GREY = new Color(105, 116, 135);
	private final Color HOVER_BLUE = new Color(220, 235, 255);

	public EventSelectionGUI(String loggedInUser) {
		
		this.loggedInUser = loggedInUser;

		setTitle("EventPass -Find Tickets");
		setSize(600, 800);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		// Default Date
		selectedDate = Calendar.getInstance();

		while (!isWeekend(selectedDate)) {
			selectedDate.add(Calendar.DAY_OF_MONTH, 1);
		}

		displayedMonth = (Calendar) selectedDate.clone();

		// Event Panel
		JPanel eventPanel = new JPanel(new BorderLayout());
		eventPanel.setBackground(LIGHT);

		// Event Header
		JPanel event = new JPanel();
		event.setLayout(new BoxLayout(event, BoxLayout.Y_AXIS));
		event.setBackground(NAVY);
		event.setBorder(new EmptyBorder(30, 20, 30, 20));

		JLabel logo = new JLabel("EVENT PASS");
		logo.setFont(new Font("SansSerif", Font.BOLD, 30));
		logo.setForeground(Color.WHITE);
		logo.setAlignmentX(Component.CENTER_ALIGNMENT);

		JLabel subtitle = new JLabel("Find Your Next Event");
		subtitle.setFont(new Font("SanSerif", Font.PLAIN, 14));
		subtitle.setForeground(new Color(195, 207, 225));
		subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

		event.add(logo);
		event.add(Box.createVerticalStrut(10));
		event.add(subtitle);

		// Selection Card
		JPanel selectionCard = new JPanel();
		selectionCard.setLayout(new BoxLayout(selectionCard, BoxLayout.Y_AXIS));
		selectionCard.setBackground(Color.WHITE);
		selectionCard.setBorder(new EmptyBorder(30, 40, 30, 40));

		JLabel selection = new JLabel("Search for Tickets");
		selection.setFont(new Font("SanSerif", Font.BOLD, 24));
		selection.setForeground(NAVY);
		selection.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel description = new JLabel(" Select an event and date to get started.");
		description.setFont(new Font("SanSerif", Font.PLAIN, 13));
		description.setForeground(GREY);
		description.setAlignmentX(Component.LEFT_ALIGNMENT);

		// Event Label
		JLabel eventLabel = new JLabel("Select Event");
		styleLabel(eventLabel);

		// Event Dropdown Option
		String[] events = { " Barcelona vs Real Madrid - La Liga", "Ireland vs England - Six Nations",
				"All Ireland Hurling Final", " Coldplay - Concert", "Taylor Swift - Concert" };

		eventComboBox = new JComboBox<>(events);
		eventComboBox.setFont(new Font("SansSerif", Font.PLAIN, 14));
		eventComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		eventComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);

		// Date Label
		JLabel dateLabel = new JLabel("Select Date");
		styleLabel(dateLabel);

		// Date Selection Panel
		JPanel dateSelectionPanel = new JPanel(new BorderLayout(8, 0));
		dateSelectionPanel.setBackground(Color.WHITE);
		dateSelectionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
		dateSelectionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

		// Date Field
		dateField = new JTextField();
		dateField.setEditable(false);
		dateField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		dateField.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(210, 218, 230)),
				new EmptyBorder(8, 10, 8, 10)));
		updateDateField();

		// Calendar Button
		calendarButton = new JButton("📅"); // Inserted Symbol of Calendar from Windows
		calendarButton.setFont(new Font("SanSerif", Font.PLAIN, 18));
		calendarButton.setPreferredSize(new Dimension(48, 40));
		calendarButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		calendarButton.setToolTipText("Open Calendar");

		dateSelectionPanel.add(dateField, BorderLayout.CENTER);
		dateSelectionPanel.add(calendarButton, BorderLayout.EAST);

		// Date spinner
		// SpinnerDateModel dateModel = new SpinnerDateModel(new Date(), null, null,
		// java.util.Calendar.DAY_OF_MONTH);

		// dateSpinner = new JSpinner(dateModel);
		// dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "dd/MM/yyyy"));
		// dateSpinner.setFont(new Font("SansSerif", Font.PLAIN, 14));
		// dateSpinner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		// dateSpinner.setAlignmentX(Component.LEFT_ALIGNMENT);

		// Search Button
		searchButton = new JButton("Search Available Seats");
		searchButton.setFont(new Font("SanSerif", Font.BOLD, 15));
		searchButton.setBackground(Color.WHITE);
		searchButton.setForeground(BLUE);
		searchButton.setFocusPainted(false);
		searchButton.setBorderPainted(false);
		searchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		searchButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		searchButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

		// Seat Availability
		seatAvailability = new SeatAvailability();
		seatAvailability.loadSampleSeats();

		// Add Components
		selectionCard.add(selection);
		selectionCard.add(Box.createVerticalStrut(8));
		selectionCard.add(description);
		selectionCard.add(Box.createVerticalStrut(10));

		selectionCard.add(eventLabel);
		selectionCard.add(Box.createVerticalStrut(8));
		selectionCard.add(eventComboBox);
		selectionCard.add(Box.createVerticalStrut(20));

		selectionCard.add(dateLabel);
		selectionCard.add(Box.createVerticalStrut(8));
		selectionCard.add(dateSelectionPanel);
		selectionCard.add(Box.createVerticalStrut(30));

		selectionCard.add(searchButton);
		
		// My Tickets Button
		JButton myTicketsButton = new JButton("My Tickets");
		myTicketsButton.setFont(new Font("SanSerif", Font.BOLD, 15));
		myTicketsButton.setBackground(NAVY);
		myTicketsButton.setForeground(Color.WHITE);
		myTicketsButton.setFocusPainted(false);
		myTicketsButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		myTicketsButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		myTicketsButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
		
		selectionCard.add(Box.createVerticalStrut(15));
		selectionCard.add(myTicketsButton);
		
		myTicketsButton.addActionListener(e -> {
			MyTicketsGUI ticketsWindow = new MyTicketsGUI(loggedInUser);
			ticketsWindow.setExtendedState(JFrame.MAXIMIZED_BOTH);
			ticketsWindow.setVisible(true);
		});
		
		// Resale MarketPlace Button
		JButton resaleButton = new JButton("Resale Marketplace");
		resaleButton.setFont(new Font("SanSerif", Font.BOLD, 15));	
		resaleButton.setBackground(BLUE);
		resaleButton.setForeground(Color.WHITE);
		resaleButton.setFocusPainted(false);
		resaleButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		resaleButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		resaleButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
		
		selectionCard.add(Box.createVerticalStrut(10));
		selectionCard.add(resaleButton);
		
		resaleButton.addActionListener(e -> {
			ResaleMarketPlace marketplaceWindow = new ResaleMarketPlace(loggedInUser);
			marketplaceWindow.setExtendedState(JFrame.MAXIMIZED_BOTH);
			marketplaceWindow.setVisible(true);
		});
		
		// Logout Button
		JButton logoutButton = new JButton("Logout");
		logoutButton.setFont(new Font("SanSerif", Font.BOLD, 15));	
		logoutButton.setBackground(new Color(200,45,55));
		logoutButton.setForeground(Color.WHITE);
		logoutButton.setFocusPainted(false);
		logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
		logoutButton.setAlignmentX(Component.LEFT_ALIGNMENT);
		logoutButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
		
		selectionCard.add(Box.createVerticalStrut(10));
		selectionCard.add(logoutButton);
		
		// Logout Action
		logoutButton.addActionListener(e -> {
			
			int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Confirm Logot",
					JOptionPane.YES_NO_OPTION);
		
		if (confirm == JOptionPane.YES_OPTION) {
			
			// Close other open EventPass Windows
			for (Window window : Window.getWindows()) {
				if (window != this) {
					window.dispose();
				}
			}
			
			dispose();
			
			LoginSystem loginWindow = new LoginSystem();
			loginWindow.setExtendedState(JFrame.MAXIMIZED_BOTH);
					loginWindow.setVisible(true);
		}
		});
		
		
		// Card Container
		JPanel cardContainer = new JPanel(new BorderLayout());
		cardContainer.setBackground(LIGHT);
		cardContainer.setBorder(new EmptyBorder(20, 40, 40, 40));
		cardContainer.add(selectionCard, BorderLayout.CENTER);

		eventPanel.add(event, BorderLayout.NORTH);
		eventPanel.add(cardContainer, BorderLayout.CENTER);

		add(eventPanel);

		// Create Calendar
		createCalendarPopup();

		// Button Action
		calendarButton.addActionListener(e -> calendarPopup.show(calendarButton, 0, calendarButton.getHeight()));
		searchButton.addActionListener(e -> searchEvent());

	}

	// Create Calendar Popup
	private void createCalendarPopup() {

		calendarPopup = new JPopupMenu();
		calendarPopup.setBorder(BorderFactory.createLineBorder(new Color(210, 218, 230)));

		calendarPanel = new JPanel(new BorderLayout(5, 5));
		calendarPanel.setBackground(Color.WHITE);
		calendarPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
		calendarPanel.setPreferredSize(new Dimension(300, 280));

		calendarPopup.add(calendarPanel);

		updateCalendar();

	}

	// Update Calendar Display
	private void updateCalendar() {

		calendarPanel.removeAll();

		// Calendar Header
		JPanel monthHeader = new JPanel(new BorderLayout());
		monthHeader.setBackground(Color.WHITE);

		JButton previousButton = new JButton("<");
		JButton nextButton = new JButton(">");

		JLabel monthLabel = new JLabel(new SimpleDateFormat("MMMM yyyy").format(displayedMonth.getTime()),
				SwingConstants.CENTER);

		monthLabel.setFont(new Font("SanSerif", Font.BOLD, 16));
		monthLabel.setForeground(NAVY);

		previousButton.setFocusPainted(false);
		nextButton.setFocusPainted(false);

		monthHeader.add(previousButton, BorderLayout.WEST);
		monthHeader.add(monthLabel, BorderLayout.CENTER);
		monthHeader.add(nextButton, BorderLayout.EAST);

		previousButton.addActionListener(e -> {
			displayedMonth.add(Calendar.MONTH, -1);
			updateCalendar();
		});

		nextButton.addActionListener(e -> {
			displayedMonth.add(Calendar.MONTH, 1);
			updateCalendar();
		});

		calendarPanel.add(monthHeader, BorderLayout.NORTH);

		// Calendar Grid
		JPanel grid = new JPanel(new GridLayout(0, 7, 4, 4));
		grid.setBackground(Color.WHITE);

		String[] days = { "Mon", "Tues", "Wed", "Thurs", "Fri", "Sat", "Sun" };

		for (String day : days) {
			JLabel dayLabel = new JLabel(day, SwingConstants.CENTER);
			dayLabel.setFont(new Font("SanSerif", Font.BOLD, 11));
			dayLabel.setForeground(GREY);
			grid.add(dayLabel);
		}
		Calendar month = (Calendar) displayedMonth.clone();
		month.set(Calendar.DAY_OF_MONTH, 1);

		// Convert Sunday-first Calendar format into Monday-first grid
		int firstDay = month.get(Calendar.DAY_OF_WEEK);
		int offset = (firstDay == Calendar.SUNDAY) ? 6 : firstDay - Calendar.MONDAY;

		for (int i = 0; i < offset; i++) {
			grid.add(new JLabel(""));
		}

		int daysInMonth = month.getActualMaximum(Calendar.DAY_OF_MONTH);

		for (int day = 1; day <= daysInMonth; day++) {

			Calendar date = (Calendar) month.clone();
			date.set(Calendar.DAY_OF_MONTH, day);

			JButton dayButton = new JButton(String.valueOf(day));

			dayButton.setFocusPainted(false);
			dayButton.setMargin(new Insets(2, 2, 2, 2));

			boolean weekend = isWeekend(date);

			Calendar today = Calendar.getInstance();
			today.set(Calendar.HOUR_OF_DAY, 0);
			today.set(Calendar.MINUTE, 0);
			today.set(Calendar.SECOND, 0);
			today.set(Calendar.MILLISECOND, 0);

			Calendar checkDate = (Calendar) date.clone();
			checkDate = (Calendar) date.clone();
			checkDate.set(Calendar.HOUR_OF_DAY, 0);
			checkDate.set(Calendar.MINUTE, 0);
			checkDate.set(Calendar.SECOND, 0);
			checkDate.set(Calendar.MILLISECOND, 0);

			boolean isPastDate = date.before(today);

			if (weekend && !isPastDate) {
				dayButton.setEnabled(true);
				dayButton.setBackground(new Color(230, 240, 255));
				dayButton.setForeground(BLUE);
				dayButton.setToolTipText("Weekend date available for search");

				// Highlight Selected Date
				if (sameDate(date, selectedDate)) {
					dayButton.setBackground(BLUE);
					dayButton.setForeground(Color.WHITE);
				}

				// Hover Effect
				dayButton.addMouseListener(new MouseAdapter() {

					public void mouseEntered(MouseEvent e) {
						if (dayButton.isEnabled()) {
							dayButton.setBackground(HOVER_BLUE);
						}
					}

					public void mouseExited(MouseEvent e) {
						if (sameDate(date, selectedDate)) {
							dayButton.setBackground(BLUE);
							dayButton.setForeground(Color.WHITE);
						} else {
							dayButton.setBackground(new Color(230, 240, 255));
							dayButton.setForeground(BLUE);
						}
					}
				});

				// Select Date
				dayButton.addActionListener(e -> {
					selectedDate = (Calendar) date.clone();

					updateDateField();
					calendarPopup.setVisible(false);
				});
			} else {

				// Weekdays cannot be Selected
				dayButton.setEnabled(false);
				dayButton.setBackground(new Color(245, 245, 245));
				dayButton.setForeground(new Color(180, 180, 180));
			}
			grid.add(dayButton);
		}

		calendarPanel.add(grid, BorderLayout.CENTER);

		calendarPanel.revalidate();
		calendarPanel.repaint();
	}

	// Style Label
	private void styleLabel(JLabel style) {
		style.setFont(new Font("SansSerif", Font.BOLD, 13));
		style.setForeground(NAVY);
		style.setAlignmentX(Component.LEFT_ALIGNMENT);
	}

	// Update Date Field
	private void updateDateField() {

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		dateField.setText(dateFormat.format(selectedDate.getTime()));
	}

	// Check Weekend
	private boolean isWeekend(Calendar date) {

		int day = date.get(Calendar.DAY_OF_WEEK);
		return day == Calendar.SATURDAY || day == Calendar.SUNDAY;
	}

	// Compare Dates
	private boolean sameDate(Calendar date1, Calendar date2) {

		return date1.get(Calendar.YEAR) == date2.get(Calendar.YEAR)
				&& date1.get(Calendar.MONTH) == date2.get(Calendar.MONTH)
				&& date1.get(Calendar.DAY_OF_MONTH) == date2.get(Calendar.DAY_OF_MONTH);
	}

	// Date Validation
	private boolean isWeekend(Date date) {
		java.util.Calendar calendar = java.util.Calendar.getInstance();
		calendar.setTime(date);

		int day = calendar.get(java.util.Calendar.DAY_OF_WEEK);

		return day == java.util.Calendar.SATURDAY || day == java.util.Calendar.SUNDAY;
	}

	// Search Event
	private void searchEvent() {

		String selectedEvent = (String) eventComboBox.getSelectedItem();

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		String formattedDate = dateFormat.format(selectedDate.getTime());

		// ArrayList<String> availableSeats = seatAvailability.getAvailableSeats();

		SeatSelectionGUI seatWindow = new SeatSelectionGUI(selectedEvent, formattedDate, seatAvailability,
				loggedInUser);
		
		seatWindow.setVisible(true);
	}
}
