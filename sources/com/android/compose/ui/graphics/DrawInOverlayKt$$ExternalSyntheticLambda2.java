package com.android.compose.ui.graphics;

import android.view.ViewGroupOverlay;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DrawInOverlayKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ViewGroupOverlay f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ViewGroupOverlay viewGroupOverlay = this.f$0;
        Function1 function1 = this.f$1;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        DrawInOverlayKt.FullScreenComposeViewInOverlay(viewGroupOverlay, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i);
        return Unit.INSTANCE;
    }
}
