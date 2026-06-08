package com.android.systemui.screenshot.proxy;

import android.os.IBinder;
import android.os.IInterface;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenshotProxyClient$proxyConnector$1 implements Function {
    public static final ScreenshotProxyClient$proxyConnector$1 INSTANCE = new ScreenshotProxyClient$proxyConnector$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i = ScreenshotProxyService$mBinder$1.$r8$clinit;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.screenshot.proxy.IScreenshotProxy");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IScreenshotProxy)) {
            return (IScreenshotProxy) iInterfaceQueryLocalInterface;
        }
        IScreenshotProxy$Stub$Proxy iScreenshotProxy$Stub$Proxy = new IScreenshotProxy$Stub$Proxy();
        iScreenshotProxy$Stub$Proxy.mRemote = iBinder;
        return iScreenshotProxy$Stub$Proxy;
    }
}
