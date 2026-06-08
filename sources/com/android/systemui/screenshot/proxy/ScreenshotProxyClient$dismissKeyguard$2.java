package com.android.systemui.screenshot.proxy;

import com.android.internal.infra.ServiceConnector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotProxyClient$dismissKeyguard$2 implements ServiceConnector.VoidJob {
    public /* synthetic */ ScreenshotProxyClient$dismissKeyguard$onDoneBinder$1 $onDoneBinder;

    public final void runNoResult(Object obj) {
        ((IScreenshotProxy) obj).dismissKeyguard(this.$onDoneBinder);
    }
}
