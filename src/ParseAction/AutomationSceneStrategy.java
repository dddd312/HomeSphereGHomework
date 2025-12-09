package ParseAction;

import AutomaticationAndScene.AutomationScene;
import AutomaticationAndScene.DeviceCommand.Command;
import AutomaticationAndScene.DeviceCommand.CommandMaker;
import AutomaticationAndScene.DeviceStatusTrigger;
import AutomaticationAndScene.TimeTrigger;
import AutomaticationAndScene.Trigger;
import DeviceMange.Device;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;

import java.util.LinkedList;
import java.util.List;

public class AutomationSceneStrategy implements ReadStrategy{
    @Override
    public void loadObject(String content, HomeSphereG.HomeSphereSystem hs) {
        //去除不必要的
        content = content.trim().
                replaceFirst("^AutomationScene\\{","").replaceFirst("\\}$","");
        //获取键值对
        String[]  keyValue = content.split("(?![^\\[\\]]*\\]),");
        //遍历键值对
        int sceneld = -1;
        String name = "";
        int householdId  = -1;
        String description = "";
        String command="";
        List<Command> commands;
        String trigger="";
        List<Trigger> triggers;
        for(String keyValuePair : keyValue){
            int index = keyValuePair.indexOf("=");
            if(index == -1) {
                throw new IllegalArgumentException("无效格式：" + keyValuePair);
            }
            //获取属性名和值
            String key = keyValuePair.substring(0, index).trim();
            String value = keyValuePair.substring(index + 1).trim();
            //根据属性名设置对应的值
            switch (key){
                case "sceneId":
                    sceneld = Integer.parseInt(value);
                    break;

                case "name":
                    name = value.replace("'","");
                    break;

                case "householdId":
                    householdId = Integer.parseInt(value);
                    break;

                case "description":
                    description = value.replace("'","");
                    break;

                case "actions":
                    command = value;
                    break;

                case "triggers":
                    trigger = value;
                    break;
            }
        }
        //创建场景
        if(sceneld == -1){
            throw new IllegalArgumentException("无效场景ID");
        }
        Household aimH = hs.findHouseholdById(householdId);
        if(aimH == null){
            throw new IllegalArgumentException("目标家庭未初始化");
        }
        commands = getCommands(command, aimH);
        triggers = getTriggers(trigger, aimH);

        AutomationScene as = new AutomationScene(sceneld, name, description);
        //遍历添加command和trigger
        for(Command c : commands){
            as.addCommand(c);
        }
        for(Trigger t : triggers){
            as.addTrigger(t);
        }
        //加入家庭
        aimH.addAutoScene(as);

    }

    private List<Command> getCommands(String content, Household h){
        //去除无用[]
        content = content.trim().
                replaceFirst("^\\[","").replaceFirst("\\]$","");
        //获取数组内部字符串
        String[] actions =  content.split("(?![^{}]*}),");
        //遍历数组内部字符串,做处理
        List<Command> commands = new LinkedList<>();
        for(String action : actions){
            //去除无用
            if(action.isEmpty())return  commands;
            action = action.trim().
                    replaceFirst("^DeviceAction\\{","").replaceFirst("\\}$","");
            //获取键值对
            String[]  keyValue = action.split(",");
            //遍历键值对
            int deviceId = -1;
            String command = "";
            String parameters = "";
            Command c;
            for (String keyValuePair : keyValue){
                int index = keyValuePair.indexOf("=");
                if(index == -1) {
                    throw new IllegalArgumentException("无效格式：" + keyValuePair);
                }
                //获取属性名和值
                String key = keyValuePair.substring(0, index).trim();
                String value = keyValuePair.substring(index + 1).trim();
                //根据属性名设置对应的值
                switch (key){
                    case "deviceId":
                        deviceId = Integer.parseInt(value);
                        break;

                    case "command":
                        command = value.replace("'","");
                        break;

                    case "parameters":
                        parameters = value.replace("'","");
                        break;

                    default:
                        throw new IllegalArgumentException("无效属性：" + key);
                }
            }
            //创建命令
            //获取目标设备
            Device aimD = null;
            for(Room r : h.getRooms()){
                for (Device d : r.getDevices()){
                    if(d.getDeviceId() == deviceId){
                        aimD = d;
                        break;
                    }
                }
                if(aimD != null)break;
            }
            if(aimD == null){
                throw new IllegalArgumentException("目标设备未初始化");
            }
            c = CommandMaker.getCommand(command);
            //设置命令属性
            c.setAttribute(aimD, parameters);
            //添加到列表
            commands.add(c);
        }
        return commands;
    }

    private List<Trigger> getTriggers(String content, Household h){
        content = content.trim()
                .replaceFirst("^\\[", "")  // 移除开头的 [
                .replaceFirst("\\]$", ""); // 移除结尾的 ]

        String[] triggerStrs = content.split("(?![^{}]*}),");

        List<Trigger> triggers = new LinkedList<>();

        for (String triggerStr : triggerStrs) {
            if(triggerStr.isEmpty())return triggers;

            int flag = -1;
            if(triggerStr.trim().startsWith("TimeTrigger{")) {
                triggerStr = triggerStr.trim()
                        .replaceFirst("^TimeTrigger\\{", "")
                        .replaceFirst("}$", "");
                flag = 1;
            }else if(triggerStr.trim().startsWith("DeviceStatusTrigger{")) {
                triggerStr = triggerStr.trim()
                        .replaceFirst("^DeviceStatusTrigger\\{", "")
                        .replaceFirst("}$", "");
                flag = 2;
            }
            if (flag == -1) {
                throw new IllegalArgumentException("无效的 Trigger 类型");
            }


            String[] keyValuePairs = triggerStr.split(",(?=(?:[^']*'[^']*')*[^']*$)");

            // 步骤6：解析每个键值对的值
            String timeExpr = "";
            String activeDays = "";
            String condition = "";
            int deviceId = -1;
            for (String keyValuePair : keyValuePairs) {
                // 找到 = 分隔符（与原方法逻辑一致）
                int index = keyValuePair.indexOf("=");
                if (index == -1) {
                    throw new IllegalArgumentException("无效的 Trigger 格式：" + keyValuePair);
                }

                // 提取 key 和 value（去除前后空格）
                String key = keyValuePair.substring(0, index).trim();
                String value = keyValuePair.substring(index + 1).trim();


                // 根据 key 赋值（类比原方法的 switch 逻辑）
                switch (key) {
                    case "timeExpr":
                        timeExpr = value.replace("'","");
                        break;
                    case "activeDays":
                        activeDays = value.replace("'","");
                        break;
                    case "condition":
                        condition = value.replace("'","");
                        break;
                    case "deviceId":
                        deviceId = Integer.parseInt(value);
                        break;
                    default:
                        throw new IllegalArgumentException("无效的 Trigger 属性：" + key);
                }
            }

            if(flag == 1) {
                if (timeExpr.isEmpty()) {
                    throw new IllegalArgumentException("Trigger 缺少必填属性：timeExpr");
                }
                if (activeDays.isEmpty()) {
                    throw new IllegalArgumentException("Trigger 缺少必填属性：activeDays");
                }
                Trigger trigger = new TimeTrigger(timeExpr, activeDays);

                triggers.add(trigger);
            } else if(flag == 2) {
                if (condition.isEmpty()) {
                    throw new IllegalArgumentException("Trigger 缺少必填属性：condition");
                }
                Device aimD = null;
                for(Room r : h.getRooms()){
                    for (Device d : r.getDevices()){
                        if(d.getDeviceId() == deviceId){
                            aimD = d;
                            break;
                        }
                    }
                    if(aimD != null)break;
                }
                if(aimD == null){
                    throw new IllegalArgumentException("目标设备未初始化");
                }
                Trigger trigger = new DeviceStatusTrigger(aimD, condition);

                triggers.add(trigger);
            }
        }

        return triggers;

    }
}
