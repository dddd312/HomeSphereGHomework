package UserAndHouseholdMange;

import AutomaticationAndScene.AutomationScene;
import DeviceMange.Device;
import MyException.NotAdminException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

public class Household {
    /**家庭id*/
    private int householdId;
    /**家庭地址*/
    private String address;
    /**成员信息列表*/
    private final ArrayList<Membership> memberships = new ArrayList<>();
    /**房间列表*/
    private final ArrayList<Room> rooms = new ArrayList<>();
    /**自动化场景列表*/
    private final ArrayList<AutomationScene> autoScenes = new ArrayList<>();

    /**
     * 构造方法 - 创建一个新的家庭实例
     *
     * @param householdId 家庭的唯一标识ID，用于区分不同家庭
     * @param address 家庭地址信息，描述家庭所在位置
     *
     * 说明：构造方法会初始化家庭的基本信息，包括家庭ID和地址。
     * 创建家庭对象时，成员列表、房间列表和自动化场景列表会被自动初始化为空列表。
     */
    public Household(int householdId, String address){
        this.householdId = householdId;
        this.address = address;
    }

    /**
     * 获取家庭ID
     *
     * @return 当前家庭的唯一标识ID
     *
     * 说明：此方法用于获取家庭对象的唯一标识符，
     * 该ID在系统中用于区分不同的家庭实例。
     */
    public int getHouseholdId(){
        return householdId;
    }
    /**
     * 获取家庭地址
     *
     * @return 当前家庭的地址字符串
     *
     * 说明：此方法用于获取家庭对象的地址信息，
     * 该地址描述了家庭所在的具体位置。
     */
    public String getAddress(){
        return address;
    }
    /**
     * 设置家庭ID
     *
     * @param householdId 要设置的家庭唯一标识ID
     *
     * 说明：此方法用于更新家庭对象的唯一标识符，
     * 该ID在系统中用于区分不同的家庭实例。
     * 注意：修改家庭ID可能会影响系统中与该家庭相关的其他数据关联。
     */
    public void setHouseholdId(int householdId){
        this.householdId = householdId;
    }
    /**
     * 设置家庭地址
     *
     * @param address 要设置的家庭地址字符串
     *
     * 说明：此方法用于更新家庭对象的地址信息。
     * 如果传入的地址为null或空字符串，则不会进行任何修改，
     * 以保证地址数据的有效性。
     */
    public void setAddress(String address){
        if(address == null || address.isEmpty()) return;
        this.address = address;
    }
    //User相关
    /**
     * 添加用户到家庭成员列表
     *
     * @param user 要添加的用户对象，不能为null
     * @param role 用户在该家庭中的角色/身份
     *
     * 说明：此方法用于将用户添加到当前家庭的成员列表中。
     * 方法会创建一个新的Membership对象，记录用户的加入日期、角色信息，
     * 如果传入的用户对象为null，则方法直接返回不做任何操作。
     */
    public void addUser(User user, String role){
        // 检查用户对象是否为空
        if(user == null) return;

        // 创建新的成员关系记录，包含当前日期、角色、用户和家庭信息
        Date joinDate = new Date();
        Membership newMembership = new Membership(joinDate, role, user, this);

        // 将新成员关系添加到家庭的成员列表中
        memberships.add(newMembership);

        // 同时在用户对象中添加对应的成员关系，保持双向关联
        user.addMembership(newMembership);
    }
    /**
     * 从家庭中移除用户
     *
     * @param user 要移除的用户对象，不能为null
     *
     * 说明：此方法用于从当前家庭中移除指定的用户。
     * 方法会执行双向同步删除操作：
     * 1. 从家庭的成员列表中移除与该用户相关的成员关系
     * 2. 从用户的成员关系列表中移除与该家庭相关的成员关系
     * 如果传入的用户对象为null，则方法直接返回不做任何操作。
     */
    public void removeUser(User user){
        if(user == null) return;
        //同步删除
        memberships.removeIf(membership -> membership.getUser().equals(user));
        user.getMemberships().removeIf(membership -> membership.getHousehold().equals(this));
    }
    /**
     * 获取家庭成员关系列表
     *
     * @return 包含所有家庭成员关系的ArrayList集合
     *
     * 说明：此方法返回当前家庭的所有成员关系(Membership)列表，
     * 每个Membership对象记录了用户加入家庭的日期、角色等信息。
     */
    public ArrayList<Membership> getMemberships(){
        return memberships;
    }
    /**
     * 内部方法 - 添加成员关系到家庭成员的列表
     *
     * @param membership 要添加的成员关系对象，不能为null
     *
     * 说明：此方法是用于内部操作的辅助方法，直接将成员关系对象添加到家庭的成员列表中。
     * 方法会先检查传入的成员关系对象是否为null，
     * 如果为null则直接返回不做任何操作，
     * 否则将成员关系添加到家庭的成员列表中。
     * 注意：此方法不会维护用户对象中的成员关系列表，仅用于内部操作。
     */
    public void _addMembership(Membership membership){
        if(membership==null) return;
        memberships.add(membership);
    }
    //Room相关
    /**
     * 添加房间到家庭房间列表
     *
     * @param room 要添加的房间对象，不能为null
     *
     * 说明：此方法用于将房间对象添加到当前家庭的房间列表中。
     * 方法会先检查传入的房间对象是否为null，
     * 如果为null则直接返回不做任何操作，
     * 否则将房间添加到家庭的房间列表中。
     */
    public void addRoom(Room room){
        if(room == null) return;
        rooms.add(room);
    }
    /**
     * 根据房间ID从家庭中移除房间
     *
     * @param roomId 要移除的房间ID，必须为非负数
     *
     * 说明：此方法用于从家庭的房间列表中移除指定ID的房间。
     * 方法首先检查传入的房间ID是否为负数，
     * 如果是负数则直接返回不做任何操作，
     * 否则使用removeIf方法移除所有匹配的房间ID。
     */
    public void removeRoom(int roomId){
        if(roomId<0) return;
        rooms.removeIf(room -> room.getRoomId() == roomId);
    }
    /**
     * 获取家庭中的所有房间列表
     *
     * @return 包含家庭所有房间的ArrayList集合
     *
     * 说明：此方法返回当前家庭的所有房间对象列表，
     * 每个Room对象包含了房间的详细信息。
     */
    public ArrayList<Room> getRooms(){
        return rooms;
    }
    /**
     * 根据房间ID查找家庭中的房间
     *
     * @param roomId 要查找的房间ID，必须为非负数
     * @return 如果找到匹配的房间则返回对应的Room对象，否则返回null
     *
     * 说明：此方法用于在当前家庭的房间列表中查找指定ID的房间。
     * 方法首先检查传入的房间ID是否为负数，
     * 如果是负数则直接返回null，
     * 否则遍历房间列表查找匹配的房间ID。
     * 如果找到匹配的房间则返回该房间对象，
     * 如果遍历完所有房间仍未找到则返回null。
     */
    public Room findRoomById(int roomId){
        if(roomId<0) return null;
        for(Room room : rooms){
            if(room.getRoomId()==roomId){
                return room;
            }
        }
        return null;
    }


    /**
     * 添加自动化场景到家庭场景列表
     *
     * @param autoScene 要添加的自动化场景对象，不能为null
     *
     * 说明：此方法用于将自动化场景对象添加到当前家庭的自动化场景列表中。
     * 方法会先检查传入的自动化场景对象是否为null，
     * 如果为null则直接返回不做任何操作，
     * 否则将场景添加到家庭的自动化场景列表中。
     */
    public void addAutoScene(AutomationScene autoScene){
        if(autoScene == null) return;
        autoScenes.add(autoScene);
    }
    /**
     * 根据场景ID从家庭中移除自动化场景
     *
     * @param aceneId 要移除的自动化场景ID，必须为非负数
     *
     * 说明：此方法用于从家庭的自动化场景列表中移除指定ID的场景。
     * 方法首先检查传入的场景ID是否为负数，
     * 如果是负数则直接返回不做任何操作，
     * 否则使用removeIf方法移除所有匹配的场景ID。
     */
    public void removeAutoScene(int aceneId){
        if(aceneId<0) return;
        autoScenes.removeIf(autoScene -> autoScene.getSceneld() == aceneId);
    }
    /**
     * 获取家庭中的所有自动化场景列表
     *
     * @return 包含家庭所有自动化场景的ArrayList集合
     *
     * 说明：此方法返回当前家庭的所有自动化场景对象列表，
     * 每个AutomationScene对象包含了自动化场景的详细信息。
     */
    public ArrayList<AutomationScene> getAutoScenes(){
        return autoScenes;
    }
    /**
     * 根据场景ID查找家庭中的自动化场景
     *
     * @param sceneId 要查找的自动化场景ID，必须为非负数
     * @return 如果找到匹配的场景则返回对应的AutomationScene对象，否则返回null
     *
     * 说明：此方法用于在当前家庭的自动化场景列表中查找指定ID的场景。
     * 方法首先检查传入的场景ID是否为负数，
     * 如果是负数则直接返回null，
     * 否则遍历自动化场景列表查找匹配的场景ID。
     * 如果找到匹配的场景则返回该场景对象，
     * 如果遍历完所有场景仍未找到则返回null。
     */
    public AutomationScene findAutoSceneById(int sceneId){
        if(sceneId<0) return null;
        for(AutomationScene autoScene : autoScenes){
            if(autoScene.getSceneld()==sceneId){
                return autoScene;
            }
        }
        return null;
    }

    /**
     * 获取家庭中所有房间的设备列表
     *
     * @return 包含家庭所有设备的List集合，如果没有设备则返回空列表
     *
     * 说明：此方法用于收集当前家庭中所有房间的所有设备。
     * 方法会遍历家庭的每个房间，然后遍历每个房间中的设备，
     * 将所有设备添加到一个统一的列表中返回。
     * 如果家庭没有房间或所有房间都没有设备，则返回空列表。
     */
    public List<Device> listAllDevices(){
        // 初始化设备列表
        final ArrayList<Device> devices = new ArrayList<>();
        // 如果家庭没有房间，直接返回空列表
        if(rooms.isEmpty()) return devices;

        // 遍历每个房间
        for(Room room : rooms){
            // 如果房间没有设备，跳过该房间
            if(room.getDevices().isEmpty()) continue;
            // 将房间中的每个设备添加到总设备列表
            for(Device device : room.getDevices()){
                devices.add(device);
            }
        }
        return devices;
    }
    /**
     * 检查指定用户是否为当前家庭的管理员
     *
     * @param userId 要检查的用户ID
     * @throws NotAdminException 当用户不是管理员时抛出异常，包含错误提示信息
     *
     * 说明：此方法用于验证用户是否具有当前家庭的管理权限。
     * 方法首先检查是否为超级管理员(userId=0)，
     * 如果是则直接通过验证；
     * 否则遍历家庭成员关系，查找匹配的用户ID且角色为"admin"的成员；
     * 如果未找到符合条件的成员，则抛出NotAdminException异常。
     * 注意：超级管理员(userId=0)拥有所有家庭的管理权限。
     */
    public void isAdminUser(int userId) throws NotAdminException {
        //超级管理员
        if(userId==0)return;
        //家庭管理员
        for(Membership membership : memberships){
            if(membership.getUser().getUserId() == userId && membership.getRole().equals("admin")){
                return;
            }
        }
        //非管理员
        throw new NotAdminException("非管理员用户");
    }



    /**
     * 重写equals方法，用于比较两个Household对象是否相等
     *
     * @param o 要比较的对象，可以是任意类型
     * @return 如果比较的是同一个对象返回true；
     *         如果比较的不是Household类型返回false；
     *         否则比较两个Household对象的householdId是否相同
     *
     * 说明：此方法用于判断两个家庭对象是否代表同一个家庭，
     * 基于家庭ID(householdId)进行比较。
     * 方法首先检查是否是同一对象引用，然后检查类型是否匹配，
     * 最后比较两个家庭对象的ID是否相同。
     */
    @Override
    public boolean equals(Object o){
        // 检查是否是同一对象引用
        if(this == o) return true;
        // 检查对象类型是否为Household或其子类
        if(!(o instanceof Household)) return false;
        // 类型转换后比较家庭ID
        Household t = (Household) o;
        return this.householdId == t.householdId;
    }
    @Override
    public String toString(){
        return "Household{" +
                "householdId=" + householdId +
                ", address='" + address + '\'' +
                '}';
    }

}
