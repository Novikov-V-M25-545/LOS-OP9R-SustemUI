package com.android.wm.shell.freeform;

import android.os.IBinder;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda11 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IBinder f$0;
    public /* synthetic */ IBinder f$1;

    public /* synthetic */ FreeformTaskTransitionObserver$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((DesktopInOrderTransitionObserver) obj).onTransitionMerged(this.f$0, this.f$1);
                break;
            case 1:
                ((DesksTransitionObserver) obj).onTransitionMerged(this.f$0, this.f$1);
                break;
            default:
                ((DesktopImmersiveController) obj).onTransitionMerged(this.f$0, this.f$1);
                break;
        }
    }
}
