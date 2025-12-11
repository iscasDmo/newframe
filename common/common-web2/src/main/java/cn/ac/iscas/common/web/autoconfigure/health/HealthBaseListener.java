package cn.ac.iscas.common.web.autoconfigure.health;


import cn.ac.iscas.common.web.util.SpringUtils;

/**
 *
 * @author zhuquanwen
 * @date 2021/1/10 15:46
 */
public class HealthBaseListener {
    protected volatile IHealthCheckHandler healthCheckHandler = null;

    public IHealthCheckHandler getHealthCheckHandler() {
        if (healthCheckHandler == null) {
            synchronized (LivenessStateListener.class) {
                if (healthCheckHandler == null) {
                    healthCheckHandler = SpringUtils.getApplicationContext().getBean(IHealthCheckHandler.class);
                }
            }
        }
        return healthCheckHandler;
    }
}
