package app.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Основное окно приложения.
 */
public class AppWindow extends JFrame {
	private static final long serialVersionUID = 1L;

	public AppWindow(String title) {
		super(title);
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

		setPreferredSize(new Dimension(600, 600));
		pack();
		setLocationRelativeTo(null);

	}
}