package com.android.systemui.screenshot.appclips;

import android.os.IBinder;
import android.os.IInterface;
import com.android.systemui.screenshot.appclips.AppClipsScreenshotHelperService;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsCrossProcessHelper$$ExternalSyntheticLambda0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i = AppClipsScreenshotHelperService.AnonymousClass1.$r8$clinit;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAppClipsScreenshotHelperService)) {
            return (IAppClipsScreenshotHelperService) iInterfaceQueryLocalInterface;
        }
        IAppClipsScreenshotHelperService$Stub$Proxy iAppClipsScreenshotHelperService$Stub$Proxy = new IAppClipsScreenshotHelperService$Stub$Proxy();
        iAppClipsScreenshotHelperService$Stub$Proxy.mRemote = iBinder;
        return iAppClipsScreenshotHelperService$Stub$Proxy;
    }
}
