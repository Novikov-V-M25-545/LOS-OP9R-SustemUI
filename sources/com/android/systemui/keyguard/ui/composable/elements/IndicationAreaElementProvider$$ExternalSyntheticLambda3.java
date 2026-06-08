package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.composable.elements.IndicationAreaElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IndicationAreaElementProvider$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$3;

    public /* synthetic */ IndicationAreaElementProvider$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                IndicationAreaElementProvider indicationAreaElementProvider = (IndicationAreaElementProvider) this.f$0;
                Modifier modifier = (Modifier) this.f$1;
                int i = this.f$3;
                ((Integer) obj2).getClass();
                indicationAreaElementProvider.IndicationArea(modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i);
                break;
            default:
                IndicationAreaElementProvider.IndicationAreaElement indicationAreaElement = (IndicationAreaElementProvider.IndicationAreaElement) this.f$0;
                LockscreenScope lockscreenScope = (LockscreenScope) this.f$1;
                int i2 = this.f$3;
                ((Integer) obj2).intValue();
                indicationAreaElement.LockscreenElement(lockscreenScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
