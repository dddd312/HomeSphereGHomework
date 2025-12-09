package LogFormatterStrategy;

import UserAndHouseholdMange.Household;

import java.util.HashMap;
import java.util.Map;

public class LogFormatterStrategy {
    /**策略类型*/
    private RunningLogFormatter strategy = null;
    /**策略键值对*/
    private static final Map<String, RunningLogFormatter> STRATEGY_MAP = new HashMap<>();
    /**静态初始化块*/
    static{
        STRATEGY_MAP.put("1", new JsonRunningLogFormatter());
        STRATEGY_MAP.put("2", new HtmlRunningLogFormatter());
        STRATEGY_MAP.put("3", new XmlRunningLogFormatter());
        STRATEGY_MAP.put("4", new YamlRunningLogFormatter());
    }
    /**
     * 构造方法
     */
    public LogFormatterStrategy(){}
    public LogFormatterStrategy(RunningLogFormatter strategy){
        this.strategy = strategy;
    }
    /**
     * 设置日志格式化策略
     * <p>根据传入的类型参数从策略映射中选择对应的格式化策略</p>
     *
     * @param type 策略类型字符串，对应STRATEGY_MAP中的键值
     * @throws IllegalArgumentException 当传入的类型在策略映射中不存在时抛出
     */
    public void setStrategy(String type){
        // 检查传入的类型是否存在于策略映射中
        if(STRATEGY_MAP.get(type.trim()) == null){
            throw new IllegalArgumentException("无效策略选择！");
        }
        // 从策略映射中获取对应的策略并设置
        strategy = STRATEGY_MAP.get(type.trim());
    }
    /**
     * 执行当前设置的日志格式化策略
     * <p>调用当前策略的格式化方法处理家庭信息</p>
     *
     * @param household 需要格式化的家庭信息对象，包含家庭成员及相关数据
     * @return String 返回格式化后的日志字符串
     * @throws IllegalStateException 如果未设置任何策略时抛出
     */
    public String invokeStrategy(Household household){
        // 检查当前策略是否已设置
        if(strategy == null){
            throw new IllegalStateException("未选择策略！");
        }
        // 调用具体策略的格式化方法处理家庭信息
        return strategy.format(household);
    }

}
