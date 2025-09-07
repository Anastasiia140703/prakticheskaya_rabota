package app.scene;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.imageio.ImageIO;
import javax.swing.JComponent;

public class ImageTile extends JComponent {
	private static final long serialVersionUID = 1L;
	public BufferedImage image;
	public final BufferedImage original;

	private List<Integer> dimensions;

	public float scale = 1.0f;

	private Runnable onClick;

	public ImageTile(String path) throws IOException {
		this(ImageIO.read(ImageTile.class.getResourceAsStream(path)));
	}

	public ImageTile(BufferedImage tileSetImage) {
		this.original = tileSetImage;

		this.setOpaque(false);
		setSelection(0, 0, original.getWidth(), original.getHeight());
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(image, 0, 0, this);
	}

	public void update() {
	}

	public ImageTile setScale(float scale) {
		if (!Float.isFinite(scale) || scale <= 0f) {
			throw new IllegalArgumentException("scale must be finite and > 0");
		}

		this.scale = scale;

		image = getTile(dimensions.get(0), dimensions.get(1), dimensions.get(2), dimensions.get(3), scale);
		setPreferredSize(new Dimension(getWidth(), getHeight()));

		return this;
	}

	public ImageTile setSelection(int x, int y, int w, int h) {
		this.dimensions = new ArrayList<>(List.of(x, y, w, h));

		image = getTile(x, y, w, h, scale);
		setPreferredSize(new Dimension(getWidth(), getHeight()));

		return this;
	}

	protected BufferedImage getTile(int x, int y, int w, int h, float scale) {
		BufferedImage img = original.getSubimage(x, y, w, h);
		int targetW = Math.max(1, Math.round(img.getWidth() * scale));
		int targetH = Math.max(1, Math.round(img.getHeight() * scale));

		img = scaleImage(img, targetW, targetH);

		return img;
	}

	public int getWidth() {
		return (int) (this.image.getWidth());
	}

	public int getHeight() {
		return (int) (this.image.getHeight());
	}

	public Optional<BufferedImage> getImage() {
		return Optional.of(image);
	}

	public static BufferedImage scaleImage(BufferedImage image, int targetWidth, int targetHeight) {
		BufferedImage scaled = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);

		Graphics2D g2 = scaled.createGraphics();

		// качество масштабирования
		g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
		g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
		g2.drawImage(image, 0, 0, targetWidth, targetHeight, null);
		g2.dispose();

		return scaled;
	}
}
