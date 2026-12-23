package com.devcycle.sdk.server.local;

import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Duration;

import org.junit.Assert;
import org.junit.Test;

import com.devcycle.sdk.server.common.api.IDevCycleApi;
import com.devcycle.sdk.server.common.api.IRestOptions;
import com.devcycle.sdk.server.local.api.DevCycleLocalApiClient;
import com.devcycle.sdk.server.local.model.DevCycleLocalOptions;

public class DevCycleLocalApiClientTest {

    @Test
    public void callTimeoutOfRestOptions_overridesConfigRequestTimeout() {
        IRestOptions restOptions = mock(IRestOptions.class, CALLS_REAL_METHODS);
        when(restOptions.getCallTimeout()).thenReturn(Duration.ofSeconds(2));
        DevCycleLocalOptions options = DevCycleLocalOptions.builder()
                .configRequestTimeoutMs(5000)
                .restOptions(restOptions)
                .build();

        IDevCycleApi api = new DevCycleLocalApiClient("server-test", options).initialize();

        Assert.assertEquals(Duration.ofSeconds(2).toNanos(), api.getConfig("server-test", null, null).timeout().timeoutNanos());
    }

    @Test
    public void configRequestTimeout_isUsedWithoutCallTimeoutInRestOptions() {
        DevCycleLocalOptions options = DevCycleLocalOptions.builder()
                .configRequestTimeoutMs(5000)
                .restOptions(mock(IRestOptions.class, CALLS_REAL_METHODS))
                .build();

        IDevCycleApi api = new DevCycleLocalApiClient("server-test", options).initialize();

        Assert.assertEquals(Duration.ofSeconds(5).toNanos(), api.getConfig("server-test", null, null).timeout().timeoutNanos());
    }
}
