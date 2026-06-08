package com.android.systemui;

import android.os.Handler;
import android.view.ViewConfiguration;
import com.android.systemui.LauncherProxyService;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
                int i = this.f$1;
                int i2 = this.f$2;
                LauncherProxyService.AnonymousClass1.sendEvent(0, i, i2, 0, 0);
                Handler handler = anonymousClass1.this$0.mHandler;
                LauncherProxyService$1$$ExternalSyntheticLambda5 launcherProxyService$1$$ExternalSyntheticLambda5 = new LauncherProxyService$1$$ExternalSyntheticLambda5(2);
                launcherProxyService$1$$ExternalSyntheticLambda5.f$0 = anonymousClass1;
                launcherProxyService$1$$ExternalSyntheticLambda5.f$1 = i;
                launcherProxyService$1$$ExternalSyntheticLambda5.f$2 = i2;
                VarHandle.storeStoreFence();
                handler.postDelayed(launcherProxyService$1$$ExternalSyntheticLambda5, ViewConfiguration.getLongPressTimeout());
                break;
            case 1:
                int i3 = this.f$1;
                int i4 = this.f$2;
                LauncherProxyService.AnonymousClass1.sendEvent(0, i3, i4, 0, 0);
                LauncherProxyService.AnonymousClass1.sendEvent(1, i3, i4, 0, 0);
                break;
            default:
                int i5 = this.f$1;
                int i6 = this.f$2;
                LauncherProxyService.AnonymousClass1.sendEvent(0, i5, i6, 1, 128);
                LauncherProxyService.AnonymousClass1.sendEvent(1, i5, i6, 0, 32);
                break;
        }
    }
}
