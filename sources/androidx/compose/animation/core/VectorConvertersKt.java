package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class VectorConvertersKt {
    public static final TwoWayConverterImpl DpOffsetToVector;
    public static final TwoWayConverterImpl DpToVector;
    public static final TwoWayConverterImpl FloatToVector;
    public static final TwoWayConverterImpl IntOffsetToVector;
    public static final TwoWayConverterImpl IntSizeToVector;
    public static final TwoWayConverterImpl IntToVector;
    public static final TwoWayConverterImpl OffsetToVector;
    public static final TwoWayConverterImpl RectToVector;
    public static final TwoWayConverterImpl SizeToVector;

    static {
        final int i = 0;
        final int i2 = 17;
        FloatToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i3 = 1;
        final int i4 = 2;
        IntToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i5 = 3;
        final int i6 = 4;
        DpToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i5) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i6) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i7 = 5;
        final int i8 = 6;
        DpOffsetToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i8) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i9 = 7;
        final int i10 = 8;
        SizeToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i11 = 9;
        final int i12 = 10;
        OffsetToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i12) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i13 = 11;
        final int i14 = 12;
        IntOffsetToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i13) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i14) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i15 = 13;
        final int i16 = 14;
        IntSizeToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i15) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i16) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
        final int i17 = 15;
        final int i18 = 16;
        RectToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i17) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i18) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m738boximpl(Dp.m739constructorimpl(((AnimationVector1D) obj).value));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(Dp.m739constructorimpl(Float.intBitsToFloat((int) (dpOffset.packedValue >> 32))), Dp.m739constructorimpl(Float.intBitsToFloat((int) (4294967295L & dpOffset.packedValue))));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM739constructorimpl = Dp.m739constructorimpl(animationVector2D.v1);
                        float fM739constructorimpl2 = Dp.m739constructorimpl(animationVector2D.v2);
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM739constructorimpl);
                        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fM739constructorimpl2)) & 4294967295L;
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = jFloatToRawIntBits2 | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return Size.m398boximpl((((long) Float.floatToRawIntBits(animationVector2D2.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D2.v1)) << 32));
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        return Offset.m379boximpl((((long) Float.floatToRawIntBits(animationVector2D3.v2)) & 4294967295L) | (((long) Float.floatToRawIntBits(animationVector2D3.v1)) << 32));
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                        return IntOffset.m748boximpl((((long) Math.round(animationVector2D4.v2)) & 4294967295L) | (((long) Math.round(animationVector2D4.v1)) << 32));
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D5.v1);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(animationVector2D5.v2);
                        return IntSize.m760boximpl((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).value);
                }
            }
        });
    }

    public static final TwoWayConverterImpl TwoWayConverter(Function1 function1, Function1 function12) {
        TwoWayConverterImpl twoWayConverterImpl = new TwoWayConverterImpl();
        twoWayConverterImpl.convertToVector = function1;
        twoWayConverterImpl.convertFromVector = function12;
        VarHandle.storeStoreFence();
        return twoWayConverterImpl;
    }
}
