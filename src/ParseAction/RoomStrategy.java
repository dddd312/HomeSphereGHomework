package ParseAction;

import HomeSphereG.HomeSphereSystem;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;

public class RoomStrategy implements ReadStrategy{
    @Override
    public void loadObject(String content, HomeSphereSystem hs){
        //去除不必要部分
        content = content.trim().
                replaceFirst("^Room\\{","").replaceFirst("\\}$","");
        //获取键值对
        String[]  keyValue = content.split(",");
        //遍历键值对
        int roomId = -1;
        String name = "";
        double area = 0;
        int householdId = -1;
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
                case "roomId":
                    roomId = Integer.parseInt(value);
                    break;

                case "name":
                    name = value.replace("'","");
                    break;

                case "area":
                    area = Double.parseDouble(value);
                    break;

                case "householdId":
                    householdId = Integer.parseInt(value);
                    break;

                default:
                    throw new IllegalArgumentException("无效属性：" + key);
            }
        }

        //创建房间
        Room room = new Room(roomId, name, area);
        //向ID为1的家庭添加房间
        Household h = hs.findHouseholdById(householdId);
        if(h == null){
            throw new IllegalArgumentException("目标家庭未初始化");
        }

        h.addRoom(room);
    }
}
