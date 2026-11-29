package tus.ie;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class SeatAvailabilityTest {

	private SeatAvailability stadium;
	private File bookedFile;

	@BeforeEach
	void setUp() {

		bookedFile = new File("bookedSeats.txt");
		bookedFile.delete();

		stadium = new SeatAvailability();

	}

	@AfterEach
	void tearDown() {

		bookedFile.delete();

	}

	@Test
	void testAddSeat() {

		// Arrange
		String seat = "North-A-1";

		// Act
		stadium.addSeat(seat);

		// Assert
		assertEquals(1, stadium.getAvailableSeats().size());
		assertTrue(stadium.isSeatAvailable(seat));

	}

	@Test
	void testIsSeatAvailable() {

		// Arrange
		stadium.addSeat("North-A-1");

		// Act
		boolean result = stadium.isSeatAvailable("North-A-1");

		// Assert
		assertTrue(result);

	}

	@Test
	void testBookSeat() {

		// Arrange
		stadium.addSeat("North-A-1");

		// Act
		boolean result = stadium.bookSeat("North-A-1");

		// Assert
		assertTrue(result);
		assertFalse(stadium.isSeatAvailable("North-A-1"));

	}

	@Test
	void testCaanotBookUnavailableSeat() {

		// Arrange
		String seat = "North-A-1";

		// Act
		boolean result = stadium.bookSeat(seat);

		// Assert
		assertFalse(result);

	}

	@Test
	void testLoadSampleSeat() {

		// Arrange

		// Act
		stadium.loadSampleSeats();

		// Assert
		assertEquals(2080, stadium.getAvailableSeats().size());

	}

	@Test
	void testGetSeatsByStanb() {

		// Arrange
		stadium.addSeat("North-A-1");
		stadium.addSeat("North-A-2");
		stadium.addSeat("South-A-1");

		// Act
		int result = stadium.getSeatsByStand("North").size();

		// Assert
		assertEquals(2, result);

	}

}
