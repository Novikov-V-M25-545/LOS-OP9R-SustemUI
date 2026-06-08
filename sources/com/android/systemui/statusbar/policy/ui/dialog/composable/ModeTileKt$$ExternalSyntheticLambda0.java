package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModeTileKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ModeTileType f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ ModeTileViewModel f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4;
        ModeTileType modeTileType = this.f$0;
        Modifier modifier = this.f$1;
        State state = this.f$2;
        ModeTileViewModel modeTileViewModel = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTile.<anonymous> (ModeTile.kt:82)");
            }
            long j = ((Color) state.getValue()).value;
            int iOrdinal = modeTileType.ordinal();
            if (iOrdinal == 0) {
                roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(16));
            } else if (iOrdinal == 1) {
                float f = 28;
                roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m183RoundedCornerShapea9UjIt4$default(Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 0.0f, 0.0f, 12);
            } else if (iOrdinal == 2) {
                roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.RoundedCornerShape(0);
            } else if (iOrdinal == 3) {
                float f2 = 28;
                roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m183RoundedCornerShapea9UjIt4$default(0.0f, 0.0f, Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2), 3);
            } else {
                if (iOrdinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.RoundedCornerShape(28);
            }
            RoundedCornerShape roundedCornerShape = roundedCornerShapeM181RoundedCornerShape0680j_4;
            ModeTileKt$$ExternalSyntheticLambda2 modeTileKt$$ExternalSyntheticLambda2 = new ModeTileKt$$ExternalSyntheticLambda2();
            modeTileKt$$ExternalSyntheticLambda2.f$0 = modeTileViewModel;
            VarHandle.storeStoreFence();
            SurfaceKt.m300SurfaceT9BRK9s(modifier, roundedCornerShape, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(834569461, true, modeTileKt$$ExternalSyntheticLambda2, composer, 54), composer, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
