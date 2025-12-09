package LogFormatterStrategy;

import DeviceMange.Device;
import PowerMange.RunningLog;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;

import java.text.SimpleDateFormat;
import java.util.List;

public class YamlRunningLogFormatter implements RunningLogFormatter {
    /**
     * 将家庭信息格式化为YAML格式的字符串
     *
     * @param household 家庭对象，包含房间、设备和运行日志等信息
     * @return 返回格式化后的YAML字符串
     */
    @Override
    public String format(Household household) {
        // 创建日期格式化对象，用于格式化日志时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // 使用StringBuilder构建YAML字符串
        StringBuilder yaml = new StringBuilder();

        // 添加家庭基本信息
        yaml.append("householdId: ").append(household.getHouseholdId()).append("\n");
        yaml.append("address: \"").append(household.getAddress()).append("\"\n");

        // 开始处理房间信息
        yaml.append("rooms:\n");
        List<Room> rooms = household.getRooms();
        for (Room room : rooms) {
            // 添加房间基本信息
            yaml.append("  - roomId: ").append(room.getRoomId()).append("\n");
            yaml.append("    roomName: \"").append(room.getName()).append("\"\n");

            // 开始处理设备信息
            yaml.append("    devices:\n");
            List<Device> devices = room.getDevices();
            for (Device device : devices) {
                // 添加设备基本信息
                yaml.append("      - deviceId: ").append(device.getDeviceId()).append("\n");
                yaml.append("        deviceName: \"").append(device.getName()).append("\"\n");

                // 开始处理运行日志
                yaml.append("        runningLogs:\n");
                List<RunningLog> logs = device.getRunningLogs();
                for (RunningLog log : logs) {
                    // 添加日志详细信息
                    yaml.append("          - dateTime: \"").append(sdf.format(log.getDateTime())).append("\"\n");
                    yaml.append("            event: \"").append(log.getEvent()).append("\"\n");
                    yaml.append("            note: \"").append(log.getNote()).append("\"\n");
                    yaml.append("            type: \"").append(log.getType()).append("\"\n");
                }
            }
        }

        return yaml.toString();
    }
    @Override
    public RunningLogFormatter copy() {
        return new YamlRunningLogFormatter();
    }
}
