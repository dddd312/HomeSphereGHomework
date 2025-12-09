package UserAndHouseholdMange;

import java.util.Date;

/**
 * 存储用户加入家庭的时间及身份，关联起用户和家庭
 */
public class Membership {
    /**加入时间*/
    private Date joinDate;
    /**角色*/
    private String role;
    /**对应用户*/
    private User user;
    /**对应家庭*/
    private Household household;


    /**
     * 构造函数，创建一个新的家庭成员关系对象
     * @param joinDate 成员加入家庭的日期，不能为null
     * @param role 成员在家庭中的角色，不能为null
     * @param user 关联的用户对象，不能为null
     * @param household 关联的家庭对象，不能为null
     * @throws IllegalStateException 如果任何参数为null时抛出
     */
    public Membership(Date joinDate, String role, User user, Household household) {
        // 检查所有参数是否为null，确保对象构造时的完整性
        if(joinDate == null || role == null || user == null || household == null){
            throw new IllegalStateException("joinDate, role, user and household can not be null");
        }
        // 初始化成员属性
        this.joinDate = joinDate;
        this.role = role;
        this.user = user;
        this.household = household;
    }

    //get

    /**
     * 获取成员加入家庭的日期
     * @return 返回成员加入家庭的日期对象，不会为null
     */
    public Date getJoinDate() {
        return joinDate;
    }
    /**
     * 获取成员在家庭中的角色
     * @return 返回成员的角色字符串，不会为null
     */
    public String getRole() {
        return role;
    }
    /**
     * 获取关联的用户对象
     * @return 返回当前成员关联的用户对象，不会为null
     */
    public User getUser() {
        return user;
    }
    /**
     * 获取成员所属的家庭对象
     * @return 返回当前成员关联的家庭对象
     */
    public Household getHousehold() {
        return household;
    }
    /**
     * 设置成员在家庭中的角色
     * @param role 要设置的新角色，如果为null或空字符串则不进行任何操作
     */
    public void setRole(String role){
        if(role == null||role.isEmpty()) return;
        this.role = role;
    }

}
