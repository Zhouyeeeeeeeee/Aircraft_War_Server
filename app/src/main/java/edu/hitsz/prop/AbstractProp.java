package edu.hitsz.prop;

import edu.hitsz.activity.MainActivity;
import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.basic.AbstractFlyingObject;

/**
 * 所有道具的抽象父类
 *
 * @author hitsz
 */

public abstract class AbstractProp extends AbstractFlyingObject {

    public AbstractProp(int locationX, int locationY, double speedX, double speedY){
        super(locationX, locationY, speedX, speedY);

        if (this.speedX == 0) {
            // 基础速度值:2 到 12 之间
            double randomSpeed = Math.random() * 10 + 2; 
            this.speedX = Math.random() < 0.5 ? randomSpeed : -randomSpeed;
        }
    }

    @Override
    public void forward() {
        super.forward();

        // 判定 y 轴出界
        if (speedY > 0 && locationY >= MainActivity.WINDOW_HEIGHT ) {
            // 向下飞行出界
            vanish();
        } else if (locationY <= 0){
            // 向上飞行出界
            vanish();
        }
    }

    public abstract void effect(AbstractAircraft aircraft);

}
