package com.android.systemui.dialog.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AlertDialogContentKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Function2 function2 = this.f$0;
        Function2 function22 = this.f$1;
        Function2 function23 = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        AlertDialogContentKt.AlertDialogButtons(function2, function22, function23, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
