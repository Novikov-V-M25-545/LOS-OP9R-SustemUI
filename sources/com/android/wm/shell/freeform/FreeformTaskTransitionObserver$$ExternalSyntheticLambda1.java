package com.android.wm.shell.freeform;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IBinder f$0;
    public /* synthetic */ TransitionInfo f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;

    public /* synthetic */ FreeformTaskTransitionObserver$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((DesktopInOrderTransitionObserver) obj).onTransitionReady(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
            default:
                ((DesktopImmersiveController) obj).onTransitionReady(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
