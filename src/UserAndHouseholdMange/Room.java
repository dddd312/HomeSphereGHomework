package UserAndHouseholdMange;

import DeviceMange.Device;

import java.util.ArrayList;


public class Room {
    /**房间id*/
    private int roomId;
    /**房间名*/
    private String name;
    /**面积*/
    private double area;
    /**设备列表*/
    private final ArrayList<Device> devices = new ArrayList<Device>();


    /**
     * 房间类构造函数
     * @param roomId 房间ID，必须为非负数
     * @param name 房间名称，不能为null或空字符串
     * @param area 房间面积，必须为正数
     * @throws IllegalStateException 当roomId为负数或area为非正数时抛出异常
     */
    public Room(int roomId, String name, double area){
        // 检查房间ID是否为负数
        if(roomId < 0){
            throw new IllegalStateException("roomId must be non-negative");
        }
        // 检查房间面积是否为非负数
        if(area<=0){
            throw new IllegalStateException("area must be positive");
        }
        // 初始化房间属性
        this.roomId = roomId;
        this.name = name;
        this.area = area;
    }

    /**
     * 获取房间ID
     * @return 返回当前房间的ID值
     */
    public int getRoomId(){
        return roomId;
    }
    /**
     * 获取房间名称
     * @return 返回当前房间的名称字符串
     */
    public String getName(){
        return name;
    }
    /**
     * 获取房间面积
     * @return 返回当前房间的面积值，单位为平方米
     */
    public double getArea(){
        return area;
    }

    /**
     * 设置房间ID
     * @param roomId 要设置的新房间ID，必须为非负数
     *               (如果参数为负数，则不会执行设置操作)
     */
    public void setRoomId(int roomId){
        if (roomId < 0 ) return;  // 检查ID是否为负数，是则直接返回不执行设置
        this.roomId = roomId;     // 设置新的房间ID
    }
    /**
     * 设置房间名称
     * @param name 要设置的新房间名称，不能为null或空字符串
     *             (如果参数为null或空字符串，则不会执行设置操作)
     */
    public void setName(String name){
        if (name == null || name.isEmpty()) return;
        this.name = name;
    }
    /**
     * 设置房间面积
     * @param area 要设置的新房间面积，必须为正数
     *             (如果参数小于等于0，则不会执行设置操作)
     */
    public void setArea(double area){
        if (area <= 0 ) return;
        this.area = area;
    }

    /**
     * 重写equals方法，用于比较两个Room对象是否相等
     * @param o 要比较的对象，可以是任意类型
     * @return 返回比较结果：
     *         true - 当两个对象引用相同或都是Room类型且roomId相等时
     *         false - 当对象为null、不是Room类型或roomId不相等时
     */
    @Override
    public boolean equals(Object o){
        // 检查是否是同一个对象引用
        if(this == o) return true;
        // 检查对象是否为null或不是Room类型
        if(!(o instanceof Room)) return false;
        // 类型转换
        Room t = (Room) o;
        // 比较两个房间的ID是否相同
        return this.roomId == t.roomId;
    }

    /**
     * 向房间中添加设备
     * @param device 要添加的设备对象，不能为null
     *               (如果参数为null，则不会执行添加操作)
     */
    public void addDevice(Device device){
        // 检查设备对象是否为null
        if (device == null) return;
        // 将设备添加到设备列表中
        this.devices.add(device);
    }
    /**
     * 从房间中移除指定ID的设备
     * @param deviceId 要移除的设备ID，必须为非负数
     *                (如果参数为负数，则不会执行移除操作)
     */
    public boolean removeDevice(int deviceId){
        // 检查设备ID是否为负数
        if(deviceId<0) return false;
        // 使用removeIf方法移除匹配ID的设备
        return devices.removeIf(device -> device.getDeviceId() == deviceId);
    }
    /**
     * 根据设备ID查找房间中的设备
     * @param deviceId 要查找的设备ID，必须为非负数
     * @return 返回找到的设备对象：
     *         当找到匹配ID的设备时 - 返回对应的Device对象
     *         当未找到匹配设备或deviceId为负数时 - 返回null
     */
    public Device findDeviceById(int deviceId) {
        // 检查设备ID是否为负数，是则直接返回null
        if(deviceId<0) return null;

        // 遍历房间中的所有设备
        for(Device device : devices){
            // 检查当前设备的ID是否与目标ID匹配
            if(device.getDeviceId()==deviceId){
                return device;  // 找到匹配设备，立即返回
            }
        }
        // 遍历结束未找到匹配设备，返回null
        return null;
    }
    /**
     * 获取房间内的所有设备列表
     * @return 返回包含房间内所有设备的ArrayList集合
     */
    public ArrayList<Device> getDevices() {
        return devices;
    }
}
