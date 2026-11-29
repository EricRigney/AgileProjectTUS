package tus.ie;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class TicketManagerTest {

	private TicketManager manager;
	private File testFile;

	@BeforeEach
	void setUp() {

		testFile = new File("testTickets.txt");
		testFile.delete();

		manager = new TicketManager("testTickets.txt");
	}

	@AfterEach
	void tearDown() {
		testFile.delete();
	}

	@Test
	void testAddTicket() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				false);

		// Act
		manager.addTicket(ticket);

		// Assert
		assertEquals(1, manager.getUserTickets("user1").size());
	}

	@Test
	void testGetUserTickets() {

		// Arrange
		ResaleTicket ticket1 = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				false);

		ResaleTicket ticket2 = new ResaleTicket("Taylor Swift", "30/11/2026", "East-A-5", 100.00, "user2", false);

		manager.addTicket(ticket1);
		manager.addTicket(ticket2);

		// Act
		int result = manager.getUserTickets("user1").size();

		// Assert
		assertEquals(1, result);
	}

	@Test
	void testGetResaleTickets() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				true);

		manager.addTicket(ticket);

		// Act
		int result = manager.getResaleTickets().size();

		// Assert
		assertEquals(1, result);
	}

	@Test
	void testListTicket() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				false);

		manager.addTicket(ticket);

		// Act
		boolean result = manager.listTicket(ticket.getTicketID(), "user1", 50.00);

		// Assert
		assertTrue(result);
		assertTrue(ticket.getAvailableForResale());
	}

	@Test
	void testPurchaseTicket() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				true);

		manager.addTicket(ticket);

		// Act
		boolean result = manager.purchaseTicket(ticket.getTicketID(), "user2");

		// Assert
		assertTrue(result);
		assertEquals("user2", ticket.getOwnerUsername());
		assertFalse(ticket.getAvailableForResale());
	}

	@Test
	void testCannotPurchaseUnlistedTicket() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				false);

		manager.addTicket(ticket);

		// Act
		boolean result = manager.purchaseTicket(ticket.getTicketID(), "user2");

		// Assert
		assertFalse(result);
		assertEquals("user1", ticket.getOwnerUsername());
		assertFalse(ticket.getAvailableForResale());

	}

	@Test
	void testTicketIsSavedandLoaded() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				true);

		manager.addTicket(ticket);

		// Act
		TicketManager newManager = new TicketManager("testTickets.txt");

		// Assert
		assertEquals(1, newManager.getUserTickets("user1").size());
		assertTrue(newManager.getUserTickets("user1").get(0).getAvailableForResale());
	}
}
