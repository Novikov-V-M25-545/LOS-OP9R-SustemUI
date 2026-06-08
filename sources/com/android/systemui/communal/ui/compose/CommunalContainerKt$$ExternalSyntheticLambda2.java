package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                CommunalContainerKt.Scrimmed(composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            case 1:
                CommunalContainerKt.BackgroundTopScrim(composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            case 2:
                CommunalContainerKt.AnimatedLinearGradient(composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            case 3:
                CommunalContainerKt.StaticLinearGradient(composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            default:
                CommunalContainerKt.Background(composer, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
        }
        return Unit.INSTANCE;
    }
}
