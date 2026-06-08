package com.android.wm.shell.desktopmode;

import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0) obj).getClass();
                return new SurfaceControl.Transaction();
            default:
                EnterDesktopTaskTransitionHandler enterDesktopTaskTransitionHandler = (EnterDesktopTaskTransitionHandler) obj;
                enterDesktopTaskTransitionHandler.mInteractionJankMonitor.end(112);
                enterDesktopTaskTransitionHandler.mInteractionJankMonitor.end(144);
                return Unit.INSTANCE;
        }
    }
}
