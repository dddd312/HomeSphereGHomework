package LogFormatterStrategy;

import DeviceMange.Device;
import PowerMange.RunningLog;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;

import java.text.SimpleDateFormat;
import java.util.List;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;

public class JsonRunningLogFormatter implements RunningLogFormatter {
    /**
     * 将家庭信息格式化为JSON字符串
     * @param household 家庭对象，包含房间、设备和运行日志等信息
     * @return 格式化后的JSON字符串
     */
    @Override
    public String format(Household household) {
        // 创建日期格式化器，用于统一格式化日志时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 创建根JSON对象，用于存储整个家庭的数据结构
        JSONObject root = new JSONObject();

        // 添加家庭基本信息到根对象
        root.put("householdId", household.getHouseholdId()); // 家庭ID
        root.put("address", household.getAddress()); // 家庭地址

        // 准备构建房间信息数组
        JSONArray roomsArray = new JSONArray();
        List<Room> rooms = household.getRooms();

        // 遍历每个房间
        for (Room room : rooms) {
            // 创建房间JSON对象
            JSONObject roomObj = new JSONObject();
            roomObj.put("roomId", room.getRoomId()); // 房间ID
            roomObj.put("roomName", room.getName()); // 房间名称

            // 准备构建设备信息数组
            JSONArray devicesArray = new JSONArray();
            List<Device> devices = room.getDevices();

            // 遍历房间中的每个设备
            for (Device device : devices) {
                // 创建设备JSON对象
                JSONObject deviceObj = new JSONObject();
                deviceObj.put("deviceId", device.getDeviceId()); // 设备ID
                deviceObj.put("deviceName", device.getName()); // 设备名称

                // 准备构建运行日志数组
                JSONArray logsArray = new JSONArray();
                List<RunningLog> logs = device.getRunningLogs();

                // 遍历设备的每条运行日志
                for (RunningLog log : logs) {
                    // 创建日志JSON对象
                    JSONObject logObj = new JSONObject();
                    logObj.put("dateTime", sdf.format(log.getDateTime())); // 日志时间
                    logObj.put("event", log.getEvent()); // 事件描述
                    logObj.put("note", log.getNote()); // 备注信息
                    logObj.put("type", log.getType()); // 日志类型

                    logsArray.add(logObj); // 将日志对象添加到日志数组
                }

                deviceObj.put("runningLogs", logsArray); // 将日志数组添加到设备对象
                devicesArray.add(deviceObj); // 将设备对象添加到设备数组
            }

            roomObj.put("devices", devicesArray); // 将设备数组添加到房间对象
            roomsArray.add(roomObj); // 将房间对象添加到房间数组
        }

        root.put("rooms", roomsArray); // 将房间数组添加到根对象

        // 将整个JSON结构转换为字符串并返回
        return JSON.toJSONString(root);
    }
    @Override
    public RunningLogFormatter copy() {
        return new JsonRunningLogFormatter();
    }

}
