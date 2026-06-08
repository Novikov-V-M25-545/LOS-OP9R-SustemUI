package com.android.systemui;

import android.os.Handler;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.contextualeducation.GestureType;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda21 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda21(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
                boolean z = this.f$1;
                String str = this.f$2;
                Handler handler = anonymousClass1.this$0.mHandler;
                LauncherProxyService$1$$ExternalSyntheticLambda21 launcherProxyService$1$$ExternalSyntheticLambda21 = new LauncherProxyService$1$$ExternalSyntheticLambda21(i);
                launcherProxyService$1$$ExternalSyntheticLambda21.f$0 = anonymousClass1;
                launcherProxyService$1$$ExternalSyntheticLambda21.f$1 = z;
                launcherProxyService$1$$ExternalSyntheticLambda21.f$2 = str;
                VarHandle.storeStoreFence();
                handler.post(launcherProxyService$1$$ExternalSyntheticLambda21);
                break;
            default:
                LauncherProxyService.AnonymousClass1 anonymousClass12 = this.f$0;
                boolean z2 = this.f$1;
                String str2 = this.f$2;
                LauncherProxyService launcherProxyService = anonymousClass12.this$0;
                GestureType gestureTypeValueOf = GestureType.valueOf(str2);
                for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                    ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).updateContextualEduStats(z2, gestureTypeValueOf);
                }
                break;
        }
    }
}
