package cn.ac.iscas.common.lua.tools;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaValue;

/**
 * 测试Lua调用Java
 *
 * @author zhuquanwen

 * @date 2021/1/2 18:26

 */
class LuaCallJavaTests {
    @Test
    void test() {
        String filePath = "D:\\ideaProjects\\newframe-branch-v3\\special\\common-lua-tools\\luaCallJava.lua";
        Globals globals = LuaJUtils.loadScriptFromFile(filePath);

        //测试无参
        LuaJUtils.callFunction(globals, "testCallJava1", LuaValue.valueOf("hello"));

        LuaValue luaValue = LuaJUtils.callFunction(globals, "testCallJava2", LuaValue.valueOf("hello"));
        System.out.println(luaValue.toString());
        Assertions.assertTrue(true);
    }
}
