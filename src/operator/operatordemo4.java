package operator;

import com.sun.jdi.PathSearchingVirtualMachine;

public class operatordemo4 {
    static void main() {
        short s1 = 100;
        short s2 = 200;
        //byte b = s1 + s2;(error)
        //300二进制 00000000 00000000 00000001 10010100
        //强制转换为byte：10010100
        byte b = (byte) (s1 + s2);
        System.out.println(b);//（44）

        //修改方案
        int b2 = s1 + s2;
        System.out.println(b2);//300
    }
}
