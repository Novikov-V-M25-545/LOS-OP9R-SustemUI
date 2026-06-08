package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockIconElementProvider$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ LockIconElementProvider f$0;
    public /* synthetic */ Color f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LockIconElementProvider lockIconElementProvider = this.f$0;
        Color color = this.f$1;
        Modifier modifier = this.f$2;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        lockIconElementProvider.m2326LockIconxlTTphs(color, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i);
        return Unit.INSTANCE;
    }
}
