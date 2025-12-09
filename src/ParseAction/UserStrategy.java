package ParseAction;

import HomeSphereG.HomeSphereSystem;
import UserAndHouseholdMange.User;

public class UserStrategy implements ReadStrategy{
    @Override
    public void loadObject(String content, HomeSphereSystem hs) {
        //去除空格和类及{}
        content = content.trim().
                replaceFirst("^User\\{", "").replaceFirst("\\}$","");

        //获取属性键值对
        String[] keyValue = content.split(",");

        int userId = -1;
        String name = "";
        String loginName = "";
        String phoneNumber = "";
        //遍历，拆分键值对
        for(String keyValuePair : keyValue){
            int index = keyValuePair.indexOf("=");
            if(index==-1){
                throw new IllegalArgumentException("无效格式："+keyValuePair);
            }
            //获取属性名和值
            String key = keyValuePair.substring(0, index).trim();
            String value = keyValuePair.substring(index+1).trim();

            switch (key){
                case "userId":
                    userId = Integer.parseInt(value);
                    break;

                case "loginName":
                    loginName = value.replace("'","");
                    break;

                case "userName":
                    name = value.replace("'","");
                    break;

                case "phoneNumber":
                    phoneNumber = value.replace("'","");
                    break;

                default:
                    throw new IllegalArgumentException("违规属性："+key);
            }
        }

        //创建新实例
        User u = new User(userId, loginName, "12345678", name, phoneNumber);

        //加入系统
        hs.getUsers().add(u);
    }
}
