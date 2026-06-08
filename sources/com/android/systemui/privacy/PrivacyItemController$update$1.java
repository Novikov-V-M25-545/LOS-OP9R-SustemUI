package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyItemController;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyItemController$update$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyItemController this$0;

    public /* synthetic */ PrivacyItemController$update$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.updateListAndNotifyChanges.run();
                return;
            case 1:
                PrivacyItemController privacyItemController = this.this$0;
                boolean zIsEmpty = privacyItemController.callbacks.isEmpty();
                boolean z = !zIsEmpty;
                if (privacyItemController.listening == z) {
                    return;
                }
                privacyItemController.listening = z;
                if (zIsEmpty) {
                    for (AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor : privacyItemController.privacyItemMonitors) {
                        synchronized (appOpsPrivacyItemMonitor.lock) {
                            appOpsPrivacyItemMonitor.callback = null;
                            appOpsPrivacyItemMonitor.setListeningStateLocked();
                            break;
                        }
                    }
                    privacyItemController.update$4$1();
                    return;
                }
                for (AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor2 : privacyItemController.privacyItemMonitors) {
                    PrivacyItemController$privacyItemMonitorCallback$1 privacyItemController$privacyItemMonitorCallback$1 = privacyItemController.privacyItemMonitorCallback;
                    synchronized (appOpsPrivacyItemMonitor2.lock) {
                        appOpsPrivacyItemMonitor2.callback = privacyItemController$privacyItemMonitorCallback$1;
                        appOpsPrivacyItemMonitor2.setListeningStateLocked();
                        break;
                    }
                }
                privacyItemController.update$4$1();
                return;
            default:
                List privacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core = this.this$0.getPrivacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core();
                Iterator it = this.this$0.callbacks.iterator();
                while (it.hasNext()) {
                    PrivacyItemController.Callback callback = (PrivacyItemController.Callback) ((WeakReference) it.next()).get();
                    if (callback != null) {
                        callback.onPrivacyItemsChanged$1(privacyList$frameworks__base__packages__SystemUI__android_common__SystemUI_core);
                    }
                }
                return;
        }
    }
}
