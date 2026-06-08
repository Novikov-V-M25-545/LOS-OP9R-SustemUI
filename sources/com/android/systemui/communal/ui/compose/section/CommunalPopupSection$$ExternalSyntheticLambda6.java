package com.android.systemui.communal.ui.compose.section;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalPopupSection$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ CommunalPopupSection f$0;
    public /* synthetic */ AnimatedVisibilityScope f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CommunalPopupSection communalPopupSection = this.f$0;
        AnimatedVisibilityScope animatedVisibilityScope = this.f$1;
        Function0 function0 = this.f$2;
        Function0 function02 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        communalPopupSection.ButtonToEditWidgets(animatedVisibilityScope, function0, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
