package com.android.systemui.statusbar;

import android.util.IndentingPrintWriter;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenShadeQsTransitionController extends AbstractLockscreenShadeTransitionController {
    public boolean isTransitioningToFullShade;
    public float qsDragDownAmount;
    public Function0 qsProvider;
    public float qsSquishStartFraction;
    public int qsSquishTransitionDistance;
    public float qsSquishTransitionFraction;
    public int qsTransitionDistance;
    public float qsTransitionFraction;
    public int qsTransitionStartDelay;

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void dump(IndentingPrintWriter indentingPrintWriter) {
        int i = this.qsTransitionDistance;
        int i2 = this.qsTransitionStartDelay;
        int i3 = this.qsSquishTransitionDistance;
        float f = this.qsSquishStartFraction;
        float f2 = this.dragDownAmount;
        float f3 = this.qsDragDownAmount;
        float f4 = this.qsTransitionFraction;
        float f5 = this.qsSquishTransitionFraction;
        boolean z = this.isTransitioningToFullShade;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "\n            Resources:\n              qsTransitionDistance: ", "\n              qsTransitionStartDelay: ", "\n              qsSquishTransitionDistance: ");
        sbM.append(i3);
        sbM.append("\n              qsSquishStartFraction: ");
        sbM.append(f);
        sbM.append("\n            State:\n              dragDownAmount: ");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, f2, "\n              qsDragDownAmount: ", f3, "\n              qsDragFraction: ");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, f4, "\n              qsSquishFraction: ", f5, "\n              isTransitioningToFullShade: ");
        sbM.append(z);
        sbM.append("\n        ");
        indentingPrintWriter.println(StringsKt__IndentKt.trimIndent(sbM.toString()));
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void updateResources() {
        this.qsTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_distance);
        this.qsTransitionStartDelay = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_delay);
        this.qsSquishTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_qs_squish_transition_distance);
        float f = this.context.getResources().getFloat(R.dimen.lockscreen_shade_qs_squish_start_fraction);
        this.qsSquishStartFraction = f;
        this.qsSquishTransitionFraction = Math.max(this.qsSquishTransitionFraction, f);
    }
}
