package ParseAction;

import DeviceMange.Manufacturer;
import HomeSphereG.HomeSphereSystem;

public class ManufacturerStrategy implements ReadStrategy{
    @Override
    public void loadObject(String content, HomeSphereSystem hs) {
        //去除不必要部分
        content = content.trim().
                replaceFirst("^Manufacturer\\{","").replaceFirst("\\}$","");

        //获取键值对
        String[]  keyValue = content.split(",");
        //遍历键值对
        int manufacturerId = -1;
        String name = "";
        String protocols = "";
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
                case "manufacturerId":
                    manufacturerId = Integer.parseInt(value);
                    break;

                case "name":
                    name = value.replace("'","");
                    break;

                case "protocols":
                    protocols = value.replace("'","");
                    break;

                default:
                    throw new IllegalArgumentException("无效属性：" + key);
            }
        }

        //创建制造商
        Manufacturer manufacturer = new Manufacturer(manufacturerId, name, protocols);
        //向系统添加
        hs.addManufacturer(manufacturer);
    }
}

