package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.statusbar.KeyguardIndicationController;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ ShortcutElementProvider f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Flow f$2;
    public /* synthetic */ Flow f$3;
    public /* synthetic */ KeyguardIndicationController f$4;
    public /* synthetic */ KeyguardQuickAffordanceViewBinder f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        int i = this.f$1;
        Flow flow = this.f$2;
        Flow flow2 = this.f$3;
        KeyguardIndicationController keyguardIndicationController = this.f$4;
        KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.f$5;
        Modifier modifier = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).getClass();
        shortcutElementProvider.Shortcut(i, flow, flow2, keyguardIndicationController, keyguardQuickAffordanceViewBinder, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
