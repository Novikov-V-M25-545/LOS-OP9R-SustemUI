package com.android.systemui.statusbar.phone;

import android.view.View;
import android.view.ViewParent;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StatusBarRemoteInputCallback$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((View) obj).callOnClick();
                break;
            default:
                StatusBarRemoteInputCallback statusBarRemoteInputCallback = (StatusBarRemoteInputCallback) obj;
                View view = statusBarRemoteInputCallback.mPendingWorkRemoteInputView;
                if (view != null) {
                    ViewParent parent = view.getParent();
                    while (!(parent instanceof ExpandableNotificationRow)) {
                        if (parent != null) {
                            parent = parent.getParent();
                        }
                        break;
                    }
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) parent;
                    ViewParent parent2 = expandableNotificationRow.getParent();
                    if (parent2 instanceof NotificationStackScrollLayout) {
                        expandableNotificationRow.setUserExpanded(true, true);
                        expandableNotificationRow.notifyHeightChanged(false);
                        StatusBarRemoteInputCallback$$ExternalSyntheticLambda3 statusBarRemoteInputCallback$$ExternalSyntheticLambda3 = new StatusBarRemoteInputCallback$$ExternalSyntheticLambda3();
                        statusBarRemoteInputCallback$$ExternalSyntheticLambda3.f$0 = statusBarRemoteInputCallback;
                        statusBarRemoteInputCallback$$ExternalSyntheticLambda3.f$1 = (NotificationStackScrollLayout) parent2;
                        statusBarRemoteInputCallback$$ExternalSyntheticLambda3.f$2 = expandableNotificationRow;
                        VarHandle.storeStoreFence();
                        expandableNotificationRow.post(statusBarRemoteInputCallback$$ExternalSyntheticLambda3);
                    }
                    break;
                }
                break;
        }
    }
}
