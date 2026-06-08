package com.android.wm.shell.common;

import android.graphics.Rect;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Lazy f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zContains;
        switch (this.$r8$classId) {
            case 0:
                zContains = this.f$0.contains((Rect) this.f$1.getValue());
                break;
            default:
                zContains = this.f$0.contains((Rect) this.f$1.getValue());
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
