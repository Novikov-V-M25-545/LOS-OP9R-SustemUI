package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda45 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        Function1 function1 = this.f$1;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
        if (z) {
            function1.invoke(layoutCoordinates);
        }
        return Unit.INSTANCE;
    }
}
