package com.devcycle.sdk.server.common.api;

import com.devcycle.sdk.server.common.interceptor.CustomHeaderInterceptor;
import okhttp3.OkHttpClient;

public class APIUtils {
    public static void applyRestOptions(IRestOptions restOptions, OkHttpClient.Builder builder) {
        if (restOptions != null) {
            if (restOptions.getHostnameVerifier() != null) {
                builder.hostnameVerifier(restOptions.getHostnameVerifier());
            }

            if (restOptions.getProxy() != null) {
                builder.proxy(restOptions.getProxy());
            }
            if (restOptions.getProxyAuthenticator() != null) {
                builder.proxyAuthenticator(restOptions.getProxyAuthenticator());
            }
            if (restOptions.getProxySelector() != null) {
                builder.proxySelector(restOptions.getProxySelector());
            }

            if (restOptions.getConnectTimeout() != null) {
                builder.connectTimeout(restOptions.getConnectTimeout());
            }
            if (restOptions.getReadTimeout() != null) {
                builder.readTimeout(restOptions.getReadTimeout());
            }
            if (restOptions.getWriteTimeout() != null) {
                builder.writeTimeout(restOptions.getWriteTimeout());
            }
            if (restOptions.getCallTimeout() != null) {
                builder.callTimeout(restOptions.getCallTimeout());
            }

            if (restOptions.getSocketFactory() != null && restOptions.getTrustManager() != null) {
                builder.sslSocketFactory(restOptions.getSocketFactory(), restOptions.getTrustManager());
            }
            builder.addInterceptor(new CustomHeaderInterceptor(restOptions));
        }
    }
}
