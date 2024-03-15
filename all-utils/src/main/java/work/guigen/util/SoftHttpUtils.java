package work.guigen.util;

import com.fasterxml.jackson.databind.JavaType;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.HttpClientResponseHandler;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.HttpEntities;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import work.guigen.entity.SoftHttpResponse;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public class SoftHttpUtils {

    /**
     * GET接口返回List
     */
    public static <T> T getParameterized(String uri, Class<?> parametrized, Class<?>... parameterClasses) {
        SoftHttpResponse response = getResponse(uri);
        if (response.getCode() == 200 && StringUtils.isNotBlank(response.getBody())) {
            try {
                JavaType javaType = SoftJsonUtils.getJsonMapper().getTypeFactory()
                        .constructParametricType(parametrized, parameterClasses);
                return SoftJsonUtils.getJsonMapper().readValue(response.getBody(), javaType);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    /**
     * GET接口返回单个对象
     */
    public static <T> T getOne(String uri, Class<T> clazz) {
        SoftHttpResponse response = getResponse(uri);
        if (response.getCode() == 200 && StringUtils.isNotBlank(response.getBody())) {
            try {
                return SoftJsonUtils.getJsonMapper().readValue(response.getBody(), clazz);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    /**
     * GET接口返回单个对象
     */
    public static SoftHttpResponse getResponse(String uri) {
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            ClassicHttpRequest httpGet = ClassicRequestBuilder.get(uri).build();
            return httpclient.execute(httpGet, classicHttpResponse -> {
                String body = null;
                if (classicHttpResponse.getCode() == 200) {
                    body = getContent(classicHttpResponse);
                } else {
                    // 如果返回值不为200的话，打印返回的结果
                    printlnResponse(classicHttpResponse);
                }
                return SoftHttpResponse.builder()
                        .code(classicHttpResponse.getCode())
                        .reasonPhrase(classicHttpResponse.getReasonPhrase())
                        .body(body)
                        .build();
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int getCode(ClassicHttpResponse response) {
        return response.getCode();
    }

    public static String getContent(ClassicHttpResponse response) {
        try {
            InputStream inputStream = response.getEntity().getContent();
            return IOUtils.toString(inputStream, Charset.defaultCharset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void printlnResponse(ClassicHttpResponse response) {
        System.out.println("code:" + getCode(response));
        try {
            System.out.println(IOUtils.toString(response.getEntity().getContent(), Charset.defaultCharset()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * POST接口
     */
    public static <T> void post(String uri, T entity) {
        post(uri, entity, getDefaultResponseHandler());
    }

    public static <T> void post(String uri, T entity, HttpClientResponseHandler<? extends T> responseHandler) {
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            ClassicHttpRequest httpPost = ClassicRequestBuilder.post(uri).setEntity(HttpEntities.create(outputStream -> {
                SoftJsonUtils.getJsonMapper().writeValue(outputStream, entity);
                outputStream.flush();
            }, ContentType.APPLICATION_JSON)).setHeader("content-type", "application/json").build();
            httpclient.execute(httpPost, responseHandler);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 默认的处理response的方式
     */
    public static <T> HttpClientResponseHandler<? extends T> getDefaultResponseHandler() {
        return response -> {
            // println
            System.out.println(response.getCode() + " " + response.getReasonPhrase());
            final HttpEntity entity2 = response.getEntity();
            EntityUtils.consume(entity2);
            return null;
        };
    }

}
