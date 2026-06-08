package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda45 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ SliderColors f$3;
    public /* synthetic */ State f$4;
    public /* synthetic */ Animatable f$5;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        int i;
        long j;
        float fFloatValue;
        SliderState sliderState = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        SliderColors sliderColors = this.f$3;
        State state = this.f$4;
        Animatable animatable = this.f$5;
        DrawScope drawScope = (DrawScope) obj;
        float floatValue = sliderState.valueState$delegate.getFloatValue() * Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32));
        if (floatValue > 0.0f) {
            float fMo58toPx0680j_4 = drawScope.mo58toPx0680j_4(f);
            float fMo58toPx0680j_42 = drawScope.mo58toPx0680j_4(((Dp) state.getValue()).value);
            float fMo58toPx0680j_43 = drawScope.mo58toPx0680j_4(f2);
            AndroidPath androidPathPath = AndroidPath_androidKt.Path();
            float f3 = 2;
            float f4 = fMo58toPx0680j_43 / f3;
            int i2 = ((int) (floatValue / f4)) + 3;
            for (int i3 = 0; i3 < i2; i3++) {
                androidPathPath.internalPath.rQuadTo(f4 / f3, i3 % 2 == 0 ? -fMo58toPx0680j_42 : fMo58toPx0680j_42, f4, 0.0f);
            }
            float f5 = -fMo58toPx0680j_4;
            float f6 = fMo58toPx0680j_4 * f3;
            CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
            long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                j = drawContext.transform;
                j.m488clipRectN_I0leg(0.0f, f5, floatValue, f6, 1);
                fFloatValue = (-fMo58toPx0680j_43) * ((Number) animatable.internalState.value$delegate.getValue()).floatValue();
                drawScope.getDrawContext().transform.translate(fFloatValue, 0.0f);
            } catch (Throwable th) {
                th = th;
                j = jM485getSizeNHjbRc;
            }
            try {
                try {
                    i = 2;
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    DrawScope.m496drawPathLG529CI$default(drawScope, androidPathPath, sliderColors.activeTrackColor, new Stroke(drawScope.mo58toPx0680j_4(Dp.m739constructorimpl(f3)), 0.0f, 1, 0, null, 26), 52);
                    drawScope.getDrawContext().transform.translate(-fFloatValue, -0.0f);
                    SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
                } catch (Throwable th3) {
                    th = th3;
                    drawScope.getDrawContext().transform.translate(-fFloatValue, -0.0f);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, j);
                throw th;
            }
        } else {
            i = 2;
        }
        DrawScope.m494drawLineNGM6Ib0$default(drawScope, sliderColors.inactiveTrackColor, (((long) Float.floatToRawIntBits(floatValue)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo504getSizeNHjbRc() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.0f))), drawScope.mo58toPx0680j_4(Dp.m739constructorimpl(i)), 0.0f, 480);
        return Unit.INSTANCE;
    }
}
