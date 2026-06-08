package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SingleSurfaceLetterboxController$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ Rect f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SurfaceControl.Transaction transaction = this.f$0;
        Rect rect = this.f$1;
        SurfaceControl surfaceControl = (SurfaceControl) obj;
        transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(surfaceControl, rect.width(), rect.height()).setVisibility(surfaceControl, !rect.isEmpty());
        return Unit.INSTANCE;
    }
}
