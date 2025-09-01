package app;

import java.awt.EventQueue;

import app.ui.AppWindow;

public class App {
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				AppWindow window = new AppWindow("My Lovely Tavern");
				window.pack();
				window.setResizable(false);
				window.setLocationRelativeTo(null);
				window.setVisible(true);
				
			} catch (Exception e) {
				e.printStackTrace();
				System.exit(1);
			}
		});
	}
}