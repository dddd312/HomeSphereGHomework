import AutomaticationAndScene.AutomationScene;
import HomeSphereG.*;
import UserAndHouseholdMange.*;
import DeviceMange.*;
import ParseAction.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class HomeSphereGUI extends JFrame {
    // 系统实例
    private HomeSphereSystem homeSystem;

    // 用户界面组件
    private JButton loadFileButton;
    private JComboBox<String> householdComboBox;
    private JComboBox<String> sceneComboBox;
    private JButton triggerSceneButton;
    private JButton jsonFormatButton;
    private JButton htmlFormatButton;
    private JButton xmlFormatButton;
    private JButton yamlFormatButton;
    private JTextArea logTextArea;
    private JPanel devicePanel;

    // 数据映射
    private Map<String, Integer> householdIdMap;
    private Map<String, Integer> sceneIdMap;
    private int currentUserId;
    private String currentUser;

    public HomeSphereGUI() {
        homeSystem = HomeSphereSystem.getInstance();
        householdIdMap = new HashMap<>();
        sceneIdMap = new HashMap<>();
        currentUserId = -1;
        currentUser = "";

        initUI();
    }

    private void initUI() {
        setTitle("智能家居生态系统\"HomeSphere\" V4.0");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 创建顶部控制区域
        JPanel controlPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        // 第一行：加载文件按钮
        JPanel fileLoadPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        loadFileButton = new JButton("加载本地文件");
        loadFileButton.addActionListener(e -> loadLocalFile());
        fileLoadPanel.add(loadFileButton);

        // 第二行：家庭选择和场景触发
        JPanel sceneControlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sceneControlPanel.add(new JLabel("家庭选择:"));
        householdComboBox = new JComboBox<>(new String[]{"请选择家庭"});
        householdComboBox.addActionListener(e -> {
            Object selected = householdComboBox.getSelectedItem();
            if (selected != null) {
                onHouseholdSelected(selected.toString());
            }
        });
        sceneControlPanel.add(householdComboBox);

        sceneControlPanel.add(new JLabel("  场景选择:"));
        sceneComboBox = new JComboBox<>(new String[]{"请选择场景"});
        sceneControlPanel.add(sceneComboBox);

        triggerSceneButton = new JButton("触发");
        triggerSceneButton.addActionListener(e -> triggerScene());
        sceneControlPanel.add(triggerSceneButton);

        // 第三行：日志格式选择
        JPanel logFormatPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        logFormatPanel.add(new JLabel("日志格式:"));

        jsonFormatButton = new JButton("JSON");
        jsonFormatButton.addActionListener(e -> generateLog("1"));
        logFormatPanel.add(jsonFormatButton);

        htmlFormatButton = new JButton("HTML");
        htmlFormatButton.addActionListener(e -> generateLog("2"));
        logFormatPanel.add(htmlFormatButton);

        xmlFormatButton = new JButton("XML");
        xmlFormatButton.addActionListener(e -> generateLog("3"));
        logFormatPanel.add(xmlFormatButton);

        yamlFormatButton = new JButton("YAML");
        yamlFormatButton.addActionListener(e -> generateLog("4"));
        logFormatPanel.add(yamlFormatButton);

        // 添加控制区域到主面板
        controlPanel.add(fileLoadPanel);
        controlPanel.add(sceneControlPanel);
        controlPanel.add(logFormatPanel);

        // 创建设备显示区域
        JPanel deviceSection = new JPanel(new BorderLayout());
        deviceSection.setBorder(BorderFactory.createTitledBorder("设备列表"));
        devicePanel = new JPanel(new GridLayout(0, 2, 10, 10));
        deviceSection.add(new JScrollPane(devicePanel), BorderLayout.CENTER);

        // 创建日志显示区域
        JPanel logSection = new JPanel(new BorderLayout());
        logSection.setBorder(BorderFactory.createTitledBorder("运行日志"));
        logTextArea = new JTextArea();
        logTextArea.setEditable(false);
        logSection.add(new JScrollPane(logTextArea), BorderLayout.CENTER);

        // 创建中间内容区域
        JSplitPane contentSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, deviceSection, logSection);
        contentSplit.setDividerLocation(300);
        contentSplit.setResizeWeight(0.5);

        // 添加所有组件到主面板
        mainPanel.add(controlPanel, BorderLayout.NORTH);
        mainPanel.add(contentSplit, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private void loadLocalFile() {
        try {
            // 登录管理员用户
            homeSystem.login("admin", "admin");
            currentUserId = 0;
            currentUser = "admin";
            logMessage("登录成功，当前用户：" + currentUser);

            // 加载本地文件
            logMessage("正在从household.dat加载数据...");
            homeSystem.initFromFile();

            // 更新家庭列表
            updateHouseholdList();

            logMessage("数据加载成功！");
        } catch (Exception e) {
            logMessage("加载文件失败: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "加载文件失败: " + e.getMessage(),
                    "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateHouseholdList() {
        householdComboBox.removeAllItems();
        householdComboBox.addItem("请选择家庭");
        householdIdMap.clear();

        try {
            // 获取所有家庭并添加到下拉框
            List<Household> households = homeSystem.getHouseholds();
            for (Household household : households) {
                String item = household.getHouseholdId() + "_" + household.getAddress();
                householdComboBox.addItem(item);
                householdIdMap.put(item, household.getHouseholdId());
            }
            logMessage("已加载 " + households.size() + " 个家庭");
        } catch (Exception e) {
            logMessage("更新家庭列表失败: " + e.getMessage());
        }
    }

    private void onHouseholdSelected(String selectedHousehold) {
        if (selectedHousehold == null || selectedHousehold.equals("请选择家庭")) {
            return;
        }

        logMessage("选择家庭: " + selectedHousehold);

        // 获取家庭ID
        Integer householdIdObj = householdIdMap.get(selectedHousehold);
        if (householdIdObj == null) {
            logMessage("找不到家庭ID: " + selectedHousehold);
            return;
        }
        int householdId = householdIdObj;

        // 清空场景数据
        sceneComboBox.removeAllItems();
        sceneComboBox.addItem("请选择场景");
        sceneIdMap.clear();

        try {
            // 加载场景列表
            logMessage("正在加载家庭场景...");
            List<AutomationScene> scenes = homeSystem.findHouseholdById(householdId).getAutoScenes();

            // 添加场景到下拉框
            if (scenes != null) {
                for (AutomationScene scene : scenes) {
                    String sceneName = scene.getName();
                    sceneComboBox.addItem(sceneName);
                    sceneIdMap.put(sceneName, scene.getSceneld());
                }
                logMessage("已加载 " + scenes.size() + " 个场景");
            }

            // 显示设备列表
            updateDeviceList(householdId);
        } catch (Exception e) {
            logMessage("加载家庭数据失败: " + e.getMessage());
        }
    }

    private void updateDeviceList(int householdId) {
        devicePanel.removeAll();

        try {
            // 获取家庭设备
            List<Device> devices = new ArrayList<>();
            for(Room room:homeSystem.findHouseholdById(householdId).getRooms()){
                for(Device device:room.getDevices()){
                    devices.add(device);
                }
            }

            if (devices != null && !devices.isEmpty()) {
                // 为每个设备创建设备面板
                for (Device device : devices) {
                    DevicePanel devicePanelObj = createDevicePanelFromDevice(device);
                    devicePanel.add(devicePanelObj);

                    // 注册设备状态变化监听器
                    device.addDeviceListener(devicePanelObj);
                }
                logMessage("已加载 " + devices.size() + " 个设备");
            } else {
                logMessage("该家庭没有设备");
            }

            logMessage("设备列表已更新");
        } catch (Exception e) {
            logMessage("更新设备列表失败: " + e.getMessage());
        }

        devicePanel.revalidate();
        devicePanel.repaint();
    }

    private DevicePanel createDevicePanelFromDevice(Device device) {
        boolean isPowerOn = false;
        isPowerOn = device.isPowerStatus();

        DevicePanel panel = new DevicePanel(device.getName(), isPowerOn);

        // 根据设备类型显示不同信息
        if (device instanceof AirConditioner) {
            AirConditioner ac = (AirConditioner) device;
            panel.addDetail("当前温度", ac.getCurrTemp() + "°C");
            panel.addDetail("目标温度", ac.getTargetTemp() + "°C");
        } else if (device instanceof LightBulb) {
            LightBulb light = (LightBulb) device;
            panel.addDetail("亮度", light.getBrightness() + "%");
            panel.addDetail("色温", light.getColorTemp() + "K");
        } else if (device instanceof SmartLock) {
            SmartLock lock = (SmartLock) device;
            panel.addDetail("状态", lock.isLocked() ? "已锁定" : "已解锁");
            panel.addDetail("电量", lock.getBatteryLevel() + "%");
        }

        // 添加通用信息
        panel.addDetail("设备ID", String.valueOf(device.getDeviceId()));

        return panel;
    }


    private void triggerScene() {
        Object householdObj = householdComboBox.getSelectedItem();
        Object sceneObj = sceneComboBox.getSelectedItem();

        if (householdObj == null || householdObj.toString().equals("请选择家庭")) {
            JOptionPane.showMessageDialog(this, "请先选择家庭",
                    "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (sceneObj == null || sceneObj.toString().equals("请选择场景")) {
            JOptionPane.showMessageDialog(this, "请先选择场景",
                    "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String selectedHousehold = householdObj.toString();
        String selectedScene = sceneObj.toString();

        try {
            Integer householdIdObj = householdIdMap.get(selectedHousehold);
            Integer sceneIdObj = sceneIdMap.get(selectedScene);

            if (householdIdObj == null || sceneIdObj == null) {
                JOptionPane.showMessageDialog(this, "无法获取家庭或场景ID",
                        "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int householdId = householdIdObj;
            int sceneId = sceneIdObj;

            // 触发场景
            logMessage("正在触发场景: " + selectedScene + " (ID: " + sceneId + ")");

            // 调用系统方法触发场景
            homeSystem.manualTrigSceneById(householdId, sceneId);

            logMessage("场景触发成功！");
            JOptionPane.showMessageDialog(this, "场景执行成功",
                    "成功", JOptionPane.INFORMATION_MESSAGE);


        } catch (Exception e) {
            logMessage("场景触发失败: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "场景执行失败: " + e.getMessage(),
                    "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateLog(String format) {
        try {
            logMessage("生成" + format.toUpperCase() + "格式日志...");

            // 获取当前选择的家庭ID
            int selectedHouseholdId = -1;
            Object selected = householdComboBox.getSelectedItem();
            if (selected != null && !selected.toString().equals("请选择家庭")) {
                String selectedHousehold = selected.toString();
                Integer householdIdObj = householdIdMap.get(selectedHousehold);
                if (householdIdObj != null) {
                    selectedHouseholdId = householdIdObj;
                }
            }

            if (selectedHouseholdId > 0) {

                Household aimH = homeSystem.findHouseholdById(selectedHouseholdId);
                String logContent = homeSystem.generateLogFile(aimH,format);
                logTextArea.setText(logContent);

                logMessage("日志生成成功");

            } else {
                logTextArea.append("请先选择一个家庭\n");
                logMessage("请先选择家庭再生成日志");
            }
        } catch (Exception e) {
            logMessage("生成日志失败: " + e.getMessage());
            logTextArea.append("生成日志失败: " + e.getMessage() + "\n");
        }
    }


    private void logMessage(String message) {
        System.out.println("[LOG] " + message);
        logTextArea.append(message + "\n");
    }

    // 设备面板类
    private class DevicePanel extends JPanel implements DeviceListener {
        private String deviceName;
        private boolean isPowerOn;
        private Map<String, JLabel> detailLabels;

        public DevicePanel(String deviceName, boolean isPowerOn) {
            this.deviceName = deviceName;
            this.isPowerOn = isPowerOn;
            this.detailLabels = new HashMap<>();

            setLayout(new GridLayout(0, 1, 5, 5));
            setBorder(BorderFactory.createTitledBorder(deviceName));
            setPreferredSize(new Dimension(400, 150));
            updateBackground();

            // 添加设备名称
            JLabel nameLabel = new JLabel("设备: " + deviceName);
            nameLabel.setFont(new Font("SimHei", Font.BOLD, 14));
            add(nameLabel);
        }

        public void addDetail(String key, String value) {
            JLabel label = new JLabel(key + ": " + value);
            label.setFont(new Font("SimHei", Font.PLAIN, 12));
            detailLabels.put(key, label);
            add(label);
        }

        public void updateDetail(String key, String value) {
            if (detailLabels.containsKey(key)) {
                detailLabels.get(key).setText(key + ": " + value);
            }
        }

        public void setPowerState(boolean powerOn) {
            this.isPowerOn = powerOn;
            updateBackground();
            // 更新UI
            SwingUtilities.invokeLater(() -> revalidate());
        }

        private void updateBackground() {
            // 根据设备状态设置背景色
            setBackground(isPowerOn ? Color.YELLOW : Color.LIGHT_GRAY);
        }

        // 实现DeviceListener接口方法
        @Override
        public void responseDeviceStateChanged(Device device) {
            // 当设备状态改变时，更新面板显示
            SwingUtilities.invokeLater(() -> {
                try {
                    boolean powerOn = false;
                    powerOn = device.isPowerStatus();
                    setPowerState(powerOn);


                    // 根据设备类型更新不同的详细信息
                    if (device instanceof AirConditioner) {
                        AirConditioner ac = (AirConditioner) device;
                        updateDetail("当前温度", ac.getCurrTemp() + "°C");
                        updateDetail("目标温度", ac.getTargetTemp() + "°C");
                    } else if (device instanceof LightBulb) {
                        LightBulb light = (LightBulb) device;
                        updateDetail("亮度", light.getBrightness() + "%");
                        updateDetail("色温", light.getColorTemp() + "K");
                    } else if (device instanceof SmartLock) {
                        SmartLock lock = (SmartLock) device;
                        updateDetail("状态", lock.isLocked() ? "已锁定" : "已解锁");
                        updateDetail("电量", lock.getBatteryLevel() + "%");
                    }

                    logMessage("设备状态更新: " + device.getName() + " - 电源状态: " + powerOn);
                } catch (Exception e) {
                    logMessage("更新设备面板失败: " + e.getMessage());
                }
            });
        }
    }

}