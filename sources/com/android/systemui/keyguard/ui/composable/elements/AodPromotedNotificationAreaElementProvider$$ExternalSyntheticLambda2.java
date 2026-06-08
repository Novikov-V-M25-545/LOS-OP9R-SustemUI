package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ AodPromotedNotificationAreaElementProvider f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AodPromotedNotificationAreaElementProvider aodPromotedNotificationAreaElementProvider = this.f$0;
        LockscreenScope lockscreenScope = this.f$1;
        Modifier modifier = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        aodPromotedNotificationAreaElementProvider.AodPromotedNotificationArea(lockscreenScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
