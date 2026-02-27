package cn.ac.iscas.common.rules.tools.drools;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.io.Resource;
import org.kie.api.runtime.KieContainer;
import org.kie.internal.io.ResourceFactory;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 *  https://blog.csdn.net/chy_18883701161/article/details/124027004
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/11/8 8:48
 */

public class DroolsService {
    private volatile KieContainer kieContainer;

    public KieContainer getKieContainer(List<Resource> resources) {

        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
        resources.forEach(kieFileSystem::write);
        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();
        KieModule kieModule = kieBuilder.getKieModule();
        return kieServices.newKieContainer(kieModule.getReleaseId());
    }

    public KieContainer getKieContainer() throws IOException {
        if (kieContainer == null) {
            synchronized (this) {
                if (kieContainer == null) {
                    List<Resource> resources = new ArrayList<>();
                    // 获取resources下rules中的文件
                    Enumeration<URL> urls = Thread.currentThread().getContextClassLoader().getResources("rules");
                    while (urls.hasMoreElements()) {
                        URL url = urls.nextElement();
                        if (url != null) {
                            String protocol = url.getProtocol();
                            if ("file".equals(protocol)) {
                                String packagePath = url.getPath().replaceAll("%20", " ");
                                // 遍历文件并加入到resources
                                File[] files = new File(packagePath).listFiles(file -> (file.isFile() && file.getName().endsWith(".drl")));
                                if (files != null) {
                                    Arrays.stream(files).forEach(file -> resources.add(ResourceFactory.newFileResource(file)));
                                }
                            } else if ("jar".equals(protocol)) {
                                JarURLConnection jarUrlConnection = (JarURLConnection) url.openConnection();
                                if (jarUrlConnection != null) {
                                    JarFile jarFile = jarUrlConnection.getJarFile();
                                    if (jarFile != null) {
                                        Enumeration<JarEntry> jarEntries = jarFile.entries();
                                        while (jarEntries.hasMoreElements()) {
                                            JarEntry jarEntry = jarEntries.nextElement();
                                            String jarEntryName = jarEntry.getName();
                                            if (jarEntryName.endsWith(".drl") && !jarEntry.isDirectory()) {
                                                InputStream inputStream = jarFile.getInputStream(jarEntry);
                                                // 加入到resources
                                                resources.add(ResourceFactory.newInputStreamResource(inputStream));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    kieContainer = getKieContainer(resources);
                }
            }
        }
        return kieContainer;
    }
}
