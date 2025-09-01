package app;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import app.scene.Scene;
import app.ui.AppWindow;

public class App {
	private static int windowWidth = 600;
	private static int windowHeight = 600;
	
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Scene scene = new Scene(windowWidth, windowHeight);
				AppWindow window = new AppWindow("My Lovely Tavern", windowWidth, windowHeight);
				
				window.add(scene, BorderLayout.CENTER);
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