package cn.ac.iscas.common.compress.tools.rar;

import com.github.junrar.UnrarCallback;
import com.github.junrar.volume.Volume;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;

/**
 * rar工具测试
 *
 * @author zhuquanwen
 * @date 2020/3/14 16:19
 * 
 */
class RarUtilsTests {

    @Test
    void test() throws Exception {
        String outFilePath = "F:\\项目\\小卫星\\a";
        RarUtils.unrar("F:\\\u9879\u76ee\\\u5c0f\u536b\u661f\\ProducerConsumer.rar", outFilePath, new UnrarCallback() {
            int currentProgress = -1;
            @Override
            public boolean isNextVolumeReady(Volume volume) {
                return true;
            }
            @Override
            public void volumeProgressChanged(long l, long l1) {
                int progress = (int)((double)l/l1*100);
                if(currentProgress != progress){
                    currentProgress = progress;
                    System.out.println("Unrar :" + progress);
                }
            }
        });
        Assertions.assertTrue(new File(outFilePath).exists());
    }
}
