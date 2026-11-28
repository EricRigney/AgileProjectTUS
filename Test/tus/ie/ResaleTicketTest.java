package tus.ie;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ResaleTicketTest {

	@Test
	void testListTicketAtOrginalPrice() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				false);

		// Act
		ticket.listForResale(50.00);

		// Assert
		assertTrue(ticket.getAvailableForResale());

	}

	@Test
	void testCannotListTicketAtDifferentPrice() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				false);

		// Act and Assert
		assertThrows(IllegalArgumentException.class, () -> {
			ticket.listForResale(70.00);
		});

		assertFalse(ticket.getAvailableForResale());
	}
	
	@Test
	void testAnotherUserCanPurchaseTicket() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				true);

		// Act
		boolean result = ticket.purchaseResaleTicket("user2");

		// Assert
		assertTrue(result);
		assertEquals("user2", ticket.getOwnerUsername());
		assertFalse(ticket.getAvailableForResale());
		
	}
	
	@Test
	void testOwnerCannotPurchaseOwnTicket() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				true);

		// Act
		boolean result = ticket.purchaseResaleTicket("user1");

		// Assert
		assertFalse(result);
		assertEquals("user1", ticket.getOwnerUsername());
		assertTrue(ticket.getAvailableForResale());
		
	}
	
	@Test
	void testCannotPurchaseUnListedTicket() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				false);

		// Act
		boolean result = ticket.purchaseResaleTicket("user2");

		// Assert
		assertFalse(result);
		assertEquals("user1", ticket.getOwnerUsername());
		assertFalse(ticket.getAvailableForResale());

	}
	
	@Test
	void testTicketCannotBePurchasedTwice() {

		// Arrange
		ResaleTicket ticket = new ResaleTicket("Barcelona vs Real Madrid", "29/11/2026", "North-A-18", 50.00, "user1",
				true);

		// Act
		ticket.purchaseResaleTicket("user2");
		boolean secondPurchase = ticket.purchaseResaleTicket("user3");

		// Assert
		assertFalse(secondPurchase);
		assertEquals("user2", ticket.getOwnerUsername());		
	}

}
