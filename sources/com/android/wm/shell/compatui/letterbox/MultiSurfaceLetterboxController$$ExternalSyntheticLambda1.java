package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MultiSurfaceLetterboxController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MultiSurfaceLetterboxController f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MultiSurfaceLetterboxController multiSurfaceLetterboxController = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        boolean z = this.f$2;
        for (SurfaceControl surfaceControl : (LetterboxSurfaces) obj) {
            multiSurfaceLetterboxController.getClass();
            if (surfaceControl != null) {
                transaction.setVisibility(surfaceControl, z);
            }
        }
        return Unit.INSTANCE;
    }
}
