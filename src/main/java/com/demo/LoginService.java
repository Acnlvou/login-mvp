package com.demo;

/**
 * V1.0 基础登录验证服务。
 *
 * <p>使用类内部静态常量模拟数据库中的合法凭证。</p>
 */
public class LoginService {

    /** 模拟数据库中的合法用户名。 */
    private static final String VALID_USER = "admin";

    /** 模拟数据库中的合法密码。 */
    private static final String VALID_PASS = "password123";

    /**
     * 校验用户名与密码。
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录成功时返回以 {@code TOKEN-} 开头的非空 Token 字符串；失败时返回 {@code null}
     */
    public String login(String username, String password) {
        // 对应 AC-3：用户名或密码为空（null 或 ""）时直接拒绝
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }
        // 对应 AC-1：用户名与密码均匹配合法凭证
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            return "TOKEN-" + System.currentTimeMillis();
        }
        // 对应 AC-2 / AC-4：密码错误或用户名不存在
        return null;
    }
}
