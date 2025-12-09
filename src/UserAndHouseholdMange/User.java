package UserAndHouseholdMange;

import java.util.ArrayList;


public class User {
    /**用户id*/
    private int userId;
    /**用户登录名*/
    private String loginName;
    /**登陆密码*/
    private String loginPassword;
    /**用户姓名*/
    private String userName;
    /**电话号码*/
    private String phoneNumber;
    /**加入家庭的时间及身份*/
    private final ArrayList<Membership> memberships = new ArrayList<>();

    /**
     * 用户对象构造方法
     *
     * @param userId 用户唯一标识ID
     * @param loginName 用户登录名，用于系统登录
     * @param loginPassword 用户登录密码，需加密存储
     * @param userName 用户真实姓名
     * @param phoneNumber 用户联系电话号码
     *
     * <p>初始化用户基本信息，包括用户ID、登录凭证和个人信息。
     * 所有参数将直接赋值给对应的成员变量。</p>
     */
    public User(int userId, String loginName, String loginPassword,
                String userName, String phoneNumber) {
        this.userId = userId;
        this.loginName = loginName;
        this.loginPassword = loginPassword;
        this.userName = userName;
        this.phoneNumber = phoneNumber;
    }

    /**
     * 获取用户唯一标识ID
     *
     * @return 返回当前用户的唯一标识ID，类型为整型
     *
     * <p>此方法用于获取用户在系统中的唯一标识符，该标识符在用户创建时分配，
     * 通常用于区分不同用户和关联用户相关数据。</p>
     */
    public int getUserId(){
        return userId;
    }
    /**
     * 获取用户登录名
     *
     * @return 返回当前用户的登录名字符串
     *
     * <p>此方法用于获取用户在系统中的登录名，该登录名是用户登录系统时使用的唯一标识，
     * 通常用于身份验证和用户识别。</p>
     */
    public String getLoginName(){
        return loginName;
    }
    /**
     * 获取用户登录密码
     *
     * @return 返回当前用户的登录密码字符串
     *
     * 此方法用于获取用户在系统中的登录密码，
     */
    public String getLoginPassword(){
        return loginPassword;
    }
    /**
     * 获取用户真实姓名
     *
     * @return 返回当前用户的真实姓名字符串
     *
     * 此方法用于获取用户在系统中的真实姓名信息，该信息通常用于显示和识别用户身份
     */
    public String getUserName(){
        return userName;
    }

    /**
     * 获取用户电话号码
     *
     * @return 返回当前用户的电话号码字符串
     *
     * 此方法用于获取用户在系统中登记的联系电话号码
     */
    public String getPhoneNumber(){
        return phoneNumber;
    }

    /**
     * 设置用户登录名
     *
     * @param loginName 新的登录名字符串，不能为null或空字符串
     *
     * <p>此方法用于更新用户的登录名，如果传入的参数为null或空字符串，
     * 则不会执行任何操作，保持原有登录名不变。</p>
     */
    public void setLoginName(String loginName){
        if(loginName==null || loginName.isEmpty()) return;
        this.loginName = loginName;
    }

    /**
     * 设置用户登录密码
     *
     * @param loginPassword 新的登录密码字符串，不能为null或空字符串
     *
     * <p>此方法用于更新用户的登录密码，密码通常需要加密存储。
     * 如果传入的参数为null或空字符串，则不会执行任何操作，
     * 保持原有密码不变。</p>
     *
     */
    public void setLoginPassword(String loginPassword){
        if(loginPassword==null || loginPassword.isEmpty()) return;
        this.loginPassword = loginPassword;
    }

    /**
     * 设置用户真实姓名
     *
     * @param userName 新的用户姓名字符串，不能为null或空字符串
     *
     * <p>此方法用于更新用户的真实姓名信息，如果传入的参数为null或空字符串，
     * 则不会执行任何操作，保持原有姓名不变。</p>
     */
    public void setUserName(String userName){
        if(userName==null || userName.isEmpty()) return;
        this.userName = userName;
    }

    /**
     * 设置用户电话号码
     *
     * @param phoneNumber 新的电话号码字符串，不能为null或空字符串
     *
     * <p>此方法用于更新用户的联系电话号码，如果传入的参数为null或空字符串，
     * 则不会执行任何操作，保持原有电话号码不变。</p>
     */
    public void setPhoneNumber(String phoneNumber){
        if(phoneNumber==null || phoneNumber.isEmpty()) return;
        this.phoneNumber = phoneNumber;
    }

    /**
     * 获取用户所属家庭成员关系列表
     *
     * @return 返回当前用户的所有家庭成员关系列表，类型为ArrayList<Membership>
     *
     * <p>此方法用于获取用户与各个家庭之间的关联关系列表，每个Membership对象包含家庭ID、
     * 加入时间和在家庭中的身份等信息。返回的是成员变量的直接引用，外部修改会影响内部状态。</p>
     *
     * @see Membership 家庭成员关系类，包含家庭关联信息
     */
    public ArrayList<Membership> getMemberships() {
        return memberships;
    }
    /**
     * 添加用户与家庭的关联关系
     *
     * @param membership 要添加的家庭成员关系对象，包含家庭ID、加入时间和身份等信息
     *
     * <p>此方法用于建立用户与家庭之间的关联关系。当用户加入一个新家庭时调用，
     * 会将Membership对象添加到用户的成员关系列表中。
     * 方法会检查参数是否为null，避免添加无效的成员关系。</p>
     *
     * @see Membership 家庭成员关系类，包含家庭关联信息
     */
    public void addMembership(Membership membership){
        if(membership == null) return;  // 空值检查，避免添加无效成员关系
        memberships.add(membership);    // 将有效的成员关系添加到列表中
    }
    /**
     * 移除用户与家庭的关联关系
     *
     * @param membership 要移除的家庭成员关系对象，包含家庭ID、加入时间和身份等信息
     *
     * <p>此方法用于解除用户与家庭之间的关联关系。当用户需要从某个家庭中移除时调用，
     * 会将指定的Membership对象从用户的成员关系列表中删除。
     * 方法会检查参数是否为null，避免移除无效的成员关系。</p>
     *
     * @see Membership 家庭成员关系类，包含家庭关联信息
     */
    public void removeMembership(Membership membership){
        if(membership == null) return;  // 空值检查，避免移除无效成员关系
        memberships.remove(membership); // 从成员关系列表中移除指定的关系对象
    }

    /**
     * 重写equals方法，用于判断两个用户对象是否相等
     *
     * @param o 要比较的对象
     * @return 如果对象是同一个实例返回true；如果不是User类型返回false；
     *         否则比较用户ID，相同则返回true，不同则返回false
     *
     * <p>此方法实现了对象相等性判断的逻辑，基于以下规则：
     * 1. 如果比较的是同一个对象实例，直接返回true
     * 2. 如果对象不是User类型或其子类，返回false
     * 3. 比较两个User对象的userId字段，相同则认为对象相等</p>
     *
     */
    @Override
    public boolean equals(Object o) {
        // 检查是否是同一对象引用
        if (this == o) return true;
        // 检查对象是否为null或不是User类型
        if (!(o instanceof User)) return false;
        // 向下转型为User类型以便访问userId字段
        User t = (User) o;
        // 比较两个用户的ID是否相同
        return this.userId == t.userId;
    }
    /**
     * 重写toString方法，返回用户对象的字符串表示形式
     *
     * @return 返回包含用户基本信息的格式化字符串，格式为：
     *         "User{userId=xxx, loginName='xxx', userName='xxx', phoneNumber='xxx'}"
     *
     * <p>此方法用于生成用户对象的可读字符串表示，包含用户ID、登录名、真实姓名和电话号码等关键信息。
     * 主要用于调试和日志记录，方便查看用户对象的状态。</p>
     *
     * <p>注意：此方法不包含敏感信息如密码，也不包含成员关系信息。</p>
     */
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", loginName='" + loginName + '\'' +
                ", userName='" + userName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }

}
