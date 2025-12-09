package ParseAction;

import HomeSphereG.HomeSphereSystem;
import LogFormatterStrategy.RunningLogFormatter;

public class ParseStrategy {
    /**策略类型*/
    private ReadStrategy strategy = null;
    /**
     * 构造方法
     */
    public ParseStrategy(ReadStrategy strategy){
        this.strategy = strategy;
    }
    public void loadObject(String content, HomeSphereSystem hs){
        if(strategy == null){
            throw new IllegalStateException("未选择策略！");
        }
        strategy.loadObject(content,hs);
    }
}
