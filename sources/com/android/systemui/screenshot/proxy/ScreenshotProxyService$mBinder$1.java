package com.android.systemui.screenshot.proxy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.lifecycle.LifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotProxyService$mBinder$1 extends Binder implements IScreenshotProxy {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final /* synthetic */ ScreenshotProxyService this$0;

    public ScreenshotProxyService$mBinder$1(ScreenshotProxyService screenshotProxyService) {
        this.this$0 = screenshotProxyService;
        attachInterface(this, "com.android.systemui.screenshot.proxy.IScreenshotProxy");
    }

    @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
    public final void dismissKeyguard(IOnDoneCallback iOnDoneCallback) {
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(this.this$0.getLifecycle()), "IScreenshotProxy#dismissKeyguard", null, null, new ScreenshotProxyService$mBinder$1$dismissKeyguard$1(this.this$0, iOnDoneCallback, null), 6);
    }

    @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
    public final int getFocusedDisplay() {
        return ((Number) this.this$0.focusedDisplayId.$$delegate_0.getValue()).intValue();
    }

    @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
    public final boolean isNotificationShadeExpanded() {
        boolean z = !(this.this$0.mExpansionMgr.state == 0);
        MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("isNotificationShadeExpanded(): ", "ScreenshotProxyService", z);
        return z;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        IOnDoneCallback iOnDoneCallback;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.screenshot.proxy.IScreenshotProxy");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.screenshot.proxy.IScreenshotProxy");
            return true;
        }
        if (i == 1) {
            boolean zIsNotificationShadeExpanded = isNotificationShadeExpanded();
            parcel2.writeNoException();
            parcel2.writeBoolean(zIsNotificationShadeExpanded);
        } else if (i == 2) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                iOnDoneCallback = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.screenshot.proxy.IOnDoneCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOnDoneCallback)) {
                    IOnDoneCallback$Stub$Proxy iOnDoneCallback$Stub$Proxy = new IOnDoneCallback$Stub$Proxy();
                    iOnDoneCallback$Stub$Proxy.mRemote = strongBinder;
                    iOnDoneCallback = iOnDoneCallback$Stub$Proxy;
                } else {
                    iOnDoneCallback = (IOnDoneCallback) iInterfaceQueryLocalInterface;
                }
            }
            parcel.enforceNoDataAvail();
            dismissKeyguard(iOnDoneCallback);
            parcel2.writeNoException();
        } else {
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            int focusedDisplay = getFocusedDisplay();
            parcel2.writeNoException();
            parcel2.writeInt(focusedDisplay);
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
