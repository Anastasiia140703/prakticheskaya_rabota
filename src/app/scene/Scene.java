package app.scene;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;


/**
 * Сцена: загружает тайлсет и управляет ImageTile-ами на панели.
 */
public class Scene extends JPanel {
	private static final long serialVersionUID = 1L;
	private final BufferedImage scaledFloor;

	public Scene(int targetW, int targetH) throws IOException {
		this.setLayout(null); // абсолютное позиционирование для ImageTile

		BufferedImage floor = ImageIO.read(Scene.class.getResourceAsStream("/assets/tailset-floor-01.png"));

		// создаём кэшированную уменьшённую копию		
		scaledFloor = new BufferedImage(targetW, targetH, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = scaledFloor.createGraphics();
		
		// качество масштабирования
		g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
		g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2.drawImage(floor, 0, 0, targetW, targetH, null);
		g2.dispose();

		// указываем предпочтительный размер панели — чтобы pack() подхватил
		setPreferredSize(new Dimension(targetW, targetH));
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (scaledFloor == null)
			return;

		g.drawImage(scaledFloor, 0, 0, this);
	}
}
