package app.scene;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

/**
 * Сцена: загружает тайлсет и управляет ImageTile-ами на панели.
 */
public class Scene extends JPanel {
	private static final long serialVersionUID = 1L;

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

		ReactiveTile cup = new ReactiveTile(assets.get("dishes")).setSelection(669, 495, 984 - 669, 780 - 495)
				.setScale(.2f);
		cup.setBounds(120, 80, cup.getWidth(), cup.getHeight());
		ClickMover cupMover = new ClickMover(cup,
				List.of(new Point(270, 150, 0), new Point(450, 90, 0), new Point(270, 30, 3), new Point(120, 80, 3)));
		cup.setOnClick(() -> {
			Point p = cupMover.getCurrentPoint();
			System.out.printf("Moving cup to point %s\n", p);

			cupMover.run();
			setComponentZOrder(cup, p.z);
		});

		ReactiveTile plate = new ReactiveTile(assets.get("dishes")).setSelection(135, 580, 560 - 135, 780 - 580)
				.setScale(.23f);
		plate.setBounds(190, 70, plate.getWidth(), plate.getHeight());
		ClickMover plateMover = new ClickMover(plate, 
				List.of(new Point(175, 130, 0, .3f), 
						new Point(295, 125, 2, .33f),
						new Point(310, 70, 3, .3f),
						new Point(190, 70, 2, .23f)
				));
		plate.setOnClick(() -> {
			Point p = plateMover.getCurrentPoint();
			System.out.printf("Moving plate to point %s\n", p);

			plate.setScale(p.scale);
			plateMover.run();
			setComponentZOrder(plate, p.z);
		});

		sceneEntities.put("floor", floor);
		sceneEntities.put("table", table);
		sceneEntities.put("candle", candle);
		sceneEntities.put("flame", flame);
		sceneEntities.put("cup", cup);

		add(cup);
		add(flame);
		add(candle);
		add(plate);
		add(table);
		add(floor);
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
	}
}
