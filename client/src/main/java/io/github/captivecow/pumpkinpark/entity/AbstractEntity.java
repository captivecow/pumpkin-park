package io.github.captivecow.pumpkinpark.entity;

public abstract class AbstractEntity implements Moveable, Renderable {
	protected final int SPEED = 50;
	protected double x;
	protected double y;
	protected double vx;
	protected double vy;

	@Override
	public double getX() {
		return x;
	}

	@Override
	public double getY() {
		return y;
	}

	@Override
	public double getVelocityX() {
		return 0;
	}

	@Override
	public double getVelocityY() {
		return 0;
	}

	@Override
	public void setVelocity(int vx, int vy) {
		this.vx = vx;
		this.vy = vy;
	}
}
