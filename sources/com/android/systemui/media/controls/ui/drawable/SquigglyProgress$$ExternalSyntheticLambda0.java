package com.android.systemui.media.controls.ui.drawable;

import android.util.MathUtils;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SquigglyProgress$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SquigglyProgress f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f;
        float fLerpInvSat;
        SquigglyProgress squigglyProgress = this.f$0;
        float f2 = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        if (squigglyProgress.transitionEnabled) {
            float f3 = (squigglyProgress.transitionPeriods * squigglyProgress.waveLength) / 2.0f;
            fLerpInvSat = MathUtils.lerpInvSat(f2 + f3, f2 - f3, fFloatValue);
            f = fFloatValue2 * squigglyProgress.heightFraction * squigglyProgress.lineAmplitude;
        } else {
            f = fFloatValue2 * squigglyProgress.heightFraction;
            fLerpInvSat = squigglyProgress.lineAmplitude;
        }
        return Float.valueOf(f * fLerpInvSat);
    }
}
