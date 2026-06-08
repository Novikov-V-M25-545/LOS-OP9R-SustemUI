package com.android.wm.shell.windowdecor;

import android.view.SurfaceControl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new SurfaceControl.Builder();
            case 1:
                return new SurfaceControl.Transaction();
            case 2:
                return new SurfaceControl.Builder();
            default:
                return new SurfaceControl.Transaction();
        }
    }
}
