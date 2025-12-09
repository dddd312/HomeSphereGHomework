package ParseAction;

import HomeSphereG.HomeSphereSystem;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Membership;
import UserAndHouseholdMange.User;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MembershipStrategy implements ReadStrategy{
    @Override
    public void loadObject(String content, HomeSphereSystem hs) {
        //去除不必要部分
        content = content.trim().
                replaceFirst("^Membership\\{","").replaceFirst("\\}$","");
        //获取键值对
        String[]  keyValue = content.split(",");
        //遍历键值对
        int userId = -1;
        int householdId = -1;
        String role = "";
        String joinDate = "";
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
                case "userId":
                    userId = Integer.parseInt(value);
                    break;

                case "householdId":
                    householdId = Integer.parseInt(value);
                    break;

                case "joinDate":
                    joinDate = value.replace("'","");
                    break;

                case "role":
                    role = value.replace("'","");
                    break;

                default:
                    throw new IllegalArgumentException("无效属性：" + key);
            }
        }

        //获取完属性，创建Membership
        User aimU = hs.findUserById(userId);
        Household aimH = hs.findHouseholdById(householdId);
        if(aimU == null || aimH == null){
            throw new IllegalArgumentException("目标用户或家庭未初始化");
        }
        //获取日期ParseException
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = sdf.parse(joinDate);
            Membership membership = new Membership(date, role, aimU, aimH);
            aimH._addMembership(membership);
            aimU.addMembership(membership);
        }catch (ParseException e){
            System.out.println("初始化文件日期格式错误！应为\"yyyy-MM-dd\"");
        }
    }
}
