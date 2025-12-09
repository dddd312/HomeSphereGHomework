package MyException;

public class NotAdminException extends Exception{
    public  NotAdminException() {}

    /**
     * 构造一个带有指定详细消息的 NotAdminException 异常
     *
     * @param message 异常详细信息，用于说明异常发生的原因
     */
    public NotAdminException(String message) {
        super(message);
    }
}
