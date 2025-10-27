package test;

import DeviceMange.*;
import AutomaticationAndScene.*;
import UserAndHouseholdMange.*;
import PowerMange.*;
import HomeSphereG.*;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Date;

public class test2 {
    private HomeSphereSystem system;
    private Household household;
    private Room livingRoom;
    private AirConditioner ac;
    private LightBulb light;
    private SmartLock lock;
    private AutomationScene eveningScene;

    @Before
    public void setUp() {
        // 创建系统
        system = new HomeSphereSystem();

        // 创建家庭和房间
        household = system.addHousehold("测试地址");
        livingRoom = new Room(1, "客厅", 25.5);
        household.addRoom(livingRoom);

        // 创建必要的制造商和设备
        Manufacturer manufacturer = new Manufacturer(1, "Test Corp", "WiFi");
        ac = new AirConditioner(1, "空调", manufacturer);
        light = new LightBulb(2, "灯光", manufacturer);
        lock = new SmartLock(3, "门锁", manufacturer);

        // 添加设备到房间
        livingRoom.addDevice(ac);
        livingRoom.addDevice(light);
        livingRoom.addDevice(lock);

        // 添加自动化场景
        eveningScene = new AutomationScene(1, "晚安模式", "关闭灯光，设置舒适温度");
        eveningScene.addAction(new DeviceAction("powerOff", "", light));
        eveningScene.addAction(new DeviceAction("setTemperature", "26.0", ac));
        household.addAutoScene(eveningScene);

        // 创建并添加用户
        system.register("testuser", "password", "测试用户", "13800138000");
    }

    @Test
    public void testSystemCoreFunctionality() {
        // 测试系统基本功能
        system.login("admin", "admin");
        assertEquals(system.getCurrentUser().getLoginName(), "admin");

        // 测试家庭创建
        assertEquals(1, system.getHouseholds().size());
        assertEquals("测试地址", household.getAddress());

        // 测试房间管理
        assertEquals(1, household.getRooms().size());
        assertEquals("客厅", household.getRooms().get(0).getName());

        // 测试设备管理
        assertEquals(3, livingRoom.getDevices().size());

        // 登出测试
        system.logoff();
        assertNull(system.getCurrentUser());
    }

    @Test
    public void testDeviceControl() {
        // 测试空调控制
        ac.setTargetTemp(24.0);
        assertEquals(24.0, ac.getTargetTemp(), 0.01);

        // 测试电源控制
        assertFalse(ac.isPowerStatus());
        ac.powerOn();
        assertTrue(ac.isPowerStatus());
        ac.powerOff();
        assertFalse(ac.isPowerStatus());

        // 测试灯光控制
        light.setBrightness(60);
        light.setColorTemp(3500);
        assertEquals(60, light.getBrightness());
        assertEquals(3500, light.getColorTemp());

        // 测试智能锁
        assertTrue(lock.isLocked());
        lock.setLocked(false);
        assertFalse(lock.isLocked());
    }

    @Test
    public void testAutomationScene() {
        // 测试自动化场景基本信息
        assertEquals(1, household.getAutoScenes().size());
        assertEquals("晚安模式", eveningScene.getName());
        assertEquals(2, eveningScene.getActions().size());

        // 测试场景手动触发
        light.powerOn();
        assertTrue(light.isPowerStatus());
        eveningScene.manualTrig();
        assertFalse(light.isPowerStatus()); // 动作应该已执行
    }

    @Test
    public void testEnergyReporting() {
        // 测试能源报告接口实现
        assertTrue(ac instanceof EnergyReporting);
        assertTrue(light instanceof EnergyReporting);
        assertFalse(lock instanceof EnergyReporting);

        // 测试功率获取
        assertTrue(((EnergyReporting)ac).getPower() > 0);

        // 测试能源报告生成
        Date now = new Date();
        Date yesterday = new Date(now.getTime() - 24 * 60 * 60 * 1000);
        double energy = ((EnergyReporting)ac).getReport(yesterday, now);
        assertTrue(energy >= 0);
    }
}