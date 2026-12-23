package com.devcycle.sdk.server.common.api;

import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Duration;

import org.junit.Assert;
import org.junit.Test;

import okhttp3.OkHttpClient;

public class APIUtilsTest {

    @Test
    public void applyRestOptions_withTimeouts_setsTimeouts() {
        IRestOptions restOptions = mock(IRestOptions.class, CALLS_REAL_METHODS);
        when(restOptions.getConnectTimeout()).thenReturn(Duration.ofMillis(100));
        when(restOptions.getReadTimeout()).thenReturn(Duration.ofMillis(200));
        when(restOptions.getWriteTimeout()).thenReturn(Duration.ofMillis(300));
        when(restOptions.getCallTimeout()).thenReturn(Duration.ofMillis(400));
        OkHttpClient.Builder builder = new OkHttpClient.Builder();

        APIUtils.applyRestOptions(restOptions, builder);

        OkHttpClient client = builder.build();
        Assert.assertEquals(100, client.connectTimeoutMillis());
        Assert.assertEquals(200, client.readTimeoutMillis());
        Assert.assertEquals(300, client.writeTimeoutMillis());
        Assert.assertEquals(400, client.callTimeoutMillis());
    }

    @Test
    public void applyRestOptions_withoutTimeouts_keepsDefaultTimeouts() {
        IRestOptions restOptions = mock(IRestOptions.class, CALLS_REAL_METHODS);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();

        APIUtils.applyRestOptions(restOptions, builder);

        OkHttpClient client = builder.build();
        Assert.assertEquals(10000, client.connectTimeoutMillis());
        Assert.assertEquals(10000, client.readTimeoutMillis());
        Assert.assertEquals(10000, client.writeTimeoutMillis());
        Assert.assertEquals(0, client.callTimeoutMillis());
    }
}
