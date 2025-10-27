package AutomaticationAndScene;

/**
 * 时间触发器具体实现
 */
public class TimeTrigger implements Trigger{
    /**触发时间*/
    private String timeExpr;
    /**触发星期*/
    private String activeDays;

    /**
     * 构造方法
     *
     * @param timeExpr 触发时间表达式，格式为"HH:MM"，表示24小时制的时间
     * @param activeDays 触发星期表达式，格式为"1,2,3"等数字组合，表示周一到周日(1-7)
     * @throws IllegalStateException 当timeExpr或activeDays为null或空字符串时抛出
     */
    public TimeTrigger(String timeExpr, String activeDays) {
        // 参数校验：时间和星期表达式都不能为空
        if(timeExpr == null || timeExpr.isEmpty() ||
                activeDays == null || activeDays.isEmpty()){
            throw new IllegalStateException("timeExpr and activeDays can not be null or empty");
        }
        // 初始化成员变量
        this.timeExpr = timeExpr;
        this.activeDays = activeDays;
    }

    /**
     * 获取触发时间表达式
     *
     * @return String 返回24小时制的时间表达式，格式为"HH:MM"
     */
    public String getTimeExpr() {
        return timeExpr;
    }
    /**
     * 获取触发星期表达式
     *
     * @return String 返回星期表达式字符串，格式为"1,2,3"等数字组合，表示周一到周日(1-7)
     */
    public String getActiveDays() {
        return activeDays;
    }

    /**
     * 设置触发时间表达式
     *
     * @param timeExpr 新的时间表达式，格式为"HH:MM"，表示24小时制的时间
     *                 如果参数为null或空字符串，则不进行任何操作
     */
    public void setTimeExpr(String timeExpr) {
        // 参数有效性检查：如果时间表达式为空则直接返回
        if(timeExpr == null || timeExpr.isEmpty()) return;
        // 更新触发时间表达式
        this.timeExpr = timeExpr;
    }
    /**
     * 设置触发星期表达式
     *
     * @param activeDays 新的星期表达式字符串，格式为"1,2,3"等数字组合，表示周一到周日(1-7)
     *                   如果参数为null或空字符串，则不进行任何操作
     */
    public void setActiveDays(String activeDays) {
        // 参数有效性检查：如果星期表达式为空则直接返回
        if(activeDays == null || activeDays.isEmpty()) return;
        // 更新触发星期表达式
        this.activeDays = activeDays;
    }

    /**
     * 执行时间触发器的评估逻辑
     * <p>
     * 当触发器条件满足时，执行相应的自动化场景操作。
     * 当前实现仅输出执行信息.
     * </p>
     *
     * @implNote 该方法实现了 Trigger 接口的抽象方法
     */
    @Override
    public void evaluate() {
        System.out.println("时间触发器执行自动化场景。");
    }
}
