package com.android.wm.shell.onehanded;

import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.onehanded.OneHandedController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneHandedController.OneHandedImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OneHandedController.OneHandedImpl oneHandedImpl = this.f$0;
                oneHandedImpl.this$0.mDisplayAreaOrganizer.mTransitionCallbacks.add((WMShell.AnonymousClass11) this.f$1);
                break;
            default:
                this.f$0.this$0.mEventCallback = (WMShell.AnonymousClass10) this.f$1;
                break;
        }
    }
}
