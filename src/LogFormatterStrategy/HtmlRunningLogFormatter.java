package LogFormatterStrategy;

import DeviceMange.Device;
import PowerMange.RunningLog;
import UserAndHouseholdMange.Household;
import UserAndHouseholdMange.Room;

import java.text.SimpleDateFormat;


public class HtmlRunningLogFormatter implements RunningLogFormatter {
    /**
     * 格式化家庭信息为HTML格式的运行日志报告
     * @param household 家庭对象，包含房间、设备及运行日志信息
     * @return 返回格式化后的HTML字符串
     */
    @Override
    public String format(Household household) {
        // 设置日期时间格式
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        // 使用StringBuilder构建HTML内容
        StringBuilder html = new StringBuilder();

        // 构建HTML文档头部和基本样式
        html.append("<!DOCTYPE html>\n"); // 标准HTML文档声明
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("\t<style>\n");
        // 设置表格、表头和单元格的边框样式
        html.append("\t\ttable,\n");
        html.append("\t\tth,\n");
        html.append("\t\ttd {\n");
        html.append("\t\t\tborder: 1px solid black;\n");
        html.append("\t\t\tborder-collapse: collapse;\n");
        html.append("\t\t}\n");
        html.append("\t</style>\n");
        html.append("</head>\n");

        // 开始构建HTML正文内容
        html.append("<body>\n");
        // 添加系统标题
        html.append("\t<p>智能家居生态系统\"HomeSphereG\" v3.0</p>\n");
        // 添加家庭基本信息
        html.append("\t<p>householdId：").append(household.getHouseholdId())
                .append("， address：").append(household.getAddress()).append("</p>\n");

        // 创建房间列表的无序列表
        html.append("\t<ul>\n");

        // 遍历家庭中的每个房间
        for (Room room : household.getRooms()) {
            // 添加房间基本信息列表项
            html.append("\t\t<li>roomId：").append(room.getRoomId())
                    .append("， roomName：").append(room.getName()).append("</li>\n");

            // 遍历房间中的每个设备
            for (Device device : room.getDevices()) {
                // 为每个设备创建表格
                html.append("\t\t<table>\n");
                // 添加设备ID和名称行
                html.append("\t\t\t<tr>\n");
                html.append("\t\t\t\t<th>deviceId</th>\n");
                html.append("\t\t\t\t<td>").append(device.getDeviceId()).append("</td>\n");
                html.append("\t\t\t\t<th>deviceName</th>\n");
                html.append("\t\t\t\t<td>").append(device.getName()).append("</td>\n");
                html.append("\t\t\t</tr>\n");

                // 添加运行日志标题行（跨4列）
                html.append("\t\t\t<tr>\n");
                html.append("\t\t\t\t<th colspan=\"4\">runningLogs：</th>\n");
                html.append("\t\t\t</tr>\n");

                // 添加运行日志内容（跨4列）
                html.append("\t\t\t<td colspan=\"4\">\n");
                html.append("\t\t\t\t<ul>\n");
                // 遍历设备的每条运行日志
                for (RunningLog log : device.getRunningLogs()) {
                    html.append("\t\t\t\t\t<li>")
                            .append(sdf.format(log.getDateTime())).append(", ")  // 格式化日期时间
                            .append(log.getEvent()).append(", ")                 // 添加事件信息
                            .append(log.getType()).append(", ")                  // 添加类型信息
                            .append(log.getNote() != null ? log.getNote() : "")  // 处理可能为空的备注
                            .append("</li>\n");
                }
                html.append("\t\t\t\t</ul>\n");
                html.append("\t\t\t</td>\n");

                html.append("\t\t</table>\n");
                // 保持与示例一致的格式，添加闭合标签
                html.append("\t\t</p>\n");
            }

            // 保持与示例一致的格式，添加闭合标签
            html.append("\t\t</p></p>\n");
        }

        // 闭合所有打开的HTML标签
        html.append("\t</ul>\n");
        html.append("</body>\n");
        html.append("</html>");

        return html.toString();
    }
    @Override
    public RunningLogFormatter copy() {
        return new HtmlRunningLogFormatter();
    }

}
