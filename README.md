# HomeSphereG智能家居管理系统

## 项目概述

HomeSphereG是一个基于Java开发的智能家居管理系统，该系统旨在无缝集成和管理来自不同制造商的各类智能设备，为用户提供场景自动化、能源管理和远程控制等功能。系统提供命令行界面和图形界面两种交互方式，满足不同场景的使用需求。

### 主要特性

- **设备管理**: 支持多种智能设备类型（空调、灯泡、智能锁、体重秤等）
- **用户管理**: 完整的用户注册、登录、权限管理系统
- **家庭管理**: 支持多家庭、多房间的层次化管理
- **自动化场景**: 基于时间和设备状态的自动化控制
- **能耗监控**: 实时能耗统计和报告生成
- **设备控制**: 远程设备开关、参数调节等功能
- **图形界面**: 直观的Swing图形界面，支持设备状态实时更新
- **多格式日志**: 支持JSON、HTML、XML、YAML等多种日志格式

## 快速开始

### 开发环境：

操作系统：Windows 11

JDK版本：17.0.12

编译器：Intellij IDEA 2024

### 安装步骤

1.本体安装：打开压缩包"HomeSphereGHomework.zip",解压即可。

2.外部依赖：打开IDEA，选择打开解压后的项目根目录”HomeSphereGHomework“，点击IDEA右上角设置按钮，选择项目结构，选中”库“栏，点击左上角”+“将根目录下lib文件夹中的两个jar文件加入即可。

### 启动项目

1. 设置环境变量：将下载的JDK的bin文件夹通过右键“此电脑”->属性->高级系统设置->环境变量->系统变量中选择中Path->点击编辑->新建->将JDK的bin文件夹路径复制到此处。
2. 通过IDEA打开解压后的文件夹：
   - 运行图形界面：直接运行`HomeSphereGUI.java`文件
   - 运行命令行界面：运行`CommandUI.java`文件
   - 运行系统测试：运行`HomeSphereSystemTest.java`文件

## 项目结构

```
HomeSphereGHomework/
├── src/                           # 源代码目录
│   ├── HomeSphereG/              # 核心系统模块
│   │   └── HomeSphereSystem.java # 系统主控制类
│   ├── DeviceMange/              # 设备管理模块
│   │   ├── Device.java           # 设备抽象基类
│   │   ├── AirConditioner.java   # 空调设备类
│   │   ├── LightBulb.java        # 灯泡设备类
│   │   ├── SmartLock.java        # 智能锁设备类
│   │   ├── BathroomScale.java    # 体重秤设备类
│   │   ├── Manufacturer.java     # 设备制造商类
│   │   └── DeviceListener.java   # 设备状态监听器接口
│   ├── UserAndHouseholdMange/    # 用户和家庭管理模块
│   │   ├── User.java             # 用户类
│   │   ├── Household.java        # 家庭类
│   │   ├── Room.java             # 房间类
│   │   └── Membership.java       # 成员关系类
│   ├── AutomaticationAndScene/   # 自动化场景模块
│   │   ├── AutomationScene.java  # 自动化场景类
│   │   ├── DeviceAction.java     # 设备动作类
│   │   ├── Trigger.java          # 触发器抽象类
│   │   ├── TimeTrigger.java      # 时间触发器类
│   │   └── DeviceStatusTrigger.java # 设备状态触发器类
│   ├── PowerMange/               # 电源管理模块
│   │   ├── EnergyReporting.java  # 能耗报告接口
│   │   └── RunningLog.java       # 运行日志类
│   ├── ParseAction/              # 数据解析模块
│   ├── LogFormatterStrategy/     # 日志格式化策略模块
│   ├── test/                     # 测试模块
│   │   └── HomeSphereSystemTest.java # 系统测试类
│   ├── HomeSphereGUI.java        # 图形界面类
│   ├── CommandUI.java            # 命令行界面类
│   └── Main.java                 # 程序入口
├── lib							  # 依赖文件
├── out/production/               # 编译输出目录
└── README.md                     # 项目文档
```

## 核心模块说明

### 1. 图形界面模块 (HomeSphereGUI)

基于Swing实现的智能家居管理系统图形界面，提供直观的用户交互体验。

**主要功能：**
- **文件加载**: 从本地加载家庭和设备数据
- **家庭和场景选择**: 支持多家庭和多场景的选择和切换
- **场景触发**: 手动触发自动化场景
- **多格式日志展示**: 支持JSON、HTML、XML、YAML等多种日志格式
- **设备状态实时更新**: 使用观察者模式，当设备状态改变时自动更新界面显示

**界面结构：**
- 顶部控制区域：包含文件加载、家庭和场景选择、日志格式切换等功能
- 中间设备显示区域：显示当前家庭的所有设备及其状态
- 底部日志显示区域：展示系统运行日志和操作记录

### 2. 系统核心模块 (HomeSphereG)

#### HomeSphereSystem
系统的主控制类，负责整个智能家居系统的管理和协调。

**主要功能:**
- 用户认证和会话管理
- 家庭和设备的统一管理
- 能耗报告生成
- 自动化场景触发

### 2. 设备管理模块 (DeviceMange)

#### Device (抽象基类)
所有智能设备的基类，定义了设备的通用属性和行为。

**核心属性:**

- `deviceId`: 设备唯一标识
- `name`: 设备名称
- `isOnline`: 在线状态
- `powerStatus`: 电源状态
- `manufacturer`: 制造商信息

**抽象方法:**
- `powerOn()`: 开启设备
- `powerOff()`: 关闭设备

#### 具体设备类

##### AirConditioner (空调)
继承自Device，实现EnergyReporting接口。

**特有属性:**
- `currTemp`: 当前温度
- `targetTemp`: 目标温度
- `power`: 功率(W)

**主要方法:**
- `setCurrTemp(double temp)`: 设置当前温度
- `setTargetTemp(double temp)`: 设置目标温度
- `getReport(Date startTime, Date endTime)`: 获取能耗报告

##### LightBulb (灯泡)
继承自Device，实现EnergyReporting接口。

**特有属性:**
- `power`: 功率
- `brightness`: 亮度
- `colorTemp`: 色温

**主要方法:**
- `setBrightness(int brightness)`: 设置亮度
- `setColorTemp(int colorTemp)`: 设置色温
- `getReport(Date startTime, Date endTime)`: 获取能耗报告

##### SmartLock (智能锁)
继承自Device。

**特有属性:**
- `isLocked`: 锁定状态
- `batteryLevel`: 电池电量

**主要方法:**
- `setLocked(boolean locked)`: 设置锁定状态
- `setBatteryLevel(int level)`: 设置电池电量

##### BathroomScale (体重秤)
继承自Device。

**特有属性:**
- `bodyMass`: 体重
- `batteryLevel`: 电池电量

**主要方法:**
- `setBodyMass(double mass)`: 设置体重
- `setBatteryLevel(int level)`: 设置电池电量

### 3. 用户和家庭管理模块 (UserAndHouseholdMange)

#### User (用户类)
管理用户信息和权限。

**核心属性:**
- `userId`: 用户ID
- `loginName`: 登录名
- `loginPassword`: 登录密码
- `userName`: 用户姓名
- `phoneNumber`: 电话号码
- `memberships`: 家庭成员关系列表

#### Household (家庭类)
管理家庭信息、成员和设备。

**核心属性:**
- `householdId`: 家庭ID
- `address`: 家庭地址
- `memberships`: 成员列表
- `rooms`: 房间列表
- `autoScenes`: 自动化场景列表

**主要方法:**
- `addUser(User user, String role)`: 添加家庭成员
- `addRoom(Room room)`: 添加房间
- `addAutoScene(AutomationScene scene)`: 添加自动化场景
- `listAllDevices()`: 列出所有设备

#### Room (房间类)
管理房间信息和设备。

**核心属性:**
- `roomId`: 房间ID
- `name`: 房间名称
- `area`: 房间面积
- `devices`: 设备列表

### 4. 自动化场景模块 (AutomaticationAndScene)

#### AutomationScene (自动化场景)
定义和管理自动化场景。

**核心属性:**
- `sceneId`: 场景ID
- `name`: 场景名称
- `description`: 场景描述
- `actions`: 动作列表
- `triggers`: 触发器列表

**主要方法:**
- `addAction(DeviceAction action)`: 添加设备动作
- `addTrigger(Trigger trigger)`: 添加触发器
- `manualTrig()`: 手动触发场景

#### DeviceAction (设备动作)
定义设备的具体操作。

**核心属性:**
- `command`: 命令类型
- `parameters`: 命令参数
- `device`: 目标设备

**支持的命令:**
- `powerOn/powerOff`: 电源控制
- `setBrightness`: 设置亮度(灯泡)
- `setTemperature`: 设置温度(空调)
- `setLocked`: 设置锁定状态(智能锁)

#### Trigger (触发器)
触发器的抽象基类。

##### TimeTrigger (时间触发器)
基于时间的触发器。

**属性:**
- `time`: 触发时间
- `daysOfWeek`: 触发日期

##### DeviceStatusTrigger (设备状态触发器)
基于设备状态变化的触发器。

### 5. 电源管理模块 (PowerMange)

#### EnergyReporting (接口)
定义能耗报告的标准接口。

**方法:**
- `getReport(Date startTime, Date endTime)`: 获取指定时间段的能耗报告

#### RunningLog (运行日志)
记录设备运行状态和日志。

## API接口文档

### 系统管理API

#### 用户认证
```java
// 用户登录
public void login(String loginName, String loginPassword)

// 用户注销
public void logoff()

// 用户注册
public User register(String loginName, String loginPassword, String userName, String phoneNumber)
```

#### 家庭管理
```java
// 添加家庭
public Household addHousehold(String address)

// 获取所有家庭
public ArrayList<Household> getHouseholds()

// 根据ID查找家庭
public Household findHouseholdById(int householdId)
```

### 设备管理API

#### 设备基础操作
```java
// 设备电源控制
public abstract void powerOn()
public abstract void powerOff()

// 设备状态查询
public boolean isPowerStatus()
public boolean getIsOnline()
```

#### 空调设备API
```java
// 温度控制
public void setCurrTemp(double currTemp)
public void setTargetTemp(double targetTemp)
public double getCurrTemp()
public double getTargetTemp()

// 能耗报告
public double getReport(Date startTime, Date endTime)
```

#### 灯泡设备API
```java
// 亮度和色温控制
public void setBrightness(int brightness)
public void setColorTemp(int colorTemp)
public int getBrightness()
public int getColorTemp()

// 能耗报告
public double getReport(Date startTime, Date endTime)
```

#### 智能锁API
```java
// 锁定状态控制
public void setLocked(boolean isLocked)
public boolean isLocked()

// 电池管理
public void setBatteryLevel(int batteryLevel)
public int getBatteryLevel()
```

### 自动化场景API

#### 自动化场景API

#### 场景管理
```java
// 场景操作
public void addAction(DeviceAction action)
public void addTrigger(Trigger trigger)
public void manualTrig()

// 场景信息
public String getName()
public String getDescription()
public LinkedList<DeviceAction> getActions()
```

#### 手动触发场景
```java
// 手动触发指定家庭的场景
public void manualTrigSceneById(int householdId, int sceneId)

// 列出家庭的所有场景
public void listAutoScenesByHousehold(int householdId)
```

#### 动作执行
```java
// 执行设备动作
public void execute()

// 动作配置
public void setCommand(String command)
public void setParameters(String parameters)
public void setDevice(Device device)
```

### 能耗监控API

```java
// 显示家庭能耗报告
public void displayEnergyReportings(int householdId, Date startTime, Date endTime)

// 设备能耗查询
public double getReport(Date startTime, Date endTime) // EnergyReporting接口
```

## 使用示例

### 1. 图形界面使用

**启动图形界面：**
```java
// 直接运行HomeSphereGUI类
public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        HomeSphereGUI gui = new HomeSphereGUI();
        gui.setVisible(true);
    });
}
```

**基本操作流程：**
1. 点击"加载本地文件"按钮加载数据
2. 从下拉框中选择家庭
3. 系统自动加载该家庭的场景和设备列表
4. 选择场景后点击"触发"按钮执行场景
5. 选择不同的日志格式按钮查看不同格式的日志

### 2. 系统初始化和用户管理

```java
// 创建系统实例
HomeSphereSystem system = new HomeSphereSystem();

// 用户注册
User user1 = system.register("john", "123456", "John Doe", "13800138000");

// 用户登录
system.login("john", "123456");

// 获取当前用户
User currentUser = system.getCurrentUser();
```

### 2. 家庭和设备管理

```java
// 创建家庭
Household household = system.addHousehold("北京市朝阳区xxx小区");

// 创建房间
Room livingRoom = new Room(1, "客厅", 25.5);
household.addRoom(livingRoom);

// 创建设备制造商
Manufacturer manufacturer = new Manufacturer(1, "小米", "WiFi, ZigBee");

// 创建设备
AirConditioner ac = new AirConditioner(1, "客厅空调", manufacturer);
LightBulb light = new LightBulb(2, "客厅灯", manufacturer);

// 添加设备到房间
livingRoom.addDevice(ac);
livingRoom.addDevice(light);

// 设备控制
ac.powerOn();
ac.setTargetTemp(26.0);
light.powerOn();
light.setBrightness(80);
```

### 3. 自动化场景配置

```java
// 创建自动化场景
AutomationScene eveningScene = new AutomationScene(1, "晚安模式", "关闭灯光，调节空调温度");

// 创建设备动作
DeviceAction lightAction = new DeviceAction("powerOff", "", light);
DeviceAction acAction = new DeviceAction("setTemperature", "26.0", ac);

// 添加动作到场景
eveningScene.addAction(lightAction);
eveningScene.addAction(acAction);

// 创建时间触发器（每天23:00触发）
TimeTrigger trigger = new TimeTrigger("23:00:00", "1,2,3,4,5,6,7");
eveningScene.addTrigger(trigger);

// 添加场景到家庭
household.addAutoScene(eveningScene);

// 手动触发场景
system.manualTrigSceneById(household.getHouseholdId(), eveningScene.getSceneld());
```

### 4. 能耗监控

```java
// 设置查询时间范围
Date startTime = new Date(System.currentTimeMillis() - 24 * 60 * 60 * 1000); // 24小时前
Date endTime = new Date(); // 现在

// 显示家庭能耗报告
system.displayEnergyReportings(household.getHouseholdId(), startTime, endTime);

// 获取单个设备能耗
double acEnergyConsumption = ac.getReport(startTime, endTime);
double lightEnergyConsumption = light.getReport(startTime, endTime);
```

### 5. 设备状态监控

```java
// 检查设备状态
System.out.println("空调电源状态: " + ac.isPowerStatus());
System.out.println("空调当前温度: " + ac.getCurrTemp());
System.out.println("灯泡亮度: " + light.getBrightness());

// 列出家庭所有设备
List<Device> allDevices = household.listAllDevices();
for (Device device : allDevices) {
    System.out.println("设备: " + device.getName() + ", 状态: " + device.isPowerStatus());
}
```

## 测试说明

项目包含完整的JUnit测试用例，位于`test/HomeSphereSystemTest.java`。测试覆盖了以下功能：

- 用户管理（注册、登录、注销）
- 家庭管理（添加、删除、查询）
- 设备管理（添加、删除、控制）
- 自动化场景（创建、触发、执行）
- 能耗监控（报告生成、数据统计）

运行测试：
```bash
# 编译项目
javac -cp ".:junit-4.12.jar" src/**/*.java -d out/production/HomeSphereGHomework/

# 运行测试
java -cp ".:junit-4.12.jar:out/production/HomeSphereGHomework/" org.junit.runner.JUnitCore test.HomeSphereSystemTest
```

## 扩展说明

### 为图形界面添加新设备支持

要在图形界面中支持新设备类型，需要在HomeSphereGUI.java的以下方法中添加相应的处理逻辑：

1. 在`createDevicePanelFromDevice`方法中添加新设备类型的信息展示
2. 在`DevicePanel`内部类的`responseDeviceStateChanged`方法中添加新设备类型的状态更新逻辑

### 添加新设备类型

1. 继承`Device`抽象类
2. 实现`powerOn()`和`powerOff()`方法
3. 如需能耗监控，实现`EnergyReporting`接口
4. 在`DeviceAction`中添加对应的命令处理逻辑

### 添加新触发器类型

1. 继承`Trigger`抽象类
2. 实现具体的触发逻辑
3. 在自动化场景中注册新的触发器类型

### 扩展能耗报告

1. 实现`EnergyReporting`接口
2. 在`getReport()`方法中实现具体的能耗计算逻辑
3. 在系统能耗统计中添加对新设备的支持
