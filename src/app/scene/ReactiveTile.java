package app.scene;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class ReactiveTile extends ImageTile {
	private static final long serialVersionUID = 1L;

	private Runnable onClick;

	public ReactiveTile(String path) throws IOException {
		super(path);
	}

	public ReactiveTile(BufferedImage tileSetImage) {
		super(tileSetImage);

		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (contains(e.getPoint())) {
					if (onClick != null)
						onClick.run();
				}
			}
		});
	}

	public void setOnClick(Runnable onClick) {
		this.onClick = onClick;
	}

	@Override
	public boolean contains(int x, int y) {
		if (x < 0 || y < 0 || x >= image.getWidth() || y >= image.getHeight())
			return false;
		int alpha = (image.getRGB(x, y) >> 24) & 0xFF;
		return alpha > 0;
	}
	
	@Override
	public ReactiveTile setScale(float scale) {
		super.setScale(scale);
		
		return this;
	}
	
	public ReactiveTile setSelection(int x, int y, int w, int h) {
		super.setSelection(x, y, w, h);
		
		return this;
	}
	
}
