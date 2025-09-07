package app.scene;

import java.util.List;

public class ClickMover implements Runnable {
	private ReactiveTile tile;
	private List<Point> points;
	private int idx = 0;

	public ClickMover(ReactiveTile tile, List<Point> points) {
		this.tile = tile;
		this.points = points;
		System.out.println(this.points);
	}

	@Override
	public void run() {
		if (points.isEmpty())
			return;

		// получить следующую точку
		Point p = getCurrentPoint();

		// переместить тайл
		tile.setBounds(p.x, p.y, tile.getWidth(), tile.getHeight());
		tile.getParent().revalidate();
		tile.getParent().repaint();

		// переключиться на следующий индекс (с циклом)
		idx = (idx + 1) % points.size();
	}
	
	public Point getCurrentPoint() {
		return points.get(idx);
	}
}
