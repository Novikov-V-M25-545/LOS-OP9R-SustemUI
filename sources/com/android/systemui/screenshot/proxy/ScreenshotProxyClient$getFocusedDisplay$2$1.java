package com.android.systemui.screenshot.proxy;

import com.android.internal.infra.ServiceConnector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotProxyClient$getFocusedDisplay$2$1 implements ServiceConnector.Job {
    public static final ScreenshotProxyClient$getFocusedDisplay$2$1 INSTANCE = new ScreenshotProxyClient$getFocusedDisplay$2$1();

    public final Object run(Object obj) {
        return Integer.valueOf(((IScreenshotProxy) obj).getFocusedDisplay());
    }
}
