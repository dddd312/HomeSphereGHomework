package MyException;

public class InvalidUserException extends Exception{
    public InvalidUserException() {}

    /**
     * 构造一个带有指定错误消息的InvalidUserException异常
     *
     * @param message 异常详细信息，用于说明用户无效的具体原因
     */
    public InvalidUserException(String message) {
        super(message);
    }
}
