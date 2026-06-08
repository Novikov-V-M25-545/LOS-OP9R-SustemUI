package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ FlowRowScopeInstance f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FlowRowScopeInstance flowRowScopeInstance = this.f$0;
        float f = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        ShortcutHelperSharedComponentsKt.m2303ShortcutOrSeparatorziNgDLE(flowRowScopeInstance, f, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
