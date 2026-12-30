package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * LoginService 单元测试，覆盖 V1.0 的全部 4 条验收标准（AC-1 ~ AC-4）。
 */
public class LoginServiceTest {

    private final LoginService service = new LoginService();

    /** AC-1：输入正确的用户名和密码，返回以 TOKEN- 开头的非空 Token 字符串。 */
    @Test
    void testValidLogin() {
        String token = service.login("admin", "password123");
        assertNotNull(token, "合法凭证登录应返回非空 Token");
        assertTrue(token.startsWith("TOKEN-"), "Token 应以 TOKEN- 开头");
    }

    /** AC-2：正确用户名 + 错误密码，返回 null。 */
    @Test
    void testWrongPassword() {
        assertNull(service.login("admin", "wrongpass"), "密码错误应返回 null");
        assertNull(new LoginService().login("admin", "Password123"), "错误密码应返回null");
    }

    /** AC-3：用户名或密码为空（null 或 ""），返回 null；覆盖 6 种空值组合。 */
    @Test
    void testEmptyInputs() {
        // 1. 用户名 null + 密码 null
        assertNull(service.login(null, null));
        // 2. 用户名 null + 密码 ""
        assertNull(service.login(null, ""));
        // 3. 用户名 "" + 密码 null
        assertNull(service.login("", null));
        // 4. 用户名 "" + 密码 ""
        assertNull(service.login("", ""));
        // 5. 用户名 null + 正确密码
        assertNull(service.login(null, "password123"));
        // 6. 正确用户名 + 密码 null
        assertNull(service.login("admin", null));
    }

    /** AC-4：用户名不存在，返回 null。 */
    @Test
    void testUserNotFound() {
        assertNull(service.login("unknown_user", "password123"), "用户名不存在应返回 null");
    }
}
