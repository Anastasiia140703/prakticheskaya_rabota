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
	private BufferedImage scaledFloor;
	private BufferedImage table;
	
	private final int targetW;
	private final int targetH;

	public Scene(int w, int h) throws IOException {
		this.setLayout(null); // абсолютное позиционирование для ImageTile
		
		this.targetW = w;
		this.targetH = h;
		
		this.loadFloor();
		this.loadTable();
		
		// указываем предпочтительный размер панели — чтобы pack() подхватил
		this.setPreferredSize(new Dimension(this.targetW, this.targetH));
	}
	
	private void loadFloor() throws IOException {
		BufferedImage image = ImageIO.read(Scene.class.getResourceAsStream("/assets/tailset-floor-01.png"));
		this.scaledFloor = scaleImage(image, this.targetW, this.targetH);
	}
	
	private void loadTable() throws IOException {
		BufferedImage image = ImageIO.read(Scene.class.getResourceAsStream("/assets/tailset-table-02.png"));
		this.table = scaleImage(image, this.targetW, this.targetH);
	}
	
	private static BufferedImage scaleImage(BufferedImage image, int targetWidth, int targetHeight) {
		BufferedImage scaled = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);

		Graphics2D g2 = scaled.createGraphics();
		
		// качество масштабирования
		g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
		g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2.drawImage(image, 0, 0, targetWidth, targetHeight, null);
		g2.dispose();
		
		return scaled;
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (this.scaledFloor == null)
			return;

		g.drawImage(this.scaledFloor, 0, 0, this);
		g.drawImage(this.table, 0, 0, this);
	}
}
