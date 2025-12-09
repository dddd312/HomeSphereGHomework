package HomeSphereG;

import AutomaticationAndScene.AutomationScene;
import DeviceMange.AirConditioner;
import DeviceMange.Device;
import DeviceMange.LightBulb;
import DeviceMange.Manufacturer;
import FileAction.WriteAction.FileWriterCilent;
import LogFormatterStrategy.LogFormatterStrategy;
import MyException.InvalidUserException;
import ParseAction.*;
import PowerMange.EnergyReporting;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;
import UserAndHouseholdMange.User;
import MyTools.IdGenerater;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;


public class HomeSphereSystem {
    /**单例实例*/
    private volatile static HomeSphereSystem instance;
    /**用户列表*/
    private final ArrayList<User> users =  new ArrayList<>();
    /**家庭列表*/
    private final ArrayList<Household> households = new ArrayList<>();
    /**生产商列表*/
    private final ArrayList<Manufacturer> manufacturers = new ArrayList<>();
    /**管理员*/
    private final User admin;
    /**当前用户*/
    private User currentUser;

    public static final String SUPER_USER_NAME = "admin";
    public static final String MANAGE_USER_ROLE = "admin";
    public final String LOGSDIR = "src/logfiles/";

    /**
     * 构造方法，初始化家庭智能系统
     * 1. 创建默认管理员账户
     * 2. 将管理员添加到用户列表
     * 3. 初始化当前用户为空
     */
    private HomeSphereSystem(){
        admin = new User(0, SUPER_USER_NAME, "admin",
                "管理员", "12345678901");
        users.add(admin);
        currentUser = null;
    }
    /**
     * 获取HomeSphereSystem的单例实例
     * <p>采用双重检查锁定(Double-Checked Locking)模式实现线程安全的单例</p>
     *
     * @return HomeSphereSystem的单例实例
     *
     * @implNote 实现细节：
     * 1. 第一次检查instance是否为null，避免不必要的同步
     * 2. 同步块内进行第二次检查，确保只有一个线程能创建实例
     * 3. 使用volatile修饰instance，保证多线程环境下的可见性
     */
    public  static  HomeSphereSystem getInstance(){
        if(instance == null){
            synchronized(HomeSphereSystem.class){
                if(instance == null) {
                    instance = new HomeSphereSystem();
                }
            }
        }
        return instance;
    }

    /**
     * 获取当前登录用户
     * @return 当前登录的用户对象，如果未登录则返回null
     */
    public User getCurrentUser(){
        return currentUser;
    }
    /**
     * 设置当前登录用户
     * @param currentUser 要设置为当前登录状态的用户对象
     */
    public void setCurrentUser(User currentUser){
        this.currentUser = currentUser;
    }

    /**
     * 用户登录方法
     * @param loginName 登录用户名，不能为空
     * @param loginPassword 登录密码
     */
    public void login(String loginName, String loginPassword) throws InvalidUserException {
        // 检查登录名是否为空
        if (loginName == null || loginName.isEmpty()) {
            System.out.println("loginName can not be null\n");
            return;
        }

        // 遍历用户列表进行验证
        for (User user : users) {
            // 检查用户名和密码是否匹配
            if (user.getLoginName().equals(loginName) &&
                    user.getLoginPassword().equals(loginPassword)) {
                // 登录成功，设置当前用户
                currentUser = user;
                System.out.println("User " + loginName + " logged in.\n");
                return;
            }
        }
        // 未找到匹配用户，登录失败
        throw new InvalidUserException("登陆失败，用户名或密码错误。");
    }
    /**
     * 用户注销方法
     * 1. 检查当前是否已处于未登录状态
     * 2. 如果是未登录状态，提示"已经处于退出状态"
     * 3. 如果是已登录状态，将currentUser设为null完成注销
     */
    public void logoff(){
        // 检查当前用户是否已经是未登录状态
        if(currentUser == null){
            System.out.println("已经处于退出状态。");
            return;
        }
        // 将当前用户设为null，完成注销操作
        currentUser = null;
    }
    /**
     * 注册新用户
     * @param loginName 登录用户名，不能为空
     * @param loginPassword 登录密码，不能为空
     * @param userName 用户真实姓名
     * @param phoneNumber 用户手机号码
     * @return 返回新创建的用户对象
     */
    public User register(String loginName, String loginPassword, String userName,
                         String phoneNumber){
        //获取当前User id
        List<Integer> nowIds = users.stream().map(User::getUserId).collect(Collectors.toList());

        // 创建新用户对象
        User  newUser = new User(IdGenerater.generateId(nowIds), loginName, loginPassword,
                userName, phoneNumber);
        //向列表中添加新用户
        this.users.add(newUser);

        return newUser;
    }

    /**
     * 根据用户ID删除用户
     * @param userId 要删除的用户ID，必须大于0才会执行删除操作
     */
    public void removeUser(int userId){
        // 检查用户ID是否有效，小于等于0的ID不处理
        if(userId<=0) return;
        // 使用removeIf方法删除匹配的用户
        users.removeIf(user -> user.getUserId() == userId);
    }
    /**
     * 根据用户ID查找用户
     * @param userId 要查找的用户ID，小于0的值将被视为无效
     * @return 如果找到匹配的用户则返回用户对象，否则返回null
     */
    public User findUserById(int userId){
        // 检查用户ID是否有效
        if(userId<0) return null;

        // 遍历用户列表查找匹配的用户
        for(User user : users){
            if(user.getUserId() == userId){
                return user;
            }
        }

        // 未找到匹配用户返回null
        return null;
    }
    /**
     * 获取系统中所有用户的列表
     * @return 包含所有用户的ArrayList集合，返回的是用户列表的引用而非副本
     */
    public List<User> getUsers(){
        return users;
    }

    /**
     * 添加新家庭到系统
     * @param address 家庭地址信息，不能为空
     * @return 新创建的家庭对象
     */
    public Household addHousehold(String address){
        // 创建新家庭对象
        //获取Id列表
        List<Integer> nowIds = households.stream().map(Household::getHouseholdId).collect(Collectors.toList());
        Household  newHousehold = new Household(IdGenerater.generateId(nowIds), address);
        // 将新家庭添加到家庭列表
        households.add(newHousehold);
        return newHousehold;
    }
    /**
     * 根据家庭ID删除家庭
     * @param householdId 要删除的家庭ID，必须大于等于0才会执行删除操作
     */
    public void removeHousehold(int householdId){
        // 检查家庭ID是否有效，小于0的ID不处理
        if(householdId<0) return;
        // 使用removeIf方法删除匹配的家庭
        households.removeIf(household -> household.getHouseholdId() == householdId);
    }
    /**
     * 根据家庭ID查找家庭
     * @param householdId 要查找的家庭ID，小于0的值将被视为无效
     * @return 如果找到匹配的家庭则返回家庭对象，否则返回null
     */
    public Household findHouseholdById(int householdId){
        // 检查家庭ID是否有效
        if(householdId<0) return null;

        // 遍历家庭列表查找匹配的家庭
        for(Household household : households){
            if(household.getHouseholdId() == householdId){
                return household;
            }
        }

        // 未找到匹配家庭返回null
        return null;
    }
    /**
     * 获取系统中所有家庭的列表
     * @return 包含所有家庭的ArrayList集合，返回的是家庭列表的引用而非副本
     */
    public List<Household> getHouseholds(){
        return households;
    }

    /**
     * 根据家庭ID列出该家庭下的所有设备
     * @param householdId 要查询的家庭ID，小于0的值将被视为无效
     */
    public void listDevicesByHousehold(int householdId){
        // 检查家庭ID是否有效
        if(householdId<0) return;

        // 遍历家庭列表查找匹配的家庭
        for(Household household : households){
            // 找到匹配的家庭ID后，调用该家庭的列出所有设备方法
            if(household.getHouseholdId() == householdId){
                household.listAllDevices();
                return;
            }
        }
    }
    /**
     * 根据家庭ID列出该家庭下的所有自动化场景
     * @param householdId 要查询的家庭ID，小于0的值将被视为无效
     */
    public void listAutoScenesByHousehold(int householdId){
        // 检查家庭ID是否有效
        if(householdId<0) return;

        // 遍历所有家庭查找匹配的家庭ID
        for(Household household : households){
            if(household.getHouseholdId() == householdId){
                // 遍历该家庭的所有自动化场景并打印
                for(AutomationScene autoScene : household.getAutoScenes()){
                    System.out.println(autoScene.toString());
                }
            }
        }
    }

    /**
     * 显示指定家庭在指定时间范围内的能耗报告
     * @param householdId 家庭ID，小于0的值将被视为无效
     * @param startTime 开始时间，不能为null
     * @param endTime 结束时间，不能为null
     * @throws IllegalStateException 如果时间参数为null或开始时间晚于结束时间
     */
    public void displayEnergyReportings(int householdId, Date startTime, Date endTime){
        // 检查家庭ID是否有效
        if(householdId<0) return;

        // 检查时间参数有效性
        if(startTime == null || endTime == null){
            throw new IllegalStateException("startTime and endTime can not be null");
        }
        if(startTime.after(endTime)){
            throw new IllegalStateException("startTime must be before endTime");
        }

        // 查找目标家庭
        Household aimH = null;
        for(Household household : households){
            if(household.getHouseholdId() == householdId){
                aimH = household;
                break;
            }
        }

        // 未找到家庭处理
        if(aimH == null){
            System.out.println("找不到指定家庭。");
            return;
        }

        // 初始化总能耗
        double total = 0;

        // 检查家庭是否有房间
        if(aimH.getRooms().isEmpty()) return;

        // 遍历每个房间计算能耗
        for(Room room : aimH.getRooms()){
            double roomTotal = 0;

            // 跳过没有设备的房间
            if(room.getDevices().isEmpty()) continue;

            // 计算房间内每个设备的能耗
            for(Device device : room.getDevices()){
                // 处理空调设备
                if(device instanceof AirConditioner){
                    EnergyReporting ac = (AirConditioner)device;
                    roomTotal += ac.getReport(startTime, endTime);
                }
                // 处理灯泡设备
                else if(device instanceof LightBulb){
                    EnergyReporting lb = (LightBulb)device;
                    roomTotal += lb.getReport(startTime, endTime);
                }
            }

            // 输出房间能耗
            System.out.println("房间"+room.getRoomId()+"的能耗为："+roomTotal);
            total += roomTotal;
        }

        // 输出家庭总能耗
        System.out.println("家庭"+aimH.getHouseholdId()+"的能耗为："+total);
    }

    /**
     * 手动触发指定家庭中的指定自动化场景
     * @param householdId 家庭ID，小于0的值将被视为无效
     * @param sceneId 场景ID，小于0的值将被视为无效
     */
    public void manualTrigSceneById(int householdId, int sceneId){
        // 检查家庭ID和场景ID是否有效
        if(householdId<0 || sceneId<0) return;

        // 查找目标家庭
        Household aimH = null;
        for(Household household : households){
            if(household.getHouseholdId() == householdId){
                aimH = household;
                break;
            }
        }

        // 未找到家庭处理
        if(aimH == null){
            System.out.println("找不到指定家庭。");
            return;
        }

        // 查找目标场景
        AutomationScene aimS = null;
        // 检查家庭是否有自动化场景
        if(aimH.getAutoScenes().isEmpty()) return;

        // 遍历家庭的所有自动化场景
        for(AutomationScene autoScene : aimH.getAutoScenes()){
            if(autoScene.getSceneld() == sceneId){
                aimS = autoScene;
                break;
            }
        }

        // 未找到场景处理
        if(aimS == null){
            System.out.println("找不到指定场景。");
            return;
        }

        // 手动触发找到的场景
        aimS.manualTrig();
    }
    /**
     * 按指定策略生成日志文件
     * <p>该方法允许用户选择不同的日志格式策略，生成对应格式的日志文件</p>
     *
     * @param h 要生成日志的家庭对象，不能为null
     *
     * @implNote 方法执行流程：
     * 1. 提示用户选择日志格式策略（JSON/HTML/XML/YAML）
     * 2. 使用策略模式生成对应格式的日志字符串
     * 3. 将生成的日志字符串写入到指定路径的文件中
     *
     * @throws InputMismatchException 当用户输入的不是预期格式时抛出
     * @throws IllegalArgumentException 当策略选择无效时抛出
     * @throws IllegalStateException 当文件写入失败时抛出
     */
    public String generateLogFile(Household h, String strategy){
        try {


            // 使用策略模式生成日志字符串
            LogFormatterStrategy logFormatter = new LogFormatterStrategy();
            logFormatter.setStrategy(strategy);
            String aimString =logFormatter.invokeStrategy(h);
            System.out.println(aimString);

            // 构建文件路径并写入日志文件
            String path = LOGSDIR + h.getHouseholdId()+"RunningLogs";
            FileWriterCilent.getFileWriter(strategy).writeFile(path, aimString);
            return aimString;

        }catch (InputMismatchException e){
            System.out.println("ID输入格式错误，请输入整形\n");
            return null;
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            return null;
        }catch (IllegalStateException e){
            System.out.println(e.getMessage());
            return null;
        }
    }

    //厂商相关
    public void addManufacturer(Manufacturer m){
        if(m==null) return;
        manufacturers.add(m);
    }
    public void removeManufacturer(Manufacturer m){
        if(m==null) return;
        manufacturers.remove(m);
    }
    public Manufacturer findManufacturerById(int manufacturerId){
        if(manufacturerId<0) return null;
        for(Manufacturer manufacturer : manufacturers){
            if(manufacturer.getManufacturerId() == manufacturerId){
                return manufacturer;
            }
        }
        return null;
    }
    public List<Manufacturer> getManufacturers(){
        return manufacturers;
    }
    public void initFromFile(){
        try(FileReader is = new FileReader("init/household.dat");
            BufferedReader bw = new BufferedReader(is)) {
            //读取每行
            String line;
            while((line =  bw.readLine()) != null){
                if(line.startsWith("Household")){
                    new ParseStrategy(new HouseholdStrategy()).loadObject(line,this);
                } else if (line.startsWith("User")) {
                    new ParseStrategy(new UserStrategy()).loadObject(line,this);
                } else if (line.startsWith("Membership")) {
                    new ParseStrategy(new MembershipStrategy()).loadObject(line,this);
                } else if (line.startsWith("Room")) {
                    new ParseStrategy(new RoomStrategy()).loadObject(line,this);
                } else if (line.startsWith("Manufacturer")) {
                    new ParseStrategy(new ManufacturerStrategy()).loadObject(line,this);
                } else if (line.startsWith("AirConditioner")) {
                    new ParseStrategy(new AirConditionerStrategy()).loadObject(line,this);
                } else if (line.startsWith("LightBulb")) {
                    new ParseStrategy(new LightBulbStrategy()).loadObject(line,this);
                } else if (line.startsWith("SmartLock")) {
                    new ParseStrategy(new SmartLockStrategy()).loadObject(line,this);
                } else if (line.startsWith("AutomationScene")) {
                    new ParseStrategy(new AutomationSceneStrategy()).loadObject(line,this);
                }
            }

        }catch (IOException e){
            e.printStackTrace();
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }catch (InputMismatchException e){
            System.out.println("初始化文件ID格式错误！");
        }
    }
}





