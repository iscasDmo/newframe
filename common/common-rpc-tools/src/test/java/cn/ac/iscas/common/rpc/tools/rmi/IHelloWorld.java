package cn.ac.iscas.common.rpc.tools.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * RMI接口定义
 *
 * @author zhuquanwen

 * @date 2020/11/21 18:57

 */
public interface IHelloWorld extends Remote {
    void sayHello(String name) throws RemoteException;
}
