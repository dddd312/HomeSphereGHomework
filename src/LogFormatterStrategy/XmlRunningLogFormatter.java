package LogFormatterStrategy;

import DeviceMange.Device;
import PowerMange.RunningLog;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;

public class XmlRunningLogFormatter implements RunningLogFormatter {
    /**
     * 将家庭信息格式化为XML字符串
     * @param household 家庭对象，包含房间、设备和运行日志等信息
     * @return 格式化后的XML字符串
     * @throws RuntimeException 当XML生成失败时抛出
     */
    @Override
    public String format(Household household) {
        // 设置日期时间格式
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 创建XML文档对象
        Document document = DocumentHelper.createDocument();

        // 创建根节点<household>并设置家庭ID和地址属性
        Element householdElement = document.addElement("household");
        householdElement.addAttribute("householdId", String.valueOf(household.getHouseholdId()));
        householdElement.addAttribute("address", household.getAddress());

        // 创建<rooms>子节点，用于存放所有房间信息
        Element roomsElement = householdElement.addElement("rooms");

        // 遍历家庭中的所有房间
        for (Room room : household.getRooms()) {
            // 为每个房间创建<room>元素并设置房间ID和名称属性
            Element roomElement = roomsElement.addElement("room");
            roomElement.addAttribute("roomId", String.valueOf(room.getRoomId()));
            roomElement.addAttribute("roomName", room.getName());

            // 创建<devices>子节点，用于存放房间内所有设备信息
            Element devicesElement = roomElement.addElement("devices");

            // 遍历房间中的所有设备
            for (Device device : room.getDevices()) {
                // 为每个设备创建<device>元素并设置设备ID和名称属性
                Element deviceElement = devicesElement.addElement("device");
                deviceElement.addAttribute("deviceId", String.valueOf(device.getDeviceId()));
                deviceElement.addAttribute("deviceName", device.getName());

                // 创建<runningLogs>子节点，用于存放设备的所有运行日志
                Element runningLogsElement = deviceElement.addElement("runningLogs");

                // 遍历设备的所有运行日志
                for (RunningLog log : device.getRunningLogs()) {
                    // 为每条日志创建<runningLog>元素并设置相关属性
                    Element logElement = runningLogsElement.addElement("runningLog");
                    logElement.addAttribute("dateTime", sdf.format(log.getDateTime()));  // 格式化日期时间
                    logElement.addAttribute("event", log.getEvent());  // 日志事件
                    logElement.addAttribute("type", log.getType().name());  // 日志类型
                    logElement.addAttribute("note", log.getNote() != null ? log.getNote() : "");  // 日志备注，处理null值
                }
            }
        }

        // 配置XML输出格式
        OutputFormat format = OutputFormat.createPrettyPrint();
        format.setEncoding("UTF-8"); // 设置编码为UTF-8
        format.setIndent("\t"); // 使用制表符缩进
        format.setNewlines(true); // 保留换行

        // 将XML文档转换为字符串
        try (Writer writer = new StringWriter()) {
            XMLWriter xmlWriter = new XMLWriter(writer, format);
            xmlWriter.write(document);
            xmlWriter.flush();
            return writer.toString();
        } catch (Exception e) {
            throw new RuntimeException("生成XML失败", e);
        }
    }
    @Override
    public RunningLogFormatter copy() {
        return new XmlRunningLogFormatter();
    }

}
