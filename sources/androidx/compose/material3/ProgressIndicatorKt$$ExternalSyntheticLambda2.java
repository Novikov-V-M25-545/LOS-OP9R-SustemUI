package androidx.compose.material3;

import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.material3.tokens.MotionTokens;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda2 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = (KeyframesSpec.KeyframesSpecConfig) obj;
        keyframesSpecConfig.durationMillis = 6000;
        Float fValueOf = Float.valueOf(90.0f);
        keyframesSpecConfig.at(300, fValueOf).easing = MotionTokens.EasingEmphasizedDecelerateCubicBezier;
        keyframesSpecConfig.at(1500, fValueOf);
        Float fValueOf2 = Float.valueOf(180.0f);
        keyframesSpecConfig.at(1800, fValueOf2);
        keyframesSpecConfig.at(3000, fValueOf2);
        Float fValueOf3 = Float.valueOf(270.0f);
        keyframesSpecConfig.at(3300, fValueOf3);
        keyframesSpecConfig.at(4500, fValueOf3);
        Float fValueOf4 = Float.valueOf(360.0f);
        keyframesSpecConfig.at(4800, fValueOf4);
        keyframesSpecConfig.at(6000, fValueOf4);
        return Unit.INSTANCE;
    }
}
