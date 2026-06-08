package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ BarsDependentDimensions f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ DualSim f$2;
    public /* synthetic */ long f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        long j;
        long j2;
        float f;
        int i;
        BarsDependentDimensions barsDependentDimensions = this.f$0;
        int i2 = this.f$1;
        DualSim dualSim = this.f$2;
        SignalIconModel.Cellular cellular = dualSim.primary;
        long j3 = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        float f2 = drawScope.getLayoutDirection() == LayoutDirection.Rtl ? -1.0f : 1.0f;
        long jMo503getCenterF1C5BW0 = drawScope.mo503getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.transform.m490scale0AR0LA0(f2, 1.0f, jMo503getCenterF1C5BW0);
            int iMo589roundToPxR2X_6o = drawScope.mo589roundToPxR2X_6o(StackedMobileIconDimensions.BarsVerticalPaddingSp);
            int iMo589roundToPxR2X_6o2 = drawScope.mo589roundToPxR2X_6o(barsDependentDimensions.barsHorizontalPadding);
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) - ((i2 - 1) * iMo589roundToPxR2X_6o2)) / i2;
            float fMo57toPxR2X_6o = drawScope.mo57toPxR2X_6o(StackedMobileIconDimensions.SecondaryBarHeightSp);
            float fMo57toPxR2X_6o2 = drawScope.mo57toPxR2X_6o(barsDependentDimensions.barBaseHeight);
            if (1 <= i2) {
                float f3 = 0.0f;
                int i3 = 1;
                while (true) {
                    try {
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L)) - fMo57toPxR2X_6o;
                        SignalIconModel.Cellular cellular2 = dualSim.secondary;
                        if (i3 <= cellular2.numberOfLevels) {
                            f = fMo57toPxR2X_6o2;
                            j2 = jM485getSizeNHjbRc;
                            drawScope = drawScope;
                            try {
                                StackedMobileIconKt.m2591drawMobileIconBarn3YQ8UE$default(drawScope, cellular2.level, i3, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fMo57toPxR2X_6o)) & 4294967295L), j3);
                            } catch (Throwable th) {
                                th = th;
                                j = j2;
                                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j);
                                throw th;
                            }
                        } else {
                            f = fMo57toPxR2X_6o2;
                            j2 = jM485getSizeNHjbRc;
                        }
                        if (i3 <= cellular.numberOfLevels) {
                            float fMo57toPxR2X_6o3 = (drawScope.mo57toPxR2X_6o(StackedMobileIconDimensions.BarsLevelIncrementSp) * (i3 - 1)) + f;
                            i = iMo589roundToPxR2X_6o;
                            StackedMobileIconKt.m2591drawMobileIconBarn3YQ8UE$default(drawScope, cellular.level, i3, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - iMo589roundToPxR2X_6o) - fMo57toPxR2X_6o3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fMo57toPxR2X_6o3)) & 4294967295L), j3);
                        } else {
                            i = iMo589roundToPxR2X_6o;
                        }
                        f3 = fIntBitsToFloat + iMo589roundToPxR2X_6o2 + f3;
                        if (i3 == i2) {
                            break;
                        }
                        i3++;
                        fMo57toPxR2X_6o2 = f;
                        iMo589roundToPxR2X_6o = i;
                        jM485getSizeNHjbRc = j2;
                    } catch (Throwable th2) {
                        th = th2;
                        j2 = jM485getSizeNHjbRc;
                        j = j2;
                        SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j);
                        throw th;
                    }
                }
            } else {
                j2 = jM485getSizeNHjbRc;
            }
            if (cellular.showExclamationMark) {
                StackedMobileIconKt.m2590drawExclamationCutout4WTKRHQ(drawScope, j3);
            }
            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j2);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            j = jM485getSizeNHjbRc;
        }
    }
}
