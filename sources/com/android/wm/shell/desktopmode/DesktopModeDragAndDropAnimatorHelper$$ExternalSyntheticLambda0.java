package com.android.wm.shell.desktopmode;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ TransitionInfo.Change f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SurfaceControl.Transaction transaction = this.f$0;
        transaction.show(this.f$1.getLeash());
        transaction.apply();
        return Unit.INSTANCE;
    }
}
