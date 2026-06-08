package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        InfiniteTransition.TransitionAnimationState transitionAnimationState = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        float f2 = 2;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) / f2) + f;
        float fIntBitsToFloat2 = (f2 * f) + Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(-f)) << 32) | (((long) Float.floatToRawIntBits((((Number) transitionAnimationState.value$delegate.getValue()).floatValue() * fIntBitsToFloat2) - f)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)) + f)) << 32) | (((long) Float.floatToRawIntBits(((1.0f - ((Number) transitionAnimationState.value$delegate.getValue()).floatValue()) * fIntBitsToFloat2) - f)) & 4294967295L);
        DrawScope.m491drawCircleV9BoPsw$default(drawScope, Brush.Companion.m431radialGradientP_VxKs$default(fIntBitsToFloat, jFloatToRawIntBits2, Arrays.asList(Color.m434boximpl(j), Color.m434boximpl(j2))), fIntBitsToFloat, jFloatToRawIntBits2, 0.0f, 56);
        DrawScope.m491drawCircleV9BoPsw$default(drawScope, Brush.Companion.m431radialGradientP_VxKs$default(fIntBitsToFloat, jFloatToRawIntBits, Arrays.asList(Color.m434boximpl(j), Color.m434boximpl(j2))), fIntBitsToFloat, jFloatToRawIntBits, 0.0f, 56);
        return Unit.INSTANCE;
    }
}
