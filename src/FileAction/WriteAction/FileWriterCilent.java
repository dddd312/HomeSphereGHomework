package FileAction.WriteAction;

import java.util.HashMap;
import java.util.Map;

public class FileWriterCilent {
    /**写入策略*/
    private static Map<String, MyFileWriter> fileWriterMap = new HashMap<>();
    static{
        fileWriterMap.put("2", new htmlFileWriter());
        fileWriterMap.put("1", new jsonFileWriter());
        fileWriterMap.put("3", new xmlFileWriter());
        fileWriterMap.put("4", new yamlFileWriter());
    }
    /**
     * 获取写入策略
     */
    public static MyFileWriter getFileWriter(String type){
        MyFileWriter newWriter =  fileWriterMap.get(type.trim());
        if(newWriter == null){
            throw new IllegalArgumentException("无效的策略类型！");
        }
        return  newWriter;
    }
}
