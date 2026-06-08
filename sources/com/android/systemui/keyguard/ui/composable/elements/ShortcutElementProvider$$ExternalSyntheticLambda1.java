package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ShortcutElementProvider f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Modifier f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        boolean z = this.f$1;
        Modifier modifier = this.f$4;
        ((Integer) obj2).getClass();
        shortcutElementProvider.Shortcut(RecomposeScopeImplKt.updateChangedFlags(49), (Composer) obj, modifier, z);
        return Unit.INSTANCE;
    }
}
