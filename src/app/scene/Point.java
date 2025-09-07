package app.scene;

public class Point {
	public final int x, y, z;
	public final float scale;

	public Point(int x, int y, int z) {
		this(x, y, z, 1f);
	}
	public Point(int x, int y, int z, float scale) {
		this.x = x;
		this.y = y;
		this.z = z;
		this.scale = scale;
	}
	
	public String toString() {
	    return "(" + x + ", " + y + ", " + z + ")";
	}
}