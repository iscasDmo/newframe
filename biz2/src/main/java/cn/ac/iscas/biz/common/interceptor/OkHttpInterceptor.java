package cn.ac.iscas.biz.common.interceptor;

import lombok.extern.slf4j.Slf4j;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

/**
 *
 * @author zhuquanwen
 * @date 2021/8/1 17:38
 */
@Slf4j
public class OkHttpInterceptor implements Interceptor {
    @Override
    public @NotNull Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        log.debug("------okhttp调用前拦截-----------");
        Response response = chain.proceed(request);
        log.debug("------okhttp调用后拦截-----------");
        return response;
    }

}
