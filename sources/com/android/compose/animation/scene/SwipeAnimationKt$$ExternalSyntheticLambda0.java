package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorizedFloatDecaySpec;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwipeAnimationKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TwoWayConverterImpl f$0;
    public /* synthetic */ VectorizedFloatDecaySpec f$1;
    public /* synthetic */ AnimationVector1D f$2;
    public /* synthetic */ AnimationVector1D f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TwoWayConverterImpl twoWayConverterImpl = this.f$0;
        VectorizedFloatDecaySpec vectorizedFloatDecaySpec = this.f$1;
        AnimationVector1D animationVector1D = this.f$2;
        AnimationVector1D animationVector1D2 = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        float fFloatValue = ((Number) twoWayConverterImpl.convertFromVector.invoke(vectorizedFloatDecaySpec.getValueFromNanos(((Long) obj).longValue() * 1000000, animationVector1D, animationVector1D2))).floatValue();
        boolean z = false;
        if (f >= f2 ? fFloatValue <= f2 : fFloatValue >= f2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
