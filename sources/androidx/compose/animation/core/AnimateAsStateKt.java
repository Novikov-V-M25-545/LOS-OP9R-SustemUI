package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimateAsStateKt {
    public static final SpringSpec defaultAnimation = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7);
    public static final SpringSpec dpDefaultSpring;

    static {
        float f = Dp.Hairline;
        Rect rect = VisibilityThresholdsKt.RectVisibilityThreshold;
        dpDefaultSpring = AnimationSpecKt.spring$default(0.0f, 0.0f, Dp.m738boximpl(Dp.m739constructorimpl(0.1f)), 3);
        Size.m398boximpl((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
        Offset.m379boximpl((((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.5f)) & 4294967295L));
        long j = 1;
        long j2 = (j & 4294967295L) | (j << 32);
        IntOffset.m748boximpl(j2);
        IntSize.m760boximpl(j2);
    }

    /* JADX INFO: renamed from: animateDpAsState-AjpBEmI, reason: not valid java name */
    public static final State m12animateDpAsStateAjpBEmI(float f, FiniteAnimationSpec finiteAnimationSpec, String str, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            finiteAnimationSpec = dpDefaultSpring;
        }
        FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:111)");
        }
        State stateAnimateValueAsState = animateValueAsState(Dp.m738boximpl(f), VectorConvertersKt.DpToVector, finiteAnimationSpec2, null, str2, null, composer, (i << 6) & 57344, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateAnimateValueAsState;
    }

    public static final State animateFloatAsState(float f, FiniteAnimationSpec finiteAnimationSpec, String str, Function1 function1, Composer composer, int i, int i2) {
        int i3 = i2 & 2;
        SpringSpec springSpec = defaultAnimation;
        FiniteAnimationSpec finiteAnimationSpec2 = i3 != 0 ? springSpec : finiteAnimationSpec;
        String str2 = (i2 & 8) != 0 ? "FloatAnimation" : str;
        Function1 function12 = (i2 & 16) != 0 ? null : function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:67)");
        }
        if (finiteAnimationSpec2 == springSpec) {
            composer.startReplaceGroup(1144108831);
            boolean zChanged = composer.changed(0.01f);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = AnimationSpecKt.spring$default(0.0f, 0.0f, Float.valueOf(0.01f), 3);
                composer.updateRememberedValue(objRememberedValue);
            }
            finiteAnimationSpec2 = (SpringSpec) objRememberedValue;
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1144218757);
            composer.endReplaceGroup();
        }
        State stateAnimateValueAsState = animateValueAsState(Float.valueOf(f), VectorConvertersKt.FloatToVector, finiteAnimationSpec2, Float.valueOf(0.01f), str2, function12, composer, (i << 3) & 516096, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateAnimateValueAsState;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.runtime.State animateValueAsState(java.lang.Object r11, androidx.compose.animation.core.TwoWayConverterImpl r12, androidx.compose.animation.core.AnimationSpec r13, java.lang.Object r14, java.lang.String r15, kotlin.jvm.functions.Function1 r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt.animateValueAsState(java.lang.Object, androidx.compose.animation.core.TwoWayConverterImpl, androidx.compose.animation.core.AnimationSpec, java.lang.Object, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):androidx.compose.runtime.State");
    }
}
