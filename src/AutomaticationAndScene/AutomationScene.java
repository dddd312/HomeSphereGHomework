package AutomaticationAndScene;

import AutomaticationAndScene.DeviceCommand.Command;

import java.util.LinkedList;


public class AutomationScene {
    /**场景id*/
    private final int sceneId;
    /**场景名称*/
    private String name;
    /**描述*/
    private String description;
    /**执行动作列表*/
    private final LinkedList<DeviceAction> actions = new LinkedList<>();
    private final LinkedList<Command> commands = new LinkedList<>();
    /**触发器列表*/
    private final LinkedList<Trigger> triggers = new LinkedList<>();

    /**
     * 构造方法，创建一个自动化场景实例
     *
     * @param sceneId 场景的唯一标识ID，不可修改
     * @param name 场景名称，可为空或非空字符串
     * @param description 场景描述信息，可为空或非空字符串
     */
    public AutomationScene(int sceneId, String name, String description) {
        this.sceneId = sceneId;
        this.name = name;
        this.description = description;
    }

    /**
     * 获取场景的唯一标识ID
     *
     * @return 返回当前自动化场景的ID值
     */
    public int getSceneld() {
        return sceneId;
    }
    /**
     * 获取场景名称
     *
     * @return 返回当前自动化场景的名称字符串
     */
    public String getName() {
        return name;
    }
    /**
     * 获取场景描述信息
     *
     * @return 返回当前自动化场景的描述字符串，可能为null或空字符串
     */
    public String getDescription() {
        return description;
    }

    /**
     * 设置场景名称
     * 如果传入的名称为null或空字符串，则不进行任何修改
     *
     * @param name 要设置的场景名称，非空且非空字符串才会生效
     */
    public void setName(String name) {
        if(name == null || name.isEmpty())return;
        this.name = name;
    }
    /**
     * 设置场景描述信息
     * 如果传入的描述为null或空字符串，则不进行任何修改
     *
     * @param description 要设置的场景描述信息，非空且非空字符串才会生效
     */
    public void setDescription(String description) {
        if(description == null || description.isEmpty())return;
        this.description = description;
    }

    /**
     * 向场景中添加一个设备动作
     * 如果传入的动作对象为null，则不执行任何操作
     *
     * @param action 要添加的设备动作对象，非null才会被添加到动作列表中
     */
    public void addAction(DeviceAction action){
        // 检查动作对象是否为null，避免空指针异常
        if(action == null) return;
        // 将有效的动作对象添加到动作列表中
        actions.add(action);
    }
    /**
     * 从场景中移除指定的设备动作
     * 如果传入的动作对象为null，则不执行任何操作
     *
     * @param action 要移除的设备动作对象，非null才会从动作列表中移除
     */
    public void removeAction(DeviceAction action){
        if(action == null) return;
        actions.remove(action);
    }
    /**
     * 获取场景中所有设备动作的列表
     *
     * @return 返回包含所有设备动作的LinkedList集合，可能为空但不会为null
     */
    public LinkedList<DeviceAction> getActions(){
        return  actions;
    }

    /**
     * 向场景中添加一个设备命令
     * 如果传入的命令对象为null，则不执行任何操作
     *
     * @param command 要添加的设备命令对象，非null才会被添加到命令列表中
     */
    public  void addCommand(Command command){
        if(command == null) return;
        commands.add(command);
    }
    /**
     * 从场景中移除指定的设备命令
     * 如果传入的命令对象为null，则不执行任何操作
     *
     * @param command 要移除的设备命令对象，非null才会从命令列表中移除
     */
    public void removeCommand(Command command){
        if(command == null) return;
        commands.remove(command);
    }
    /**
     * 获取场景中所有设备命令的列表
     *
     * @return 返回包含所有设备命令的LinkedList集合，可能为空但不会为null
     */
    public LinkedList<Command> getCommands(){
        return commands;
    }

    /**
     * 向场景中添加一个触发器
     * 如果传入的触发器对象为null，则不执行任何操作
     *
     * @param trigger 要添加的触发器对象，非null才会被添加到触发器列表中
     */
    public void addTrigger(Trigger trigger){
        if(trigger == null) return;
        triggers.add(trigger);
    }
    /**
     * 从场景中移除指定的触发器
     * 如果传入的触发器对象为null，则不执行任何操作
     *
     * @param trigger 要移除的触发器对象，非null才会从触发器列表中移除
     */
    public void removeTrigger(Trigger trigger){
        if(trigger == null) return;
        triggers.remove(trigger);
    }
    /**
     * 获取场景中所有触发器的列表
     *
     * @return 返回包含所有触发器的LinkedList集合，可能为空但不会为null
     */
    public LinkedList<Trigger> getTriggers(){
        return triggers;
    }
    /**
     * 手动触发场景中的所有设备动作
     * 如果触发器列表为空，则不执行任何操作
     * 否则遍历执行动作列表中的所有设备动作
     */
    public void manualTrig(){
        // 遍历动作列表并执行每个动作
        for(Command command:commands){
            command.execute();
        }
    }

    /**
     * 重写Object类的toString方法，返回自动化场景的字符串表示形式
     * 格式为：AutomationScene{sceneId=值, name='值', description='值'}
     *
     * @return 返回包含场景ID、名称和描述信息的格式化字符串，
     *         如果字段为null则显示为'null'
     */
    @Override
    public String toString(){
        return "AutomationScene{"+
                "sceneId=" + sceneId +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
