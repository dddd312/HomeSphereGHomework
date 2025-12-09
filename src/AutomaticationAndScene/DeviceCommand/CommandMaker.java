package AutomaticationAndScene.DeviceCommand;

import java.util.HashMap;
import java.util.Map;

public class CommandMaker {
    /**指令类型*/
    private static Map<String,Command> commandTypeMap = new HashMap<>();
    /**静态初始化*/
    static{
        commandTypeMap.put("powerOn",new powerOn());
        commandTypeMap.put("powerOff",new powerOff());
        commandTypeMap.put("setTemperature",new setTemperature());
        commandTypeMap.put("setBrightness",new setBrightness());
        commandTypeMap.put("setColorTemp",new setColor());
        commandTypeMap.put("setLocked",new setLocked());
    }
    public static Command getCommand(String commandType){
        Command command =  commandTypeMap.get(commandType.trim());
        if (command == null){
            throw new IllegalArgumentException("命令不存在！");
        }
        return command.copy();
    }
}
