package DeviceMange;

import java.util.ArrayList;
import java.util.Comparator;


public class Manufacturer {
    /**制造商id*/
    private int manufacturerId;
    /**制造商名称*/
    private String name;
    /**制造商支持的统一协议*/
    private String protocols;
    /**制造商生产的设备列表*/
    private final ArrayList<Device> devices =  new ArrayList<Device>();

    /**
     * 构造方法，用于创建制造商对象
     *
     * @param manufacturerId 制造商的唯一标识ID
     * @param name 制造商的名称
     * @param protocols 制造商支持的统一协议
     */
    public Manufacturer(int manufacturerId, String name, String protocols) {
        this.manufacturerId = manufacturerId;
        this.name = name;
        this.protocols = protocols;
    }

    //get和set
    /**
     * 获取制造商的唯一标识ID
     * @return 制造商的ID值
     */
    public int getManufacturerId() {
        return manufacturerId;
    }
    /**
     * 获取制造商的名称
     * @return 制造商的名称字符串
     */
    public String getName() {
        return name;
    }
    /**
     * 获取制造商支持的统一协议
     * @return 制造商支持的协议字符串
     */
    public String getProtocols() {
        return protocols;
    }

    /**
     * 设置制造商支持的统一协议
     * 如果传入的协议为null或空字符串，则不做任何修改
     * @param protocols 要设置的新协议字符串
     */
    public void setProtocols(String protocols) {
        if (protocols==null || protocols.isEmpty()) return;
        this.protocols = protocols;
    }

    /**
     * 获取该制造商生产的所有设备列表
     * @return 包含该制造商所有设备的ArrayList集合，按设备ID排序
     */
    public ArrayList<Device> getDevices() {
        return devices;
    }
    /**
     * 向制造商设备列表中添加新设备，并保持列表按设备ID排序
     *
     * @param device 要添加的设备对象，如果为null则不执行添加操作
     */
    public void addDevice(Device device) {
        // 检查设备是否为null，避免空指针异常
        if (device==null) return;

        // 将设备添加到设备列表中
        devices.add(device);

        // 创建比较器用于设备排序
        Comparator<Device> c = new Comparator<Device>() {
            /**
             * 比较两个设备的ID大小
             * @param d1 第一个设备对象
             * @param d2 第二个设备对象
             * @return 比较结果：1表示d1的ID大于d2，-1表示d1的ID小于d2
             */
            @Override
            public int compare(Device d1, Device d2) {
                if (d1.getDeviceId()>d2.getDeviceId()) {
                    return 1;
                }else{
                    return -1;
                }
            }
        };

        // 使用比较器对设备列表进行排序
        devices.sort(c);
    }
    /**
     * 从制造商设备列表中移除指定的设备
     * 如果找到与参数相等的设备对象，则从列表中移除该设备
     * 注意：该方法使用equals方法比较设备对象，只会移除第一个匹配的设备
     *
     * @param d 要移除的设备对象，如果为null则不会执行任何操作
     */
    public void removeDevice(Device d) {
        // 遍历设备列表查找匹配的设备
        for (Device device : devices) {
            // 检查当前设备是否与要移除的设备相等
            if (device.equals(d)){
                // 从列表中移除匹配的设备
                devices.remove(device);
                // 找到并移除第一个匹配项后立即退出循环
                break;
            }
        }
    }


}
