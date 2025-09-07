package app.scene;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Dictionary;
import java.util.Hashtable;

/**
 * Сцена: загружает тайлсет и управляет ImageTile-ами на панели.
 */
public class Scene extends JPanel {
	private static final long serialVersionUID = 1L;
	private BufferedImage scaledFloor;
	private BufferedImage table;

	private final int targetW;
	private final int targetH;

	private Dictionary<String, BufferedImage> assets = new Hashtable<>();
	private Dictionary<String, ImageTile> sceneEntities = new Hashtable<>();

	public Scene(int w, int h) throws IOException {
		this.setLayout(null); // абсолютное позиционирование для ImageTile

		this.targetW = w;
		this.targetH = h;

		prepareAssets();
		this.loadScene();

		// указываем предпочтительный размер панели — чтобы pack() подхватил
		this.setPreferredSize(new Dimension(this.targetW, this.targetH));
	}

	private void prepareAssets() throws IOException {
		assets.put("floor", ImageIO.read(Scene.class.getResourceAsStream("/assets/tailset-floor-01.png")));
		assets.put("table", ImageIO.read(Scene.class.getResourceAsStream("/assets/tailset-table-02.png")));
		assets.put("dishes", ImageIO.read(Scene.class.getResourceAsStream("/assets/tailset-dishes-01.png")));
	}

	private void loadScene() throws IOException {
		ImageTile floor = new ImageTile(ImageTile.scaleImage(assets.get("floor"), targetW, targetH));
		floor.setBounds(0, 0, targetW, targetH);

		ImageTile table = new ImageTile(ImageTile.scaleImage(assets.get("table"), targetW, targetH));
		table.setBounds(0, 0, targetW, targetH);

		ImageTile candle = new ImageTile(assets.get("dishes")).setSelection(70, 240, 230 - 70, 555 - 240).setScale(.3f);
		candle.setBounds(this.targetW / 2 - candle.getWidth() / 2, this.targetH / 2 - candle.getHeight() / 2 - 190,
				candle.getWidth(), candle.getHeight());
		
		AnimatedTile flame = new AnimatedTile(assets.get("dishes")).setScale(.3f);
		flame.addFrame(265, 60, 355 - 265, 230 - 60);
		flame.addFrame(513, 60, 594 - 513, 230 - 60);
		flame.addFrame(388, 279, 478 - 388, 444 - 279);
		flame.addFrame(255, 279, 355 - 255, 444 - 279);
		flame.addFrame(875, 60, 952 - 875, 230 - 60);
		flame.addFrame(255, 279, 355 - 255, 444 - 279);
		flame.setBounds(targetW / 2 - flame.getWidth() / 2, targetH / 2 - flame.getHeight() / 2 - 244, flame.getWidth(),
				flame.getHeight());


		sceneEntities.put("floor", floor);
		sceneEntities.put("table", table);
		sceneEntities.put("candle", candle);
		sceneEntities.put("flame", flame);

		add(flame);
		add(candle);
		add(table);
		add(floor);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
	}
}
