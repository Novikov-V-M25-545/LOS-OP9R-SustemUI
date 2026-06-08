package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SelectionMagnifierKt {
    public static final SpringSpec MagnifierSpringSpec;
    public static final long OffsetDisplacementThreshold;
    public static final AnimationVector2D UnspecifiedAnimationVector2D = new AnimationVector2D(Float.NaN, Float.NaN);
    public static final TwoWayConverterImpl UnspecifiedSafeOffsetVectorConverter;

    static {
        final int i = 0;
        final int i2 = 1;
        UnspecifiedSafeOffsetVectorConverter = VectorConvertersKt.TwoWayConverter(new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        Offset offset = (Offset) obj;
                        long j = offset.packedValue;
                        return (9223372034707292159L & j) != 9205357640488583168L ? new AnimationVector2D(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))) : SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                    default:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float f = animationVector2D.v1;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
                }
            }
        }, new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        Offset offset = (Offset) obj;
                        long j = offset.packedValue;
                        return (9223372034707292159L & j) != 9205357640488583168L ? new AnimationVector2D(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (offset.packedValue & 4294967295L))) : SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                    default:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float f = animationVector2D.v1;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
                }
            }
        });
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        OffsetDisplacementThreshold = jFloatToRawIntBits;
        MagnifierSpringSpec = new SpringSpec(3, Offset.m379boximpl(jFloatToRawIntBits));
    }
}
