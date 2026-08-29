package io.github.captivecow.pumpkinpark.entity;

public interface Collideable {
	void checkVelocity();
	void checkBounds(int screenX, int screenY);
}
