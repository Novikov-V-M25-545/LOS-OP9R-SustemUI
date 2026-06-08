package com.android.systemui.screenshot;

import android.os.IBinder;
import android.os.IInterface;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ActionIntentExecutor$getCrossProfileConnector$1 implements Function {
    public static final ActionIntentExecutor$getCrossProfileConnector$1 INSTANCE = new ActionIntentExecutor$getCrossProfileConnector$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i = ScreenshotCrossProfileService$mBinder$1.$r8$clinit;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.screenshot.ICrossProfileService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICrossProfileService)) {
            return (ICrossProfileService) iInterfaceQueryLocalInterface;
        }
        ICrossProfileService$Stub$Proxy iCrossProfileService$Stub$Proxy = new ICrossProfileService$Stub$Proxy();
        iCrossProfileService$Stub$Proxy.mRemote = iBinder;
        return iCrossProfileService$Stub$Proxy;
    }
}
