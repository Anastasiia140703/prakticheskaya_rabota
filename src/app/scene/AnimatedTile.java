package app.scene;

import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AnimatedTile extends ImageTile {
	private static final long serialVersionUID = 1L;
	private List<List<Integer>> dimensions;
	private List<BufferedImage> frames;
	private int currentFrame = 0;

	public AnimatedTile(BufferedImage tileSetImage) {
		super(tileSetImage);

		dimensions = new ArrayList<>();
		frames = new ArrayList<>();
		new javax.swing.Timer(110, e -> {
			update();
		}).start();
	}

	public void update() {
		if (!this.frames.isEmpty()) {
			if (currentFrame >= frames.size() - 1) {
				currentFrame = 0;
			} else {
				currentFrame++;
			}
		}
		repaint();
	}

	public void addFrame(int x, int y, int w, int h) {
		dimensions.add(new ArrayList<>(List.of(x, y, w, h)));

		frames.add(getTile(x, y, w, h, scale));
	};

	@Override
	public AnimatedTile setScale(float scale) {
		if (!Float.isFinite(scale) || scale <= 0f) {
			throw new IllegalArgumentException("scale must be finite and > 0");
		}

		this.scale = scale;

		if (this.frames.isEmpty()) {
			return this;
		}

		if (Math.abs(this.scale - 1.0f) > 1e-2f) {
			this.frames.clear();

			for (List<Integer> dim : dimensions) {
				frames.add(getTile(dim.get(0), dim.get(1), dim.get(2), dim.get(3), scale));
			}
		}

		image = frames.get(currentFrame);

		revalidate();
		repaint();

		return this;
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.drawImage(frames.get(currentFrame), 0, 0, this);
	}

	@Override
	public int getWidth() {
		try {
			return (int) (frames.get(currentFrame).getWidth());
		} catch (Exception e) {
			return super.getWidth();
		}
	}

	@Override
	public int getHeight() {
		try {
			return (int) (frames.get(currentFrame).getHeight());
		} catch (Exception e) {
			return super.getHeight();
		}
	}

	@Override
	public Optional<BufferedImage> getImage() {
		if (!frames.isEmpty()) {
			return Optional.of(frames.get(currentFrame));
		}
		return Optional.empty();
	}
}
