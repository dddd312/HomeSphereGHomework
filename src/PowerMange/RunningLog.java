package PowerMange;

import java.text.SimpleDateFormat;
import java.util.Date;


public class RunningLog {
    /**日志记录时间*/
    private Date dateTime;
    /**记录的活动*/
    private String event;
    /**事件类型*/
    private Type type;

    public enum Type{
        INFO , WARNING, ERROR;
    }
    /**备注*/
    private String note;

    /**
     * 构造一个新的运行日志对象
     *
     * @param dateTime 日志记录时间，不可为null
     * @param event 记录的活动描述，可为空字符串
     * @param type 事件类型枚举，不可为null
     * @param note 备注信息，可为null
     *
     * @throws IllegalStateException 当dateTime或type参数为null时抛出异常
     */
    public RunningLog(Date dateTime, String event, Type type, String note) {
        if(dateTime == null || type == null) {
            throw new IllegalStateException("dateTime and type can not be null");
        }
        this.dateTime = dateTime;
        this.event = event;
        this.type = type;
        this.note = note;
    }

    /**
     * 获取日志记录时间
     *
     * @return 返回日志记录的日期时间对象，不会返回null
     */
    public Date getDateTime() {
        return dateTime;
    }
    /**
     * 获取日志记录的活动描述
     *
     * @return 返回记录的活动描述字符串，可能为空字符串但不会返回null
     */
    public String getEvent() {
        return event;
    }
    /**
     * 获取日志记录的事件类型
     *
     * @return 返回事件类型枚举值，不会返回null
     */
    public Type getType() {
        return type;
    }
    /**
     * 获取日志记录的备注信息
     *
     * @return 返回备注信息字符串，可能为null（当没有备注时）
     */
    public String getNote() {
        return note;
    }

    /**
     * 设置日志记录时间
     *
     * @param dateTime 要设置的日期时间对象，如果为null则不做任何修改
     */
    public void setDateTime(Date dateTime) {
        if (dateTime == null) return;
        this.dateTime = dateTime;
    }
    /**
     * 设置日志记录的活动描述
     *
     * @param event 要设置的活动描述字符串，如果为null或空字符串则不做任何修改
     */
    public void setEvent(String event) {
        if (event == null || event.isEmpty()) return;
        this.event = event;
    }
    /**
     * 设置日志记录的事件类型
     *
     * @param type 要设置的事件类型枚举值，如果为null则不做任何修改
     */
    public void setType(Type type) {
        if(type == null) return;
        this.type = type;
    }
    /**
     * 设置日志记录的备注信息
     *
     * @param note 要设置的备注信息字符串，允许为null（表示清除备注）
     */
    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return "RunningLog{" +
                "dateTime=" + sdf.format(dateTime) +
                ", event='" + event + '\'' +
                ", type=" + type +
                ", note='" + note + '\'' +
                '}';
    }
}
