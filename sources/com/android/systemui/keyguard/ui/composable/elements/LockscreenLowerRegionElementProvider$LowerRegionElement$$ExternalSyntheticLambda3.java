package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenLowerRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenLowerRegionElementProvider$LowerRegionElement$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ LockscreenLowerRegionElementProvider.LowerRegionElement f$0;
    public /* synthetic */ LockscreenScope f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LockscreenLowerRegionElementProvider.LowerRegionElement lowerRegionElement = this.f$0;
        LockscreenScope lockscreenScope = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        lowerRegionElement.LockscreenElement(lockscreenScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
