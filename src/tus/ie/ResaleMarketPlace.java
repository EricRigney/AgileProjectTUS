package tus.ie;

import javax.swing.*;
import java.awt.*;

public class ResaleMarketPlace extends JFrame {
	
	private String loggedInUser;
	private TicketManager ticketManger;
	
	public ResaleMarketPlace(String loggedInUser) {
		
		this.loggedInUser = loggedInUser;
		this.ticketManager = new TicketManager();
	}

}
