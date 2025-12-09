package MyTools;

import java.util.List;

public class IdGenerater {
    private  IdGenerater(){}
    /**
     * 生成一个新的ID，该ID比现有ID列表中的最大值大1
     * 如果列表为空，则返回1（0+1）
     *
     * @param nowIds 当前已有的ID列表
     * @return 新生成的ID值
     */
    public static int generateId(List<Integer> nowIds){
        // 将列表转换为IntStream，找出最大值，如果列表为空则返回0，最后加1作为新ID
        return nowIds.stream().mapToInt(Integer::intValue).max().orElse(0)+1;
    }
}
