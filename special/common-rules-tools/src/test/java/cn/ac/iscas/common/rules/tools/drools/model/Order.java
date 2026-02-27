package cn.ac.iscas.common.rules.tools.drools.model;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/11/8 8:55
 */
public class Order {
    private double amount;
    private double score;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}
