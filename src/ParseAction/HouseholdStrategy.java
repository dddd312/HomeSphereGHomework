package ParseAction;

import HomeSphereG.HomeSphereSystem;
import UserAndHouseholdMange.Household;

public class HouseholdStrategy implements ReadStrategy{
    public void loadObject(String content, HomeSphereSystem hs){
        //去除开头Household{和}及空格
        content = content.trim().
                replaceFirst("^Household\\{","").replaceFirst("}$","");
        //按照“，”分割，获取键值对
        String[] keyValue = content.split(",");
        int householdId = -1;
        String address = "";
        //分割键值对，获取属性
        for(String keyValuePair : keyValue){
            int index = keyValuePair.indexOf("=");
            if(index == -1){
                throw new IllegalArgumentException("无效格式:" + keyValuePair);
            }
            //获取属性名和属性值
            String key = keyValuePair.substring(0, index).trim();
            String value = keyValuePair.substring(index + 1).trim();

            //根据属性值赋值
            switch (key){
                case "householdId":
                    householdId = Integer.parseInt(value);
                    break;

                case "address":
                    address = value.replace("'","");
                    break;

                default:
                    throw new IllegalArgumentException("违规属性:" + key);
            }
        }

        // 获取完属性，创建实例
        Household h = new Household(householdId, address);

        //将获取到的实例加入系统
        hs.getHouseholds().add(h);
    }
}
