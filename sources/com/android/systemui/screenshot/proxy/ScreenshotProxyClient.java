package com.android.systemui.screenshot.proxy;

import android.content.Context;
import android.content.Intent;
import com.android.internal.infra.ServiceConnector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotProxyClient {
    public final ServiceConnector proxyConnector;

    public ScreenshotProxyClient(Context context) {
        this.proxyConnector = new ServiceConnector.Impl(context, new Intent(context, (Class<?>) ScreenshotProxyService.class), 1073741857, 0, ScreenshotProxyClient$proxyConnector$1.INSTANCE);
    }
}
