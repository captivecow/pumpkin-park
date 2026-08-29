package io.github.captivecow.pumpkinpark.entity;

public interface Moveable extends Positionable {
	double getVelocityX();
	double getVelocityY();
	void setVelocity(int vx, int vy);
	void updatePosition(double deltaTime);
}
