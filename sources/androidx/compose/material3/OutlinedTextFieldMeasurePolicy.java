package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.material3.internal.TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {
    public float horizontalIconPadding;
    public TextFieldLabelPosition$Attached labelPosition;
    public TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 labelProgress;
    public Function1 onLabelMeasured;
    public PaddingValues paddingValues;
    public boolean singleLine;

    public static final int place$calculateVerticalPosition(int i, OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy, int i2, int i3, Placeable placeable, Placeable placeable2) {
        if (outlinedTextFieldMeasurePolicy.singleLine) {
            Alignment.Companion.getClass();
            i3 = OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m(1, 0.0f, (i2 - placeable2.height) / 2.0f);
        }
        return Math.max(i + i3, (placeable != null ? placeable.height : 0) / 2);
    }

    /* JADX INFO: renamed from: calculateHeight-mKXJcVc, reason: not valid java name */
    public final int m279calculateHeightmKXJcVc(IntrinsicMeasureScope intrinsicMeasureScope, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        PaddingValues paddingValues = this.paddingValues;
        int iMaxOf = ComparisonsKt___ComparisonsJvmKt.maxOf(i5, i7, i3, i4, MathHelpersKt.lerp(i6, f, 0));
        float fMo58toPx0680j_4 = intrinsicMeasureScope.mo58toPx0680j_4(paddingValues.mo115calculateTopPaddingD9Ej5fM());
        return ConstraintsKt.m734constrainHeightK40F9xA(Math.max(i, Math.max(i2, MathKt.roundToInt(MathHelpersKt.lerp(fMo58toPx0680j_4, Math.max(fMo58toPx0680j_4, i6 / 2.0f), f) + iMaxOf + intrinsicMeasureScope.mo58toPx0680j_4(paddingValues.mo112calculateBottomPaddingD9Ej5fM())))) + i8, j);
    }

    /* JADX INFO: renamed from: calculateWidth-IzADHW4, reason: not valid java name */
    public final int m280calculateWidthIzADHW4(IntrinsicMeasureScope intrinsicMeasureScope, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, float f) {
        int i8 = i3 + i4;
        int iMax = Math.max(i5 + i8, Math.max(i7 + i8, MathHelpersKt.lerp(i6, f, 0))) + i + i2;
        PaddingValues paddingValues = this.paddingValues;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return ConstraintsKt.m735constrainWidthK40F9xA(Math.max(iMax, MathKt.roundToInt((i6 + intrinsicMeasureScope.mo58toPx0680j_4(Dp.m739constructorimpl(paddingValues.mo114calculateRightPaddingu2uoSUM(layoutDirection) + paddingValues.mo113calculateLeftPaddingu2uoSUM(layoutDirection)))) * f)), j);
    }

    public final int intrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int iSubtractConstraintSafely;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = this;
        float fInvoke = outlinedTextFieldMeasurePolicy.labelProgress.invoke();
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i2++;
        }
        Measurable measurable = (Measurable) obj;
        if (measurable != null) {
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(i, measurable.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(measurable, Integer.valueOf(i))).intValue();
        } else {
            iSubtractConstraintSafely = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        Measurable measurable2 = (Measurable) obj2;
        if (measurable2 != null) {
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, measurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(measurable2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj3), "Label")) {
                break;
            }
            i4++;
        }
        Object obj8 = (Measurable) obj3;
        int iIntValue5 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(MathHelpersKt.lerp(iSubtractConstraintSafely, fInvoke, i)))).intValue() : 0;
        int size4 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i5);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj4), "Prefix")) {
                break;
            }
            i5++;
        }
        Measurable measurable3 = (Measurable) obj4;
        if (measurable3 != null) {
            iIntValue3 = ((Number) function2.invoke(measurable3, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, measurable3.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i6);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj5), "Suffix")) {
                break;
            }
            i6++;
        }
        Measurable measurable4 = (Measurable) obj5;
        if (measurable4 != null) {
            iIntValue4 = ((Number) function2.invoke(measurable4, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, measurable4.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj9 = list.get(i7);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iSubtractConstraintSafely))).intValue();
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i8);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj6), "Hint")) {
                        break;
                    }
                    i8++;
                }
                Object obj10 = (Measurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
                int size8 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i9);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj7), "Supporting")) {
                        break;
                    }
                    i9++;
                }
                Object obj11 = (Measurable) obj7;
                return outlinedTextFieldMeasurePolicy.m279calculateHeightmKXJcVc(intrinsicMeasureScope, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) function2.invoke(obj11, Integer.valueOf(i))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), fInvoke);
            }
            i7++;
            iIntValue4 = iIntValue4;
            outlinedTextFieldMeasurePolicy = this;
            iIntValue3 = iIntValue3;
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    public final int intrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj7), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                Measurable measurable = (Measurable) obj2;
                int iIntValue2 = measurable != null ? ((Number) function2.invoke(measurable, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                Measurable measurable2 = (Measurable) obj3;
                int iIntValue3 = measurable2 != null ? ((Number) function2.invoke(measurable2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                Measurable measurable3 = (Measurable) obj4;
                int iIntValue4 = measurable3 != null ? ((Number) function2.invoke(measurable3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                Measurable measurable4 = (Measurable) obj5;
                int iIntValue5 = measurable4 != null ? ((Number) function2.invoke(measurable4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                Measurable measurable5 = (Measurable) obj6;
                int iIntValue6 = measurable5 != null ? ((Number) function2.invoke(measurable5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i8);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i8++;
                }
                Measurable measurable6 = (Measurable) obj;
                return m280calculateWidthIzADHW4(intrinsicMeasureScope, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, measurable6 != null ? ((Number) function2.invoke(measurable6, Integer.valueOf(i))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), this.labelProgress.invoke());
            }
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2(2));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2(1));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Object obj;
        Object obj2;
        Placeable placeable;
        Placeable placeableMo549measureBRTryo0;
        Object obj3;
        Placeable placeable2;
        Placeable placeableMo549measureBRTryo02;
        Object obj4;
        Placeable placeable3;
        Placeable placeableMo549measureBRTryo03;
        Object obj5;
        long jFloatToRawIntBits;
        Object obj6;
        Object obj7;
        long j2;
        int i;
        Placeable placeable4;
        int i2;
        Placeable placeable5;
        Placeable placeable6;
        long j3;
        long j4;
        Placeable placeable7;
        int i3;
        Placeable placeable8;
        Measurable measurable;
        Placeable placeable9;
        Ref$ObjectRef ref$ObjectRef;
        int i4;
        Placeable placeable10;
        int i5;
        int i6;
        int i7;
        Ref$ObjectRef ref$ObjectRef2;
        int i8;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy;
        Placeable placeable11;
        Placeable placeable12;
        int i9;
        int i10;
        Placeable placeable13;
        Placeable placeable14;
        Placeable placeable15;
        Placeable placeable16;
        Placeable placeable17;
        float f;
        List list2 = list;
        float fInvoke = this.labelProgress.invoke();
        PaddingValues paddingValues = this.paddingValues;
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(paddingValues.mo112calculateBottomPaddingD9Ej5fM());
        long jM719copyZbe2FdA$default = Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        int size = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i11);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i11++;
        }
        Measurable measurable2 = (Measurable) obj;
        Placeable placeableMo549measureBRTryo04 = measurable2 != null ? measurable2.mo549measureBRTryo0(jM719copyZbe2FdA$default) : null;
        int i12 = placeableMo549measureBRTryo04 != null ? placeableMo549measureBRTryo04.width : 0;
        int iMax = Math.max(0, placeableMo549measureBRTryo04 != null ? placeableMo549measureBRTryo04.height : 0);
        int size2 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list2.get(i13);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i13++;
        }
        Measurable measurable3 = (Measurable) obj2;
        if (measurable3 != null) {
            placeable = placeableMo549measureBRTryo04;
            placeableMo549measureBRTryo0 = measurable3.mo549measureBRTryo0(ConstraintsKt.m737offsetNN6EwU$default(-i12, 0, jM719copyZbe2FdA$default, 2));
        } else {
            placeable = placeableMo549measureBRTryo04;
            placeableMo549measureBRTryo0 = null;
        }
        int i14 = i12 + (placeableMo549measureBRTryo0 != null ? placeableMo549measureBRTryo0.width : 0);
        int iMax2 = Math.max(iMax, placeableMo549measureBRTryo0 != null ? placeableMo549measureBRTryo0.height : 0);
        int size3 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list2.get(i15);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj3), "Prefix")) {
                break;
            }
            i15++;
        }
        Measurable measurable4 = (Measurable) obj3;
        if (measurable4 != null) {
            placeable2 = placeableMo549measureBRTryo0;
            placeableMo549measureBRTryo02 = measurable4.mo549measureBRTryo0(ConstraintsKt.m737offsetNN6EwU$default(-i14, 0, jM719copyZbe2FdA$default, 2));
        } else {
            placeable2 = placeableMo549measureBRTryo0;
            placeableMo549measureBRTryo02 = null;
        }
        int i16 = i14 + (placeableMo549measureBRTryo02 != null ? placeableMo549measureBRTryo02.width : 0);
        int iMax3 = Math.max(iMax2, placeableMo549measureBRTryo02 != null ? placeableMo549measureBRTryo02.height : 0);
        int size4 = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list2.get(i17);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj4), "Suffix")) {
                break;
            }
            i17++;
        }
        Measurable measurable5 = (Measurable) obj4;
        if (measurable5 != null) {
            placeable3 = placeableMo549measureBRTryo02;
            placeableMo549measureBRTryo03 = measurable5.mo549measureBRTryo0(ConstraintsKt.m737offsetNN6EwU$default(-i16, 0, jM719copyZbe2FdA$default, 2));
        } else {
            placeable3 = placeableMo549measureBRTryo02;
            placeableMo549measureBRTryo03 = null;
        }
        int i18 = i16 + (placeableMo549measureBRTryo03 != null ? placeableMo549measureBRTryo03.width : 0);
        int iMax4 = Math.max(iMax3, placeableMo549measureBRTryo03 != null ? placeableMo549measureBRTryo03.height : 0);
        int size5 = list2.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list2.get(i19);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj5), "Label")) {
                break;
            }
            i19++;
        }
        Measurable measurable6 = (Measurable) obj5;
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        int iMo52roundToPx0680j_42 = measureScope.mo52roundToPx0680j_4(paddingValues.mo114calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection())) + measureScope.mo52roundToPx0680j_4(paddingValues.mo113calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()));
        int i20 = -MathHelpersKt.lerp(i18 + iMo52roundToPx0680j_42, fInvoke, iMo52roundToPx0680j_42);
        int i21 = -iMo52roundToPx0680j_4;
        Placeable placeableMo549measureBRTryo05 = measurable6 != null ? measurable6.mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(i20, i21, jM719copyZbe2FdA$default)) : null;
        ref$ObjectRef3.element = placeableMo549measureBRTryo05;
        if (placeableMo549measureBRTryo05 != null) {
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(placeableMo549measureBRTryo05.height)) & 4294967295L) | (((long) Float.floatToRawIntBits(placeableMo549measureBRTryo05.width)) << 32);
        } else {
            jFloatToRawIntBits = 0;
        }
        this.onLabelMeasured.invoke(Size.m398boximpl(jFloatToRawIntBits));
        int size6 = list2.size();
        int i22 = 0;
        while (true) {
            if (i22 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list2.get(i22);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj6), "Supporting")) {
                break;
            }
            i22++;
        }
        Measurable measurable7 = (Measurable) obj6;
        int iMinIntrinsicHeight = measurable7 != null ? measurable7.minIntrinsicHeight(Constraints.m728getMinWidthimpl(j)) : 0;
        Placeable placeable18 = (Placeable) ref$ObjectRef3.element;
        int iMax5 = Math.max((placeable18 != null ? placeable18.height : 0) / 2, measureScope.mo52roundToPx0680j_4(paddingValues.mo115calculateTopPaddingD9Ej5fM()));
        long j5 = j;
        long jM736offsetNN6EwU = ConstraintsKt.m736offsetNN6EwU(-i18, (i21 - iMax5) - iMinIntrinsicHeight, j5);
        Measurable measurable8 = measurable7;
        long jM719copyZbe2FdA$default2 = Constraints.m719copyZbe2FdA$default(jM736offsetNN6EwU, 0, 0, 0, 0, 11, null);
        int size7 = list2.size();
        int i23 = 0;
        while (i23 < size7) {
            Measurable measurable9 = (Measurable) list2.get(i23);
            Measurable measurable10 = measurable8;
            int i24 = iMax5;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable9), "TextField")) {
                Placeable placeableMo549measureBRTryo06 = measurable9.mo549measureBRTryo0(jM719copyZbe2FdA$default2);
                long jM719copyZbe2FdA$default3 = Constraints.m719copyZbe2FdA$default(jM719copyZbe2FdA$default2, 0, 0, 0, 0, 14, null);
                int size8 = list2.size();
                int i25 = 0;
                while (true) {
                    if (i25 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list2.get(i25);
                    int i26 = size8;
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj7), "Hint")) {
                        break;
                    }
                    i25++;
                    size8 = i26;
                }
                Measurable measurable11 = (Measurable) obj7;
                Placeable placeableMo549measureBRTryo07 = measurable11 != null ? measurable11.mo549measureBRTryo0(jM719copyZbe2FdA$default3) : null;
                int iMax6 = Math.max(iMax4, Math.max(placeableMo549measureBRTryo06.height, placeableMo549measureBRTryo07 != null ? placeableMo549measureBRTryo07.height : 0) + i24 + iMo52roundToPx0680j_4);
                int i27 = placeable != null ? placeable.width : 0;
                int i28 = placeable2 != null ? placeable2.width : 0;
                Placeable placeable19 = placeable3;
                if (placeable3 != null) {
                    j2 = jM719copyZbe2FdA$default;
                    i = placeable19.width;
                } else {
                    j2 = jM719copyZbe2FdA$default;
                    i = 0;
                }
                int i29 = placeableMo549measureBRTryo03 != null ? placeableMo549measureBRTryo03.width : 0;
                int i30 = placeableMo549measureBRTryo06.width;
                Placeable placeable20 = (Placeable) ref$ObjectRef3.element;
                if (placeable20 != null) {
                    int i31 = placeable20.width;
                    placeable4 = placeable19;
                    i2 = i31;
                } else {
                    placeable4 = placeable19;
                    i2 = 0;
                }
                if (placeableMo549measureBRTryo07 != null) {
                    placeable5 = placeable4;
                    placeable6 = placeableMo549measureBRTryo06;
                    j3 = j2;
                    j4 = j5;
                    placeable7 = placeable2;
                    i3 = placeableMo549measureBRTryo07.width;
                    placeable8 = placeableMo549measureBRTryo03;
                    measurable = measurable10;
                    placeable9 = placeable;
                    ref$ObjectRef = ref$ObjectRef3;
                    i4 = iMax6;
                } else {
                    placeable5 = placeable4;
                    placeable6 = placeableMo549measureBRTryo06;
                    j3 = j2;
                    j4 = j5;
                    placeable7 = placeable2;
                    i3 = 0;
                    placeable8 = placeableMo549measureBRTryo03;
                    measurable = measurable10;
                    placeable9 = placeable;
                    ref$ObjectRef = ref$ObjectRef3;
                    i4 = iMax6;
                }
                Placeable placeable21 = placeableMo549measureBRTryo07;
                int iM280calculateWidthIzADHW4 = m280calculateWidthIzADHW4(measureScope, i27, i28, i, i29, i30, i2, i3, j4, fInvoke);
                Placeable placeableMo549measureBRTryo08 = measurable != null ? measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(ConstraintsKt.m737offsetNN6EwU$default(0, -i4, j3, 1), 0, iM280calculateWidthIzADHW4, 0, 0, 9, null)) : null;
                int i32 = placeableMo549measureBRTryo08 != null ? placeableMo549measureBRTryo08.height : 0;
                Placeable placeable22 = placeable9;
                int i33 = placeable9 != null ? placeable22.height : 0;
                Placeable placeable23 = placeable7;
                int i34 = placeable7 != null ? placeable23.height : 0;
                Placeable placeable24 = placeable5;
                int i35 = placeable24 != null ? placeable24.height : 0;
                Placeable placeable25 = placeable8;
                int i36 = placeable8 != null ? placeable25.height : 0;
                Placeable placeable26 = placeable6;
                int i37 = placeable26.height;
                Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef;
                Placeable placeable27 = (Placeable) ref$ObjectRef4.element;
                int i38 = placeable27 != null ? placeable27.height : 0;
                if (placeable21 != null) {
                    placeable10 = placeable25;
                    i5 = i36;
                    i6 = i37;
                    i7 = placeable21.height;
                } else {
                    placeable10 = placeable25;
                    i5 = i36;
                    i6 = i37;
                    i7 = 0;
                }
                if (placeableMo549measureBRTryo08 != null) {
                    ref$ObjectRef2 = ref$ObjectRef4;
                    i8 = placeableMo549measureBRTryo08.height;
                    placeable11 = placeable24;
                    placeable12 = placeable26;
                    i9 = i38;
                    i10 = i35;
                    placeable13 = placeableMo549measureBRTryo08;
                    placeable14 = placeable21;
                    placeable15 = placeable10;
                    placeable16 = placeable22;
                    placeable17 = placeable23;
                    f = fInvoke;
                    outlinedTextFieldMeasurePolicy = this;
                } else {
                    ref$ObjectRef2 = ref$ObjectRef4;
                    i8 = 0;
                    outlinedTextFieldMeasurePolicy = this;
                    placeable11 = placeable24;
                    placeable12 = placeable26;
                    i9 = i38;
                    i10 = i35;
                    placeable13 = placeableMo549measureBRTryo08;
                    placeable14 = placeable21;
                    placeable15 = placeable10;
                    placeable16 = placeable22;
                    placeable17 = placeable23;
                    f = fInvoke;
                }
                MeasureScope measureScope2 = measureScope;
                int iM279calculateHeightmKXJcVc = outlinedTextFieldMeasurePolicy.m279calculateHeightmKXJcVc(measureScope2, i33, i34, i10, i5, i6, i9, i7, i8, j, f);
                float f2 = f;
                int i39 = iM279calculateHeightmKXJcVc - i32;
                int size9 = list.size();
                int i40 = 0;
                while (i40 < size9) {
                    Measurable measurable12 = (Measurable) list.get(i40);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable12), "Container")) {
                        Placeable placeableMo549measureBRTryo09 = measurable12.mo549measureBRTryo0(ConstraintsKt.Constraints(iM280calculateWidthIzADHW4 != Integer.MAX_VALUE ? iM280calculateWidthIzADHW4 : 0, iM280calculateWidthIzADHW4, i39 != Integer.MAX_VALUE ? i39 : 0, i39));
                        OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4 outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4 = new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4();
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$0 = outlinedTextFieldMeasurePolicy;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$1 = iM279calculateHeightmKXJcVc;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$2 = iM280calculateWidthIzADHW4;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$3 = placeable16;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$4 = placeable17;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$5 = placeable11;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$6 = placeable15;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$7 = placeable12;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$8 = ref$ObjectRef2;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$9 = placeable14;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$10 = placeableMo549measureBRTryo09;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$11 = placeable13;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$12 = measureScope2;
                        outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4.f$14 = f2;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, iM280calculateWidthIzADHW4, iM279calculateHeightmKXJcVc, null, outlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4, 4, null);
                    }
                    i40++;
                    measureScope2 = measureScope;
                }
                throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            measurable8 = measurable10;
            list2 = list2;
            jM719copyZbe2FdA$default = jM719copyZbe2FdA$default;
            i23++;
            placeable3 = placeable3;
            placeable2 = placeable2;
            iMax5 = i24;
            jM719copyZbe2FdA$default2 = jM719copyZbe2FdA$default2;
            placeableMo549measureBRTryo03 = placeableMo549measureBRTryo03;
            ref$ObjectRef3 = ref$ObjectRef3;
            j5 = j;
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2(0));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(intrinsicMeasureScope, list, i, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2(3));
    }
}
