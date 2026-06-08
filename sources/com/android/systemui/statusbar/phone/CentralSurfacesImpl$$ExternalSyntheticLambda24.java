package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda24 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CentralSurfacesImpl$$ExternalSyntheticLambda24(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((ShadeController) obj).makeExpandedInvisible();
                break;
            case 1:
                CentralSurfacesImpl.AnonymousClass3.Callback callback = (CentralSurfacesImpl.AnonymousClass3.Callback) obj;
                CentralSurfacesImpl.AnonymousClass3 anonymousClass3 = callback.this$1;
                NotificationShadeWindowController notificationShadeWindowController = anonymousClass3.this$0.mNotificationShadeWindowController;
                CentralSurfacesImpl$$ExternalSyntheticLambda17 centralSurfacesImpl$$ExternalSyntheticLambda17 = new CentralSurfacesImpl$$ExternalSyntheticLambda17();
                centralSurfacesImpl$$ExternalSyntheticLambda17.f$0 = callback;
                VarHandle.storeStoreFence();
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
                notificationShadeWindowControllerImpl.mListener = centralSurfacesImpl$$ExternalSyntheticLambda17;
                notificationShadeWindowControllerImpl.setForcePluginOpen(callback, anonymousClass3.mOverlays.size() != 0);
                break;
            default:
                CentralSurfacesImpl.this.mCommandQueueCallbacks.onCameraLaunchGestureDetected(4);
                break;
        }
    }
}
