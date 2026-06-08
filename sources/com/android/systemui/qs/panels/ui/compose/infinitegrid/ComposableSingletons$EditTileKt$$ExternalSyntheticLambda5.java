package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ComposableSingletons$EditTileKt$$ExternalSyntheticLambda5 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        EditModeHeaderState editModeHeaderState = (EditModeHeaderState) obj2;
        Composer composer = (Composer) obj3;
        ((Integer) obj4).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$1196673478.<anonymous> (EditTile.kt:624)");
        }
        ComposableSingletons$EditTileKt$$ExternalSyntheticLambda8 composableSingletons$EditTileKt$$ExternalSyntheticLambda8 = new ComposableSingletons$EditTileKt$$ExternalSyntheticLambda8();
        composableSingletons$EditTileKt$$ExternalSyntheticLambda8.f$0 = editModeHeaderState;
        VarHandle.storeStoreFence();
        EditTileKt.EditGridHeader(null, ComposableLambdaKt.rememberComposableLambda(483015496, true, composableSingletons$EditTileKt$$ExternalSyntheticLambda8, composer, 54), composer, 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
