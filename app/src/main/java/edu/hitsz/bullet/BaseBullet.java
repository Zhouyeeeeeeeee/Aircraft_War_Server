package edu.hitsz.bullet;

import edu.hitsz.activity.MainActivity;
import edu.hitsz.basic.AbstractFlyingObject;

/**
 * 子弹类
 *
 * @author hitsz
 */
public class BaseBullet extends AbstractFlyingObject {

    private int power = 10;

    public BaseBullet(int locationX, int locationY, double speedX, double speedY, int power) {
        super(locationX, locationY, speedX, speedY);
        this.power = power;
    }

    @Override
    public void forward() {
        super.forward();

        // 判定 x 轴出界
        if (locationX <= 0 || locationX >= MainActivity.WINDOW_WIDTH) {
            vanish();
        }
        // 判定 y 轴出界
        if (locationY <= 0 || locationY >= MainActivity.WINDOW_HEIGHT) {
            vanish();
        }
    }

    public int getPower() {
        return power;
    }
}
