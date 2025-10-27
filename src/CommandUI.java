import AutomaticationAndScene.*;
import DeviceMange.*;
import HomeSphereG.HomeSphereSystem;
import MyException.InvalidUserException;
import UserAndHouseholdMange.*;

import java.util.Scanner;

public class CommandUI {
    /**调用系统接口*/
    private HomeSphereSystem hs;
    /**
     * 构造方法
     */
    public CommandUI() {
        hs = new HomeSphereSystem();
        initData(hs);
    }
    private void initData(HomeSphereSystem hs){
        //厂家
        Manufacturer airm = new Manufacturer(1,"空调厂家","WIFI");
        Manufacturer lockm = new Manufacturer(2,"智能锁厂家","WIFI");
        Manufacturer lightm = new Manufacturer(3,"灯泡厂家","WIFI");
        Manufacturer scalem = new Manufacturer(4,"体重秤厂家","WIFI");

        //家庭
        Household h1 = hs.addHousehold("挪德卡莱");

        //房间
        Room r1 = new Room(1,"客厅",100);
        Room r2 = new Room(2,"主卧",100);
        Room r3 = new Room(3,"次卧",100);

        //设备
        AirConditioner ac = new AirConditioner(1, "Living Room AC", airm);
        LightBulb light = new LightBulb(2, "Kitchen Light", lightm);
        SmartLock lock = new SmartLock(3, "Front Door Lock", lockm);
        BathroomScale scale = new BathroomScale(4, "Bathroom Scale", scalem);

        // 设置设备状态
        ac.setCurrTemp(25.0);
        ac.setTargetTemp(22.0);
        light.setBrightness(80);
        light.setColorTemp(4000);
        lock.setLocked(true);
        scale.setBodyMass(70.5);
        scale.setBatteryLevel(85);

        //添加房间到家庭
        h1.addRoom(r1);
        h1.addRoom(r2);
        h1.addRoom(r3);

        //添加设备
        r2.addDevice(ac);
        r2.addDevice(light);
        r2.addDevice(lock);
        r3.addDevice(scale);

        // 创建自动化场景
        AutomationScene eveningScene = new AutomationScene(1, "晚安模式", "关闭灯光调节至舒适温度");
        //执行动作
        DeviceAction lightAction = new DeviceAction("powerOff", "", light);
        DeviceAction acAction = new DeviceAction("setTemperature", "26.0", ac);
        //添加动作
        eveningScene.addAction(lightAction);
        eveningScene.addAction(acAction);
        //设置时间触发器，周一至周五，23点整
        Trigger trigger = new TimeTrigger("23:00:00", "1,2,3,4,5");
        eveningScene.addTrigger(trigger);

        //添加场景
        h1.addAutoScene(eveningScene);
    }

    /**
     * 主菜单
     */
    public void mainMenu() {
        int key=3;
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("=== 智能家居生态系统\"HomeSphereG\" v2.0 ===\n"+
                    "1. 用户登录\n"+
                    "2. 用户注册\n"+
                    "3. 退出系统");
            System.out.print("请选择操作：");
            key = sc.nextInt();
            switch (key){
                case 1:

                    break;

                case 2:
                    System.out.println("注册");
                    break;

                case 3:
                    System.out.println("退出系统");
                    return;
            }


        }
    }


    /**
     * 登陆操作
     */
    public void loginUI(){
        Scanner sc = new Scanner(System.in);
        System.out.println("\n请输入用户名：");
        String username = sc.next();
        System.out.println("请输入密码：");
        String password = sc.next();
        //登陆操作
        try {
            hs.login(username, password);
        }catch(InvalidUserException e){
            System.out.println(e.getMessage());
        }
    }
}
