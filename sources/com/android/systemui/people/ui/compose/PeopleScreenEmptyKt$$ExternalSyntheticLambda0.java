package com.android.systemui.people.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleScreenEmptyKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Modifier modifier = this.f$1;
        ((Integer) obj2).getClass();
        PeopleScreenEmptyKt.PeopleScreenEmpty(RecomposeScopeImplKt.updateChangedFlags(1), (Composer) obj, modifier, function0);
        return Unit.INSTANCE;
    }
}
