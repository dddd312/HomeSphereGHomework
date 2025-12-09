import AutomaticationAndScene.*;
import AutomaticationAndScene.DeviceCommand.Command;
import AutomaticationAndScene.DeviceCommand.CommandMaker;
import DeviceMange.*;
import HomeSphereG.HomeSphereSystem;
import MyDeviceFactory.*;
import MyException.*;
import MyTools.IdGenerater;
import ParseAction.*;
import PowerMange.*;
import UserAndHouseholdMange.*;

import javax.xml.crypto.Data;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CommandUI {
    /**调用系统接口*/
    private final HomeSphereSystem hs;
    /**Scanner全局*/
    private final Scanner sc = new Scanner(System.in);
    /**定义日期格式*/
    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    /**
     * 构造方法
     */
    public CommandUI() {
        hs = HomeSphereSystem.getInstance();
        //从文件中读取初始信息：
        hs.initFromFile();
        //initData(hs);
    }
    /**
     * 初始化系统数据
     * 创建默认的家庭、房间、设备、场景、用户等测试数据
     * @param hs 家庭生态系统对象，用于添加初始化数据
     */
    private void initData(HomeSphereSystem hs){
        System.out.println("初始化中......");
        //家庭
        Household h1 = hs.addHousehold("挪德卡莱那夏镇");
        Household h2 = hs.addHousehold("璃月轻策庄");

        //房间
        Room r1 = new Room(1,"客厅",100);
        Room r2 = new Room(2,"主卧",100);
        Room r3 = new Room(3,"次卧",100);

        //设备
        AirConditioner ac = (AirConditioner)new AirConditionerFactory().createDevice(1, "主卧空调", null);
        LightBulb light = (LightBulb)new LightBulbFactory().createDevice(2, "主卧灯", null);
        SmartLock lock = (SmartLock)new SmartLockFactory().createDevice(3, "主卧门锁", null);
        BathroomScale scale = (BathroomScale)new BathroomScaleFactory().createDevice(4, "次卧体重秤", null);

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
//        DeviceAction lightAction = new DeviceAction("powerOff", "", light);
//        DeviceAction acAction = new DeviceAction("setTemperature", "26.0", ac);
        Command lightCommand =  CommandMaker.getCommand("powerOff");
        lightCommand.setReceiver(light);
        Command acCommand =  CommandMaker.getCommand("setTemperature");
        acCommand.setReceiver(ac);
        //添加动作
//        eveningScene.addAction(lightAction);
//        eveningScene.addAction(acAction);
        eveningScene.addCommand(lightCommand);
        eveningScene.addCommand(acCommand);
        //设置时间触发器，周一至周五，23点整
        Trigger trigger = new TimeTrigger("23:00:00", "1,2,3,4,5");
        eveningScene.addTrigger(trigger);

        //添加场景
        h1.addAutoScene(eveningScene);

        //成员
        User user1 = hs.register("dddd", "12345678", "ry", "13812345678");
        User user2 = hs.register("aaaa", "12345678", "ry2", "13812345678");

        //添加成员到家庭
        h1.addUser(user1, "admin");
        h1.addUser(user2,"member");
        h2.addUser(user2, "admin");

        //日志
        Date date = null;
        RunningLog log1 = null;
        RunningLog log2 = null;
        RunningLog log3 = null;
        try {
            date = sdf.parse("2025-10-05");
            log1 = new RunningLog(date, "powerOn", RunningLog.Type.INFO, "");
            log2 = new RunningLog(date, "setTemperature: 26.0", RunningLog.Type.INFO, "");
            log3 = new RunningLog(date, "powerOn", RunningLog.Type.INFO, "");
            ac.addRunningLog(log1);
            ac.addRunningLog(log2);
            light.addRunningLog(log3);
        }catch (ParseException e) {
            System.out.println("日期解析失败：输入格式不符合 yyyy-MM-dd");
        }

//        //JSON
//        String acString = ac.formatToJsonString();
//        System.out.println(acString);
//        Device ac2 = ac.parseFromJsonString(acString);
//        System.out.println(ac2.toString());

    }

    /**
     * 主菜单
     * 提供系统入口，展示主菜单选项并处理用户选择
     * 包含登录、注册和退出系统功能
     *
     * 菜单选项：
     * 1. 用户登录 - 调用 loginUI() 方法进行登录，成功后进入家庭管理菜单
     * 2. 用户注册 - 调用 registerUI() 方法进行新用户注册
     * 3. 退出系统 - 终止程序运行
     *
     * 使用 while 循环持续显示菜单，直到用户选择退出
     */
    public void mainMenu() {
        String key="3";
        while (true) {
            System.out.println("=== 智能家居生态系统\"HomeSphereG\" v2.0 ===\n" +
                    "1. 用户登录\n" +
                    "2. 用户注册\n" +
                    "3. 退出系统");
            System.out.print("请选择操作：");
            key = sc.next();
            switch (key) {
                case "1":
                    if (loginUI()) {
                        HouseholdMangeMenu();
                    }
                    break;

                case "2":
                    registerUI();
                    break;

                case "3":
                    System.out.println("正在退出系统\n");
                    return;

                default:
                    System.out.println("无效的选择,请重新输入\n");
                    break;
            }


        }
    }

    //菜单
    /**
     * 家庭管理菜单
     * 提供家庭系统管理的主入口，展示家庭管理相关功能选项并处理用户选择
     *
     * 菜单选项：
     * 1. 管理家庭及成员 - 进入家庭及成员管理子菜单(HouseholdAndUserMangeMenu)
     * 2. 管理房间设备 - 进入设备管理子菜单(DeviceMangeMenu)
     * 3. 智能场景管理 - 进入场景管理子菜单(SceneMangeMenu)
     * 4. 日志能耗管理 - 进入日志管理子菜单(RunningLogMangeMenu)
     * 5. 退出登录 - 返回上级菜单(退出当前用户登录状态)
     *
     * 使用无限循环持续显示菜单，直到用户选择退出登录
     */
    public void HouseholdMangeMenu() {
        while (true) {
            //打印菜单
            System.out.print("\n=== 家庭管理菜单 ===\n" +
                    "1. 管理家庭及成员\n" +
                    "2. 管理房间设备\n" +
                    "3. 智能场景管理\n" +
                    "4. 日志能耗管理\n" +
                    "5. 退出登录\n" +
                    "请选择操作：");

            //获取用户输入
            String key = sc.next();
            switch (key) {
                case "1":
                    HouseholdAndUserMangeMenu();
                    break;

                case "2":
                    DeviceMangeMenu();
                    break;

                case "3":
                    SceneMangeMenu();
                    break;

                case "4":
                    RunningLogMangeMenu();
                    break;

                case "5":
                    System.out.println("正在退出登录...\n");
                    hs.logoff();
                    return;

                default:
                    System.out.println("无效选择，请重新输入");
                    break;
            }
        }

    }
    /**
     * 家庭及成员管理菜单
     * 提供家庭及成员管理的功能入口，展示相关操作选项并处理用户选择
     *
     * 菜单选项：
     * 1. 新建家庭 - 调用 createHouseholdUI() 方法创建新家庭
     * 2. 列出所有家庭 - 调用 listAllHouseholdsUI() 方法显示当前用户可见的所有家庭
     * 3. 添加成员至家庭 - 调用 addMemberToHouseholdUI() 方法将用户添加到指定家庭
     * 4. 列出家庭所有成员 - 调用 listAllUsersUI() 方法显示指定家庭的所有成员信息
     * 5. 返回上级 - 退出当前菜单，返回家庭管理主菜单
     *
     * 使用无限循环持续显示菜单，直到用户选择返回上级
     * 通过 switch-case 结构处理用户输入，对无效输入给出提示
     */
    public void HouseholdAndUserMangeMenu() {
        while (true) {
            //打印菜单
            System.out.print("\n=== 家庭及成员管理 ===\n" +
                    "1. 新建家庭\n" +
                    "2. 列出所有家庭\n" +
                    "3. 添加成员至家庭\n" +
                    "4. 列出家庭所有成员\n" +
                    "5. 返回上级\n" +
                    "请选择操作：");

            //获取用户输入
            String key = sc.next();
            switch (key) {
                case "1":
                    createHouseholdUI();
                    break;

                case "2":
                    listAllHouseholdsUI();
                    break;

                case "3":
                    addMemberToHouseholdUI();
                    break;

                case "4":
                    listAllUsersUI();
                    break;

                case "5":
                    return;

                default:
                    System.out.println("无效选择,请重新输入");
                    break;
            }
        }

    }
    /**
     * 设备管理菜单
     * 提供设备管理的功能入口，展示相关操作选项并处理用户选择
     *
     * 菜单选项：
     * 1. 添加设备 - 调用 addDeviceToRoomUI() 方法将新设备添加到指定房间
     * 2. 移除设备 - 调用 removeDeviceFromHouseholdUI() 方法从家庭中移除指定设备
     * 3. 列出所有设备 - 调用 listAllDevicesUI() 方法显示家庭中的所有设备信息
     * 4. 返回上级 - 退出当前菜单，返回家庭管理主菜单
     *
     * 使用无限循环持续显示菜单，直到用户选择返回上级
     * 通过 switch-case 结构处理用户输入，对无效输入给出提示
     */
    public void DeviceMangeMenu() {
        while (true) {
            //打印菜单
            System.out.print("=== 设备管理 ===\n" +
                    "1.添加设备\n" +
                    "2.移除设备\n" +
                    "3.列出所有设备\n" +
                    "4.返回上级操作\n" +
                    "请选择操作：");

            //获取输入
            String key = sc.next();

            switch (key) {
                case "1":
                    addDeviceToRoomUI();
                    break;

                case "2":
                    removeDeviceFromHouseholdUI();
                    break;

                case "3":
                    listAllDevicesUI();
                    break;

                case "4":
                    return;

                default:
                    System.out.println("无效选择,请重新输入");
                    break;
            }
        }
    }
    /**
     * 场景管理菜单
     * 提供智能场景管理的功能入口，展示相关操作选项并处理用户选择
     *
     * 菜单选项：
     * 1. 创建场景 - 调用 createSceneUI() 方法创建新的自动化场景
     * 2. 触发场景 - 调用 triggerSceneUI() 方法手动触发已存在的场景
     * 3. 列出所有场景 - 调用 listAllScenesUI() 方法显示当前家庭的所有场景信息
     * 4. 返回上级 - 退出当前菜单，返回家庭管理主菜单
     *
     * 使用无限循环持续显示菜单，直到用户选择返回上级
     * 通过 switch-case 结构处理用户输入，对无效输入给出提示
     */
    public void SceneMangeMenu() {
        String key="4";
        while (true) {
            //打印菜单
            System.out.print("=== 场景管理 ===\n" +
                    "1. 创建场景\n" +
                    "2. 触发场景\n" +
                    "3. 列出所有场景\n" +
                    "4. 返回上级\n" +
                    "请选择操作：");
            //获取输入
            key = sc.next();
            switch(key){
                case "1":
                    createSceneUI();
                    break;

                case "2":
                    triggerSceneUI();
                    break;

                case "3":
                    listAllScenesUI();
                    break;

                case "4":
                    return;

                default:
                    System.out.println("无效选择,请重新输入");
                    break;
            }
        }
    }
    /**
     * 运行日志管理菜单
     * 提供日志和能耗管理的功能入口，展示相关操作选项并处理用户选择
     *
     * 菜单选项：
     * 1. 查看设备运行日志 - 调用 listDeviceLogUI() 方法显示设备运行日志
     * 2. 查看能耗报告 - 调用 listPowerReportUI() 方法显示能耗统计报告
     * 3. 返回上级 - 退出当前菜单，返回家庭管理主菜单
     *
     * 使用无限循环持续显示菜单，直到用户选择返回上级
     * 通过 switch-case 结构处理用户输入，对无效输入给出提示
     */
    public void RunningLogMangeMenu() {
        String key ="3";
        while(true){
            //打印菜单
            System.out.print("=== 日志能耗管理 ===\n" +
                    "1. 查看设备运行日志\n" +
                    "2. 查看能耗报告\n" +
                    "3. 按指定格式生成日志文件\n" +
                    "4. 返回上级\n" +
                    "请选择操作：");
            //获取输入
            key = sc.next();
            switch(key){
                case "1":
                    listDeviceLogUI();
                    break;

                case "2":
                    listPowerReportUI();
                    break;

                case "3":
                    logFileUI();
                    break;

                case "4":
                    return;

                default:
                    System.out.println("无效选择,请重新输入");
                    break;
            }
        }
    }


    //操作
    /**
     * 用户登录操作
     * 提供用户登录功能，接收用户输入的用户名和密码，调用系统登录接口进行验证
     *
     * @return boolean 登录是否成功
     *         true - 登录成功
     *         false - 登录失败
     */
    public boolean loginUI(){
        System.out.print("\n请输入用户名：");
        String username = sc.next();
        System.out.print("请输入密码：");
        String password = sc.next();

        //登陆操作
        try {
            hs.login(username, password);
            return true;
        } catch (InvalidUserException e) {
            System.out.println(e.getMessage() + '\n');
            return false;
        }
    }
    /**
     * 用户注册操作
     * 提供用户注册功能，接收用户输入的用户名、密码、姓名和联系电话
     * 对输入信息进行校验后调用系统注册接口创建新用户
     *
     * 注册流程：
     * 1. 确认用户是否确实要进行注册操作
     * 2. 依次获取并校验用户名、密码、姓名和联系电话
     * 3. 所有信息验证通过后调用系统注册接口
     * 4. 打印注册成功的用户信息
     *
     * 校验规则：
     * - 用户名：不能重复且不含特殊字符
     * - 密码：长度8-16位，支持数字、字母和*#_符号
     * - 联系电话：必须为11位数字
     */
    public void  registerUI(){
        //是否误触
        System.out.print("确认进行注册请输入1，输入其他任意字符退出注册:");
        String key = sc.next();
        if (!key.equals("1")) {
            return;
        }

        //用户名
        System.out.print("\n请输入用户名：");
        String userName = sc.next();
        if (!checkUserName(userName)) {
            System.out.println("请重新输入\n");
            registerUI();
            return;
        }
        //密码
        System.out.print("请输入密码：");
        String password = sc.next();
        if (!checkPassword(password)) {
            System.out.println("请重新输入\n");
            registerUI();
            return;
        }
        //姓名
        System.out.print("请输入姓名：");
        String name = sc.next();
        //联系电话
        System.out.print("请输入联系电话：");
        String phone = sc.next();
        if (!checkPhone(phone)) {
            System.out.println("请重新输入\n");
            registerUI();
            return;
        }
        //系统端注册
        User newUser = hs.register(userName, password, name, phone);
        //打印
        System.out.println("用户注册成功:" + newUser.toString() + '\n');

    }
    /**
     * 新建家庭操作
     * 提供创建新家庭的功能，接收用户输入的家庭地址信息
     * 调用系统接口创建家庭并返回创建结果
     *
     * 操作流程：
     * 1. 提示用户输入家庭地址
     * 2. 调用 HomeSphereSystem 的 addHousehold 方法创建家庭
     * 3. 打印创建成功的家庭信息
     *
     * 注意：
     * - 该方法不需要参数，所有输入通过控制台获取
     * - 家庭地址由用户自由输入，系统不做格式校验
     * - 创建成功后会自动打印家庭对象的 toString() 信息
     */
    public void  createHouseholdUI(){
        System.out.print("\n请输入家庭地址：");
        String address = sc.next();
        //创建家庭
        System.out.println("家庭添加成功：" + hs.addHousehold(address).toString());
    }
    /**
     * 列出所有家庭操作
     * 根据当前用户身份显示不同的家庭列表：
     * - 管理员用户(userId=0)：显示系统中所有家庭
     * - 普通用户：只显示该用户所属的家庭
     *
     * 输出格式：
     * 1. 首先打印"===家庭列表==="标题
     * 2. 每行显示一个家庭的toString()信息
     */
    public void listAllHouseholdsUI(){
        System.out.println("===家庭列表===");
        if(hs.getCurrentUser().getUserId()==0){
            //为管理员
            hs.getHouseholds().stream().forEach(System.out::println);
        }else{
            //为普通用户，打印其所属家庭
            List<Household> hList = hs.getCurrentUser().getMemberships().stream().
                    map(Membership::getHousehold).collect(Collectors.toList());
            hList.stream().forEach(System.out::println);
        }
    }
    /**
     * 添加成员至家庭操作
     * 提供将用户添加到指定家庭的功能，并设置成员角色
     *
     * 操作流程：
     * 1. 获取用户输入的用户ID、家庭ID和角色
     * 2. 验证用户和家庭是否存在
     * 3. 检查当前用户是否有管理员权限
     * 4. 如果用户已是家庭成员，则更新角色；否则添加新成员
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     * - 捕获 NotAdminException 处理非管理员操作
     *
     * 注意：
     * - 需要先验证当前用户是否为家庭管理员
     * - 如果用户已是家庭成员，则只更新角色
     * - 角色字符串由调用方自由输入，不做校验
     */
    public void addMemberToHouseholdUI(){
        try {
            System.out.print("\n输入用户ID：");
            int userId = sc.nextInt();
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            System.out.print("输入角色：");
            String role = sc.next();
            //判断
            User u = hs.findUserById(userId);
            if (u == null) {
                System.out.println("用户不存在,请重新输入\n");
                return;
            }

            Household h = hs.findHouseholdById(householdId);
            if (h == null) {
                System.out.println("家庭不存在,请重新输入\n");
                return;
            }
            //找到家庭后，先判断当前用户是否为管理员
            try {
                h.isAdminUser(hs.getCurrentUser().getUserId());
            } catch (NotAdminException e) {
                System.out.println(e.getMessage() + '\n');
                return;
            }

            //添加
            for (Membership m : h.getMemberships()) {
                if (m.getUser().getUserId() == u.getUserId()) {
                    //已有该角色，更新角色
                    m.setRole(role);
                    System.out.println("成功更新角色\n");
                    return;
                }
            }

            //遍历结束，该家庭没有该角色
            h.addUser(u, role);
            System.out.println("家庭成员添加成功！\n");
        } catch (InputMismatchException e) {
            System.out.println("用户或家庭ID输入格式错入，请输入整形\n");
            sc.nextLine();
        }
    }
    /**
     * 列出所有家庭成员操作
     * 根据当前用户身份显示不同的家庭成员列表：
     * - 管理员用户(userId=0)：显示系统中所有家庭及其成员
     * - 普通用户：只显示该用户所属家庭的成员信息
     *
     * 输出格式：
     * 1. 首先检查系统是否有家庭存在
     * 2. 打印"===家庭成员列表==="标题
     * 3. 对于每个家庭，先打印家庭基本信息(ID和地址)
     * 4. 调用_printHouseholdAllUsers方法打印该家庭的所有成员详细信息
     * 5. 家庭成员信息之间用分隔线隔开
     */
    public void listAllUsersUI(){
        if(hs.getHouseholds().isEmpty()){
            System.out.println("系统暂无家庭，请先建立家庭！\n");
            return;
        }

        System.out.println("=== 家庭成员列表 ===");
        if(hs.getCurrentUser().getUserId()==0){
            //为管理员
            List<Household> allHouseholds = hs.getHouseholds();

            //遍历所有家庭
            for(Household h:allHouseholds){
                //打印家庭信息
                System.out.println("家庭ID："+h.getHouseholdId()+"，家庭地址："+h.getAddress());
                _printHouseholdAllUsers(h);
                //一个家庭遍历结束
            }

        }else{
            //判断用户是否拥有家庭
            if(hs.getCurrentUser().getMemberships().isEmpty()){
                System.out.println("暂无隶属家庭！\n");
                return;
            }
            //步骤：1.获取例属的家庭 2.打印隶属的家庭的成员信息
            List<Household> hList = hs.getCurrentUser().getMemberships().stream().
                    map(Membership::getHousehold).collect(Collectors.toList());
            //遍历所有家庭并打印其内成员信息
            for(Household h:hList){
                //打印家庭信息
                System.out.println("家庭ID："+h.getHouseholdId()+"，家庭地址："+h.getAddress());
                _printHouseholdAllUsers(h);
                //一个家庭遍历结束
            }
        }
    }
    /**
     * 添加设备到房间操作
     * 提供将新设备添加到指定家庭房间的功能
     *
     * 操作流程：
     * 1. 获取家庭ID并验证家庭存在性
     * 2. 检查当前用户是否为家庭管理员
     * 3. 获取设备名称、类型和目标房间ID
     * 4. 验证目标房间存在性
     * 5. 生成新设备ID
     * 6. 根据设备类型创建对应设备对象
     * 7. 将设备添加到目标房间
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     * - 捕获 NotAdminException 处理非管理员操作
     */
    public void addDeviceToRoomUI(){
        try{
            //获取输入
            //家庭ID
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            //判断是否为管理员:1.获取目标家庭2.判断
            Household h = hs.findHouseholdById(householdId);
            if (h == null) {
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            //判断是否为管理员
            h.isAdminUser(hs.getCurrentUser().getUserId());

            //继续获取设备类型
            System.out.print("输入设备名称：");
            String deviceName = sc.next();
            System.out.print("选择设备类型（1.空调 2.智能灯泡 3.智能锁 4.智能体重秤）：");
            String deviceType = sc.next();
            //创建工厂
            DeviceFactory factory = DeviceCilent.getFactory(deviceType);

            //目标房间ID
            System.out.print("输入要添加的房间ID：");
            int roomId = sc.nextInt();
            //获取房间
            Room r = h.findRoomById(roomId);
            if (r == null) {
                System.out.println("目标房间不存在！\n");
                return;
            }

            List<Integer> deviceIds = h.getRooms().stream().
                    flatMap(room -> room.getDevices().stream()).
                    map(Device::getDeviceId).collect(Collectors.toList());
            int newId = IdGenerater.generateId(deviceIds);


            //构建设备
            Device device = factory.createDevice(newId, deviceName, null);

            //向目标房间加入设备
            r.addDevice(device);
            System.out.print("设备添加成功：");
            System.out.println(device.toString() + '\n');
        }catch(InputMismatchException e) {
            System.out.println("ID输入格式错误，请输入整形\n");
            sc.nextLine();
        }catch (NotAdminException e) {
            System.out.println(e.getMessage() + '\n');
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage()+"\n");
        }
    }
    /**
     * 移除设备操作
     * 提供从家庭中移除指定设备的功能
     *
     * 操作流程：
     * 1. 获取用户输入的家庭ID并验证家庭存在性
     * 2. 检查当前用户是否为家庭管理员
     * 3. 检查家庭是否有房间存在
     * 4. 获取要移除的设备ID
     * 5. 遍历家庭所有房间查找并移除目标设备
     * 6. 根据移除结果输出相应提示信息
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     * - 捕获 NotAdminException 处理非管理员操作
     *
     * 注意：
     * - 需要先验证当前用户是否为家庭管理员
     * - 设备可能存在于家庭中的任意房间
     * - 移除成功后会输出成功提示，否则提示未找到设备
     */
    public void removeDeviceFromHouseholdUI(){
        try {
            //家庭
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            Household h = hs.findHouseholdById(householdId);
            if(h==null){
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            //判断是否为管理员
            h.isAdminUser(hs.getCurrentUser().getUserId());

            //判断是否有房间
            if(h.getRooms().isEmpty()){
                System.out.println("家庭无房间，请重新输入\n");
                return;
            }
            //设备
            System.out.print("输入要移除的设备ID：");
            int deviceId = sc.nextInt();
            //遍历家庭所有房间
            boolean flag = false;
            for(Room r:h.getRooms()){
                //尝试对每个房间进行removeDevice方法
                if(r.removeDevice(deviceId)) {
                    flag = true;
                    break;
                }
            }
            if(flag) {
                System.out.println("设备移除成功！\n");
            }else{
                System.out.println("未找到目标设备！\n");
            }
        }catch (InputMismatchException e) {
            System.out.println("ID输入格式错误，请输入整形\n");
        }catch (NotAdminException e){
            System.out.println(e.getMessage()+"\n");
        }
    }
    /**
     * 列出所有设备操作
     * 提供查看指定家庭中所有设备信息的功能
     *
     * 操作流程：
     * 1. 获取用户输入的家庭ID
     * 2. 验证家庭是否存在
     * 3. 检查家庭是否有房间
     * 4. 遍历每个房间及其设备，打印详细信息
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     *
     * 输出格式：
     * 1. 首先打印"=== 设备列表 ==="标题
     * 2. 按房间分组显示设备信息
     * 3. 每个房间的设备信息之间用分隔线隔开
     */
    public void listAllDevicesUI(){
        try{
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            Household h = hs.findHouseholdById(householdId);
            if(h==null){
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            if(!h.getRooms().isEmpty()){
                System.out.println("=== 设备列表 ===");
                //遍历家庭每个房间
                for(Room r:h.getRooms()){
                    System.out.println("房间："+r.getName());

                    for(Device d:r.getDevices()){
                        System.out.println(d.toString());
                    }

                    System.out.println("-------------------");
                }
            }else{
                System.out.println("家庭无房间\n");
            }
        }catch(InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
        }
    }
    /**
     * 创建场景操作
     * 提供创建新智能场景的功能，包括场景基本信息和设备操作设置
     *
     * 操作流程：
     * 1. 获取家庭ID并验证家庭存在性
     * 2. 检查当前用户是否为家庭管理员
     * 3. 获取场景名称和描述信息
     * 4. 生成新场景ID并创建场景对象
     * 5. 将场景添加到家庭中
     * 6. 循环添加设备操作到场景中
     * 7. 完成场景创建并输出成功提示
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     * - 捕获 NotAdminException 处理非管理员操作
     *
     * 注意：
     * - 场景创建后可以立即添加多个设备操作
     * - 通过循环询问用户是否继续添加操作
     */
    public void createSceneUI(){
        try{
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            Household h = hs.findHouseholdById(householdId);
            if(h==null){
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            //判断是否为管理员
            h.isAdminUser(hs.getCurrentUser().getUserId());

            //获取场景信息
            System.out.print("输入场景名称：");
            String sceneName = sc.next();
            System.out.print("输入场景描述：");
            String sceneDescription = sc.next();
            //建立场景
            List<Integer> nowIds = h.getAutoScenes().stream().
                    map(AutomationScene::getSceneld).collect(Collectors.toList());
            int newId = IdGenerater.generateId(nowIds);
            AutomationScene newScene = new AutomationScene(newId, sceneName, sceneDescription);
            //添加场景到家庭
            h.addAutoScene(newScene);
            //场景操作
            String key;
            while(true) {
                //打印已有操作
                _printSceneAllActions(newScene);
                //添加操作
                System.out.print("添加设备操作？（y/n）");
                key = sc.next();
                if (key.equals("y")) {
                    //添加操作到场景
                    _addActionToScene(newScene, h);
                }else{
                    break;
                }
            }
            System.out.println("场景创建成功！\n");
        }catch (InputMismatchException e) {
            System.out.println("ID输入格式错误，请输入整形\n");
        }catch (NotAdminException e){
            System.out.println(e.getMessage()+"\n");
        }
    }
    /**
     * 触发场景操作
     * 提供手动触发指定家庭中智能场景的功能
     *
     * 操作流程：
     * 1. 获取用户输入的家庭ID并验证家庭存在性
     * 2. 获取用户输入的场景ID并在指定家庭中查找场景
     * 3. 如果场景存在，则调用场景的manualTrig()方法手动触发
     * 4. 输出触发成功的提示信息
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     * - 对不存在的家庭或场景会给出相应提示
     *
     * 注意：
     * - 需要先确保场景存在于指定家庭中
     * - 触发后会打印中英文双语的提示信息
     */
    public void triggerSceneUI(){
        try {
            //获取家庭
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            Household h = hs.findHouseholdById(householdId);
            if(h==null){
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            //获取场景
            System.out.print("输入场景ID：");
            int sceneId = sc.nextInt();
            AutomationScene scene = null;
            for(AutomationScene s:h.getAutoScenes()){
                if(s.getSceneld()==sceneId){
                    scene = s;
                    break;
                }
            }
            if(scene == null ){
                System.out.println("场景不存在，请重新输入\n");
                return;
            }
            //触发
            System.out.println("Manually triggering scene: "+ scene.getName());
            scene.manualTrig();
            System.out.println("Scene with ID " + sceneId + " triggered!");
            System.out.println("场景已触发！\n");

        }catch(InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
        }
    }
    /**
     * 列出指定家庭所有场景操作
     * 提供查看指定家庭中所有智能场景信息的功能
     *
     * 操作流程：
     * 1. 获取用户输入的家庭ID
     * 2. 验证家庭是否存在
     * 3. 检查家庭是否有智能场景
     * 4. 遍历并打印所有场景的详细信息
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     *
     * 输出格式：
     * 1. 首先打印"=== 智能场景列表 ==="标题
     * 2. 每个场景显示ID、名称和描述信息
     * 3. 场景之间用分隔线隔开
     * 4. 如果家庭没有场景，显示"暂无场景"提示
     */
    public void listAllScenesUI(){
        try{
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            Household h = hs.findHouseholdById(householdId);
            if(h==null){
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            //遍历场景打印
            System.out.println("\n=== 智能场景列表 ===");
            if(h.getAutoScenes().isEmpty()){
                System.out.println("暂无场景");
            }
            for(AutomationScene scene:h.getAutoScenes()){
                System.out.println("ID: "+scene.getSceneld());
                System.out.println("名称："+scene.getName());
                System.out.println("描述："+scene.getDescription());
                System.out.println("-------------------");
            }
            System.out.println("");
        }catch (InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
        }
    }
    /**
     * 查看指定家庭设备日志
     * 提供查看指定家庭中所有设备的运行日志功能
     *
     * 操作流程：
     * 1. 获取用户输入的家庭ID
     * 2. 验证家庭是否存在
     * 3. 打印"=== 设备运行日志 ==="标题
     * 4. 遍历家庭中的每个房间
     * 5. 对每个房间中的设备，打印设备基本信息(ID、名称、类型)
     * 6. 遍历并打印设备的每条运行日志
     * 7. 使用分隔线区分不同设备和房间
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     *
     * 输出格式：
     * 1. 按房间分组显示设备信息
     * 2. 每个设备显示基本信息后列出所有运行日志
     * 3. 设备和房间之间用分隔线隔开
     */
    public void listDeviceLogUI(){
        try{
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            Household h = hs.findHouseholdById(householdId);
            if(h==null){
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }

            System.out.print("=== 设备运行日志 ===\n");
            //遍历房间
            for(Room r:h.getRooms()){
                System.out.println("房间："+r.getName());
                //遍历设备
                for(Device d:r.getDevices()){
                    System.out.println("  ID: "+d.getDeviceId());
                    System.out.println("  名称："+d.getName());
                    System.out.println("  类型："+d.getClass().getSimpleName());
                    System.out.println("  运行日志：");
                    //遍历日志
                    for(RunningLog log:d.getRunningLogs()){
                        System.out.println(log.toString());
                    }
                    System.out.println("-------------------");
                }
                System.out.println("");
            }

        }catch (InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
        }
    }
    /**
     * 查看能耗报告操作
     * 提供查看指定家庭在指定时间范围内的能耗报告功能
     *
     * 操作流程：
     * 1. 获取用户输入的家庭ID并验证家庭存在性
     * 2. 获取起始和结束时间并验证格式
     * 3. 遍历家庭中的每个房间和设备
     * 4. 对实现了EnergyReporting接口的设备，获取其在时间范围内的能耗数据
     * 5. 计算并显示总能耗
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     * - 捕获 ParseException 处理日期格式错误
     * - 捕获 IllegalArgumentException 处理时间范围不合法等参数错误
     *
     * 输出格式：
     * 1. 显示查询的时间范围
     * 2. 按房间分组显示每个设备的能耗数据
     * 3. 最后显示总能耗值
     * 4. 能耗单位统一为kWh(千瓦时)
     */
    public void listPowerReportUI(){
        try {
            System.out.print("输入家庭ID：");
            int householdId = sc.nextInt();
            Household h = hs.findHouseholdById(householdId);
            if (h == null) {
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            //获取时间范围
            System.out.print("输入起始时间（格式：yyyy-MM-dd）：");
            String startTime = sc.next();
            System.out.print("输入结束时间（格式：yyyy-MM-dd）：");
            String endTime = sc.next();
            //获取时间范围
            Date startDate = sdf.parse(startTime);
            Date endDate = sdf.parse(endTime);
            //打印信息
            System.out.println("时间范围："+startTime+" 至 "+endTime+'\n');
            //遍历家庭房间
            //累加器
            double sumPower = 0;
            for(Room r:h.getRooms()){
                System.out.println("房间："+r.getName());
                //遍历设备
                for(Device d:r.getDevices()){
                    if( !(d instanceof EnergyReporting)){
                        //未实现接口
                        continue;
                    }
                    EnergyReporting energyDevice = (EnergyReporting)d;
                    //获取能耗
                    double thisEnergy = energyDevice.getReport(startDate, endDate);
                    System.out.println("  设备："+d.getName()+" - "+ thisEnergy+" kWh");
                    //累加器累加
                    sumPower += thisEnergy;
                }
                System.out.println();
            }
            System.out.println("总能耗："+sumPower+" kWh");

        }catch (InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
        }catch (ParseException e) {
            System.out.println("日期解析失败：输入格式不符合 yyyy-MM-dd");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage()+"\n");
        }


    }
    /**
     * 日志写入文件操作
     * 提供将指定家庭的设备运行日志导出到文件的功能
     *
     * 操作流程：
     * 1. 获取用户输入的家庭ID
     * 2. 验证家庭是否存在
     * 3. 调用 HomeSphereSystem 的 generateLogFile 方法生成日志文件
     *
     * 异常处理：
     * - 捕获 InputMismatchException 处理非整型ID输入
     * - 家庭不存在时会给出提示并返回
     *
     * 注意：
     * - 具体的文件生成逻辑由 HomeSphereSystem.generateLogFile 实现
     * - 该方法只负责输入验证和异常捕获
     */
    public void logFileUI(){
        try {
            // 获取用户输入的家庭ID
            System.out.print("输入家庭ID: ");
            int householdId = sc.nextInt();

            // 查找对应家庭
            Household h = hs.findHouseholdById(householdId);
            if (h == null) {
                System.out.println("家庭不存在，请重新输入\n");
                return;
            }
            // 提示用户选择日志格式策略
            System.out.print("输入策略:（1.JSON 2.HTML 3.XML 4.YAML）");
            String strategy = sc.next();
            // 调用系统方法生成日志文件
            hs.generateLogFile(h, strategy);
        }catch (InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
        }
    }



    /**
     * 用户名校验方法
     * 检查用户名是否符合系统要求，包括非空、唯一性和字符合法性
     *
     * @param newName 待校验的用户名字符串
     * @return boolean 校验结果
     *         true - 用户名符合所有要求
     *         false - 用户名不符合某项要求
     *
     * 校验规则：
     * 1. 用户名不能为空或null
     * 2. 用户名不能与已有用户名重复
     * 3. 用户名只能包含字母、数字、下划线或中文字符
     */
    public boolean  checkUserName(String newName){
        if(newName==null || newName.isEmpty()){
            return false;
        }
        //不重复
        //获取已存在用户名列表
        List<String> existNames = hs.getUsers().stream().map(User::getLoginName).
                collect(Collectors.toList());
        //匹配是否重复
        if(existNames.stream().anyMatch(userName -> userName.equals(newName))){
            System.out.println("用户名已存在\n");
            return false;
        }
        //是否含特殊字符
        //正确字符的正则表达式
        String reg = "^[a-zA-Z0-9_\\u4e00-\\u9fa5]*$";
        if(!newName.matches(reg)){
            System.out.println("用户名含非法字符\n");
            return false;
        }

        return true;
    }
    /**
     * 密码校验方法
     * 检查密码是否符合系统要求，包括非空、长度、字符合法性和强度评估
     *
     * @param newPassword 待校验的密码字符串
     * @return boolean 校验结果
     *         true - 密码符合所有要求
     *         false - 密码不符合某项要求
     *
     * 校验规则：
     * 1. 密码不能为空或null
     * 2. 密码长度必须在8-16位之间
     * 3. 密码只能包含数字、大小写字母和*#_特殊字符
     * 4. 根据字符组合复杂度评估密码强度：
     *    - 单一字符类型：差
     *    - 两种字符类型：中
     *    - 三种字符类型：较强
     *    - 四种字符类型：强
     */
    public boolean  checkPassword(String newPassword){
        if(newPassword==null || newPassword.isEmpty()){
            return false;
        }
        //判断长度（决定）
        if(!newPassword.matches("^.{8,16}$")){
            System.out.println("密码长度不符合要求(应为8-16）\n");
            return false;
        }
        //判断非法字符（决定）
        if(!newPassword.matches("^[a-zA-Z0-9*#_]+$")){
            System.out.println("密码含非法字符（仅支持数字，大小写字母，*#_）\n");
            return false;
        }
        if(newPassword.matches("^[a-z]+$")||newPassword.matches("^[A-Z]+$")
                ||newPassword.matches("^[0-9]+$")||newPassword.matches("^[*#_]+$")){
            //只含单一字符
            System.out.println("密码强度：差\n");
            return true;
        }
        if(newPassword.matches("^[a-zA-Z]+$")||newPassword.matches("^[0-9*#_]+$")||
                newPassword.matches("^[a-z0-9]+$")||newPassword.matches("^[A-Z*#_]+$")||
                newPassword.matches("^[a-z*#_]+$")||newPassword.matches("^[A-Z0-9]+$")){
            //只含两种字符
            System.out.println("密码强度：中\n");
            return true;
        }
        if(newPassword.matches("^[a-zA-Z0-9]+$")||newPassword.matches("^[a-zA-Z*#_]+$")||
                newPassword.matches("^[A-Z0-9*#_]+$")){
            //只含三种字符
            System.out.println("密码强度：较强\n");
            return true;
        }

        //只含四种字符
        System.out.println("密码强度：强\n");
        return true;
    }
    /**
     * 电话号码校验方法
     * 检查电话号码是否符合系统要求，包括非空、长度和字符合法性
     *
     * @param newPhone 待校验的电话号码字符串
     * @return boolean 校验结果
     *         true - 电话号码符合所有要求
     *         false - 电话号码不符合某项要求
     *
     * 校验规则：
     * 1. 电话号码不能为空或null
     * 2. 电话号码长度必须为11位
     * 3. 电话号码只能包含数字字符
     *
     * 错误提示：
     * - 当长度不符合要求时，输出"电话号码长度不符合要求(应为11）"
     * - 当包含非法字符时，输出"电话号码含非法字符（仅支持数字）"
     */
    public boolean  checkPhone(String newPhone){
        if(newPhone==null || newPhone.isEmpty()){
            return false;
        }
        //判断长度（决定）
        if(!newPhone.matches("^.{11}$")){
            System.out.println("电话号码长度不符合要求(应为11）\n");
            return false;
        }
        //判断非法字符（决定）
        if(!newPhone.matches("^[0-9]+$")){
            System.out.println("电话号码含非法字符（仅支持数字）\n");
            return false;
        }
        return true;
    }
    /**
     * 打印当前家庭所有成员信息
     * 该方法用于格式化输出指定家庭中的所有成员信息，包括成员ID、用户名、姓名、联系电话和角色
     *
     * @param h 家庭对象，包含要打印的成员信息
     *
     * 处理流程：
     * 1. 首先检查家庭是否有成员，若无则输出提示信息
     * 2. 遍历家庭的所有成员关系(Membership)
     * 3. 对每个成员，格式化输出其详细信息
     * 4. 每个成员信息之间用分隔线隔开
     */
    public void _printHouseholdAllUsers(Household h){
        if(h.getMemberships().isEmpty()){
            //家庭无成员
            System.out.println("暂无成员\n" +
                    "-------------------");
            return;
        }
        //遍历成员信息
        for(Membership membership:h.getMemberships()){
            System.out.println("ID："+membership.getUser().getUserId()+
                    "\n用户名："+membership.getUser().getLoginName()+
                    "\n姓名："+membership.getUser().getUserName()+
                    "\n联系电话："+membership.getUser().getPhoneNumber()+
                    "\n角色："+membership.getRole()+
                    "\n-------------------");
        }
    }
    /**
     * 展示当前场景所有操作
     * 格式化输出指定场景中包含的所有设备操作信息
     *
     * @param scene 自动化场景对象，包含要打印的操作列表
     *
     * 输出格式：
     * 1. 首先打印"当前场景中的设备操作："标题
     * 2. 遍历场景中的每个设备操作(DeviceAction)
     * 3. 对每个操作，输出设备名称和操作命令，格式为"设备名称 - 操作命令"
     */
    public void _printSceneAllActions(AutomationScene scene){
        System.out.println("当前场景中的设备操作：");
        //遍历打印
        for(Command command:scene.getCommands()){
            System.out.println(command.getReceiver().getName()+" - "+command.getDescription());
        }
    }
    /**
     * 添加设备操作到自动化场景
     * 该方法用于向指定场景中添加新的设备操作，包括设备选择、命令输入和参数验证
     *
     * @param scene 要添加操作的自动化场景对象
     * @param h 包含目标设备的家庭对象
     *
     * 处理流程：
     * 1. 获取用户输入的目标设备ID并查找设备
     * 2. 验证设备是否存在，不存在则提示并返回
     * 3. 获取用户输入的操作命令
     * 4. 根据命令类型获取并验证相应参数：
     *    - setBrightness: 验证亮度值(0-100整数)
     *    - setColor: 验证色温值(2300-7000整数)
     *    - setLocked: 获取布尔状态
     *    - setTemperature: 验证温度值(16.0-32.0小数)
     * 5. 创建新的设备操作并添加到场景中
     *
     * 异常处理：
     * - 对数值参数进行格式和范围验证
     * - 无效命令会提示并终止操作
     */
    public void _addActionToScene(AutomationScene scene, Household h){
        try {
            System.out.print("输入设备ID：");
            int deviceId = sc.nextInt();
            //获取设备
            Device aimDevice = null;
            for (Room r : h.getRooms()) {
                aimDevice = r.findDeviceById(deviceId);
                if (aimDevice != null) break;
            }
            if (aimDevice == null) {
                System.out.println("设备不存在，请重新输入\n");
                return;
            }
            //已经获取到设备，开始获取操作
            System.out.print("输入操作命令（例如powerOn/setTemperature）：");
            String command = sc.next();
            //构建命令
            Command newCommand = CommandMaker.getCommand(command);
            //写入接收者并获取参数
            newCommand.setReceiver(aimDevice);
            //加入场景
            scene.addCommand(newCommand);
        }catch(InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage()+"\n");
        }
    }


}
