package hu.cubix.hr.jozef.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "hr")
@Component
public class HrConfigurationProperties {

    private double limit1;
    private int limit2;
    private int limit3;
    private int payRaisePercent1;
    private int payRaisePercent2;
    private int payRaisePercent3;

    public double getLimit1() {
        return limit1;
    }

    public void setLimit1(double limit1) {
        this.limit1 = limit1;
    }

    public int getLimit2() {
        return limit2;
    }

    public void setLimit2(int limit2) {
        this.limit2 = limit2;
    }

    public int getLimit3() {
        return limit3;
    }

    public void setLimit3(int limit3) {
        this.limit3 = limit3;
    }

    public int getPayRaisePercent1() {
        return payRaisePercent1;
    }

    public void setPayRaisePercent1(int payRaisePercent1) {
        this.payRaisePercent1 = payRaisePercent1;
    }

    public int getPayRaisePercent2() {
        return payRaisePercent2;
    }

    public void setPayRaisePercent2(int payRaisePercent2) {
        this.payRaisePercent2 = payRaisePercent2;
    }

    public int getPayRaisePercent3() {
        return payRaisePercent3;
    }

    public void setPayRaisePercent3(int payRaisePercent3) {
        this.payRaisePercent3 = payRaisePercent3;
    }
}
