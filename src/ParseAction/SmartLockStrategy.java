package ParseAction;

import DeviceMange.AirConditioner;
import DeviceMange.Manufacturer;
import DeviceMange.SmartLock;
import HomeSphereG.HomeSphereSystem;
import MyDeviceFactory.AirConditionerFactory;
import MyDeviceFactory.DeviceFactory;
import MyDeviceFactory.SmartLockFactory;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;

public class SmartLockStrategy implements  ReadStrategy{
    @Override
    public void loadObject(String content, HomeSphereSystem hs) {
        //去除不必要部分
        content = content.trim().
                replaceFirst("^SmartLock\\{","").replaceFirst("\\}$","");
        //获取键值对
        String[]  keyValue = content.split("(?![^{}]*}),");
        //遍历键值对
        int deviceId = -1;
        int householdId = -1;
        int roomId = -1;
        String name = "";
        int manufacturerId = -1;
        boolean isLocked = false;
        int batteryLevel = 0;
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
                case "deviceId":
                    deviceId = Integer.parseInt(value);
                    break;

                case "householdId":
                    householdId = Integer.parseInt(value);
                    break;

                case "roomId":
                    roomId = Integer.parseInt(value);
                    break;

                case "name":
                    name = value.replace("'","");
                    break;

                case "manufacturer":
                    manufacturerId = getManufacturerId(value);
                    break;

                case "batteryLevel":
                    batteryLevel = Integer.parseInt(value);
                    break;

                case "isLocked":
                    isLocked = Boolean.parseBoolean(value);
                    break;

                default:
                    throw new IllegalArgumentException("无效属性：" + key);
            }
        }

        //创建空调
        if(deviceId==-1){
            throw new IllegalArgumentException("无效设备ID");
        }
        Household aimH = hs.findHouseholdById(householdId);
        if(aimH == null){
            throw new IllegalArgumentException("目标家庭未初始化");
        }
        Room aimR = aimH.findRoomById(roomId);
        if(aimR == null){
            throw new IllegalArgumentException("目标房间未初始化");
        }
        Manufacturer aimM = hs.findManufacturerById(manufacturerId);
        if(aimM == null){
            throw new IllegalArgumentException("目标制造商未初始化");
        }

        //调用工厂模式创建设备
        DeviceFactory factory =  new SmartLockFactory();
        SmartLock sl = (SmartLock) factory.createDevice(deviceId, name, aimM);
        sl.setBatteryLevel(batteryLevel);
        sl.setLocked(isLocked);
        //加入房间
        aimR.addDevice(sl);

    }

    private int getManufacturerId(String content){
        //去除不要部分
        content = content.trim().
                replaceFirst("^Manufacturer\\{","").replaceFirst("\\}$","");
        //获取键值对
        String[]  keyValue = content.split(",");
        //遍历键值对
        for(String keyValuePair : keyValue){
            int index = keyValuePair.indexOf("=");
            if(index == -1) {
                continue;
            }
            //获取属性名和值
            String key = keyValuePair.substring(0, index).trim();
            String value = keyValuePair.substring(index + 1).trim();
            //根据属性名设置对应的值
            if (key.equals("manufacturerId")) {
                return Integer.parseInt(value);
            }
        }
        return -1;
    }

}
