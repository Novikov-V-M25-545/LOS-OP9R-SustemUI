package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.material3.internal.TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.ui.Alignment;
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
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldMeasurePolicy implements MeasurePolicy {
    public TextFieldLabelPosition$Attached labelPosition;
    public TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 labelProgress;
    public float minimizedLabelHalfHeight;
    public PaddingValues paddingValues;
    public boolean singleLine;

    public static int intrinsicWidth(List list, int i, Function2 function2) {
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
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj4), "Prefix")) {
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
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj5), "Suffix")) {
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
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj6), "Leading")) {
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
                int i9 = iIntValue4 + iIntValue5;
                return ConstraintsKt.m735constrainWidthK40F9xA(Math.max(iIntValue + i9, Math.max((measurable6 != null ? ((Number) function2.invoke(measurable6, Integer.valueOf(i))).intValue() : 0) + i9, iIntValue2)) + iIntValue6 + iIntValue3, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
            }
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    public static final int placeWithoutLabel$calculateVerticalPosition(TextFieldMeasurePolicy textFieldMeasurePolicy, int i, int i2, Placeable placeable) {
        if (!textFieldMeasurePolicy.singleLine) {
            return i2;
        }
        Alignment.Companion.getClass();
        return OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m(1, 0.0f, (i - placeable.height) / 2.0f);
    }

    /* JADX INFO: renamed from: calculateHeight-mKXJcVc$1, reason: not valid java name */
    public final int m309calculateHeightmKXJcVc$1(IntrinsicMeasureScope intrinsicMeasureScope, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        PaddingValues paddingValues = this.paddingValues;
        return ConstraintsKt.m734constrainHeightK40F9xA(Math.max(i3, Math.max(i4, intrinsicMeasureScope.mo52roundToPx0680j_4(Dp.m739constructorimpl(paddingValues.mo112calculateBottomPaddingD9Ej5fM() + paddingValues.mo115calculateTopPaddingD9Ej5fM())) + (i2 > 0 ? Math.max(intrinsicMeasureScope.mo52roundToPx0680j_4(Dp.m739constructorimpl(this.minimizedLabelHalfHeight * 2)), MathHelpersKt.lerp(0, MotionTokens.EasingEmphasizedAccelerateCubicBezier.transform(f), i2)) : 0) + ComparisonsKt___ComparisonsJvmKt.maxOf(i, i7, i5, i6, MathHelpersKt.lerp(i2, f, 0)))) + i8, j);
    }

    public final int intrinsicHeight$1(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        Object obj;
        int i2;
        int iIntValue;
        int iSubtractConstraintSafely;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i5++;
        }
        Measurable measurable = (Measurable) obj;
        if (measurable != null) {
            i2 = i;
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(i2, measurable.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(measurable, Integer.valueOf(i2))).intValue();
        } else {
            i2 = i;
            iIntValue = 0;
            iSubtractConstraintSafely = i2;
        }
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        Measurable measurable2 = (Measurable) obj2;
        if (measurable2 != null) {
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, measurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(measurable2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (Measurable) obj3;
        int iIntValue3 = obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        Measurable measurable3 = (Measurable) obj4;
        if (measurable3 != null) {
            int iIntValue4 = ((Number) function2.invoke(measurable3, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, measurable3.maxIntrinsicWidth(Integer.MAX_VALUE));
            i3 = iIntValue4;
        } else {
            i3 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        Measurable measurable4 = (Measurable) obj5;
        if (measurable4 != null) {
            int iIntValue5 = ((Number) function2.invoke(measurable4, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, measurable4.maxIntrinsicWidth(Integer.MAX_VALUE));
            i4 = iIntValue5;
        } else {
            i4 = 0;
        }
        int size6 = list.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj9), "TextField")) {
                int iIntValue6 = ((Number) function2.invoke(obj9, Integer.valueOf(iSubtractConstraintSafely))).intValue();
                int size7 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (Measurable) obj6;
                int iIntValue7 = obj10 != null ? ((Number) function2.invoke(obj10, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
                int size8 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i12);
                    if (Intrinsics.areEqual(LayoutUtilKt.getLayoutId((Measurable) obj7), "Supporting")) {
                        break;
                    }
                    i12++;
                }
                Object obj11 = (Measurable) obj7;
                return m309calculateHeightmKXJcVc$1(intrinsicMeasureScope, iIntValue6, iIntValue3, iIntValue, iIntValue2, i3, i4, iIntValue7, obj11 != null ? ((Number) function2.invoke(obj11, Integer.valueOf(i2))).intValue() : 0, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15), this.labelProgress.invoke());
            }
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight$1(intrinsicMeasureScope, list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(3));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(1));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        int i;
        Placeable placeableMo549measureBRTryo0;
        Object obj4;
        int i2;
        Placeable placeableMo549measureBRTryo02;
        Object obj5;
        int i3;
        Object obj6;
        Object obj7;
        Placeable placeable;
        int i4;
        int i5;
        int i6;
        int i7;
        Placeable placeable2;
        int i8;
        Placeable placeable3;
        int i9;
        Placeable placeable4;
        int i10;
        Placeable placeable5;
        float f;
        Placeable placeable6;
        Ref$ObjectRef ref$ObjectRef;
        int i11;
        Placeable placeable7;
        Placeable placeable8;
        Placeable placeable9;
        int i12;
        int i13;
        Placeable placeable10;
        int i14;
        TextFieldMeasurePolicy textFieldMeasurePolicy;
        MeasureScope measureScope2;
        float fInvoke = this.labelProgress.invoke();
        PaddingValues paddingValues = this.paddingValues;
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(paddingValues.mo115calculateTopPaddingD9Ej5fM());
        int iMo52roundToPx0680j_42 = measureScope.mo52roundToPx0680j_4(paddingValues.mo112calculateBottomPaddingD9Ej5fM());
        long jM719copyZbe2FdA$default = Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i15);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj), "Leading")) {
                break;
            }
            i15++;
        }
        Measurable measurable = (Measurable) obj;
        Placeable placeableMo549measureBRTryo03 = measurable != null ? measurable.mo549measureBRTryo0(jM719copyZbe2FdA$default) : null;
        int i16 = placeableMo549measureBRTryo03 != null ? placeableMo549measureBRTryo03.width : 0;
        int iMax = Math.max(0, placeableMo549measureBRTryo03 != null ? placeableMo549measureBRTryo03.height : 0);
        int size2 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i17);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj2), "Trailing")) {
                break;
            }
            i17++;
        }
        Measurable measurable2 = (Measurable) obj2;
        Placeable placeableMo549measureBRTryo04 = measurable2 != null ? measurable2.mo549measureBRTryo0(ConstraintsKt.m737offsetNN6EwU$default(-i16, 0, jM719copyZbe2FdA$default, 2)) : null;
        int i18 = i16 + (placeableMo549measureBRTryo04 != null ? placeableMo549measureBRTryo04.width : 0);
        int iMax2 = Math.max(iMax, placeableMo549measureBRTryo04 != null ? placeableMo549measureBRTryo04.height : 0);
        int size3 = list.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i19);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj3), "Prefix")) {
                break;
            }
            i19++;
        }
        Measurable measurable3 = (Measurable) obj3;
        if (measurable3 != null) {
            i = i18;
            placeableMo549measureBRTryo0 = measurable3.mo549measureBRTryo0(ConstraintsKt.m737offsetNN6EwU$default(-i18, 0, jM719copyZbe2FdA$default, 2));
        } else {
            i = i18;
            placeableMo549measureBRTryo0 = null;
        }
        int i20 = (placeableMo549measureBRTryo0 != null ? placeableMo549measureBRTryo0.width : 0) + i;
        int iMax3 = Math.max(iMax2, placeableMo549measureBRTryo0 != null ? placeableMo549measureBRTryo0.height : 0);
        int size4 = list.size();
        int i21 = 0;
        while (true) {
            if (i21 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i21);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj4), "Suffix")) {
                break;
            }
            i21++;
        }
        Measurable measurable4 = (Measurable) obj4;
        if (measurable4 != null) {
            i2 = i20;
            placeableMo549measureBRTryo02 = measurable4.mo549measureBRTryo0(ConstraintsKt.m737offsetNN6EwU$default(-i20, 0, jM719copyZbe2FdA$default, 2));
        } else {
            i2 = i20;
            placeableMo549measureBRTryo02 = null;
        }
        int i22 = i2 + (placeableMo549measureBRTryo02 != null ? placeableMo549measureBRTryo02.width : 0);
        int iMax4 = Math.max(iMax3, placeableMo549measureBRTryo02 != null ? placeableMo549measureBRTryo02.height : 0);
        int size5 = list.size();
        int i23 = 0;
        while (true) {
            if (i23 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i23);
            int i24 = size5;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj5), "Label")) {
                break;
            }
            i23++;
            size5 = i24;
        }
        Measurable measurable5 = (Measurable) obj5;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        int i25 = -i22;
        ref$ObjectRef2.element = measurable5 != null ? measurable5.mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(i25, -iMo52roundToPx0680j_42, jM719copyZbe2FdA$default)) : null;
        int size6 = list.size();
        int i26 = 0;
        while (true) {
            if (i26 >= size6) {
                i3 = iMo52roundToPx0680j_42;
                obj6 = null;
                break;
            }
            obj6 = list.get(i26);
            i3 = iMo52roundToPx0680j_42;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj6), "Supporting")) {
                break;
            }
            i26++;
            iMo52roundToPx0680j_42 = i3;
        }
        Measurable measurable6 = (Measurable) obj6;
        int iMinIntrinsicHeight = measurable6 != null ? measurable6.minIntrinsicHeight(Constraints.m728getMinWidthimpl(j)) : 0;
        Placeable placeable11 = (Placeable) ref$ObjectRef2.element;
        int i27 = iMo52roundToPx0680j_4 + (placeable11 != null ? placeable11.height : 0);
        long jM736offsetNN6EwU = ConstraintsKt.m736offsetNN6EwU(i25, ((-i27) - i3) - iMinIntrinsicHeight, Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 11, null));
        int size7 = list.size();
        int i28 = 0;
        while (i28 < size7) {
            int i29 = i27;
            Measurable measurable7 = (Measurable) list.get(i28);
            int i30 = size7;
            float f2 = fInvoke;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable7), "TextField")) {
                Placeable placeableMo549measureBRTryo05 = measurable7.mo549measureBRTryo0(jM736offsetNN6EwU);
                long jM719copyZbe2FdA$default2 = Constraints.m719copyZbe2FdA$default(jM736offsetNN6EwU, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i31 = 0;
                while (true) {
                    if (i31 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i31);
                    int i32 = size8;
                    int i33 = i31;
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj7), "Hint")) {
                        break;
                    }
                    i31 = i33 + 1;
                    size8 = i32;
                }
                Measurable measurable8 = (Measurable) obj7;
                Placeable placeableMo549measureBRTryo06 = measurable8 != null ? measurable8.mo549measureBRTryo0(jM719copyZbe2FdA$default2) : null;
                int iMax5 = Math.max(iMax4, Math.max(placeableMo549measureBRTryo05.height, placeableMo549measureBRTryo06 != null ? placeableMo549measureBRTryo06.height : 0) + i29 + i3);
                int i34 = placeableMo549measureBRTryo03 != null ? placeableMo549measureBRTryo03.width : 0;
                int i35 = placeableMo549measureBRTryo04 != null ? placeableMo549measureBRTryo04.width : 0;
                int i36 = placeableMo549measureBRTryo0 != null ? placeableMo549measureBRTryo0.width : 0;
                int i37 = placeableMo549measureBRTryo02 != null ? placeableMo549measureBRTryo02.width : 0;
                int i38 = i35;
                int i39 = placeableMo549measureBRTryo05.width;
                Placeable placeable12 = (Placeable) ref$ObjectRef2.element;
                int i40 = i36 + i37;
                int iM735constrainWidthK40F9xA = ConstraintsKt.m735constrainWidthK40F9xA(Math.max(i39 + i40, Math.max((placeableMo549measureBRTryo06 != null ? placeableMo549measureBRTryo06.width : 0) + i40, placeable12 != null ? placeable12.width : 0)) + i34 + i38, j);
                Placeable placeableMo549measureBRTryo07 = measurable6 != null ? measurable6.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(ConstraintsKt.m737offsetNN6EwU$default(0, -iMax5, jM719copyZbe2FdA$default, 1), 0, iM735constrainWidthK40F9xA, 0, 0, 9, null)) : null;
                int i41 = placeableMo549measureBRTryo07 != null ? placeableMo549measureBRTryo07.height : 0;
                int i42 = placeableMo549measureBRTryo05.height;
                Placeable placeable13 = (Placeable) ref$ObjectRef2.element;
                int i43 = placeable13 != null ? placeable13.height : 0;
                int i44 = placeableMo549measureBRTryo03 != null ? placeableMo549measureBRTryo03.height : 0;
                if (placeableMo549measureBRTryo04 != null) {
                    placeable = placeableMo549measureBRTryo03;
                    i4 = i43;
                    i5 = placeableMo549measureBRTryo04.height;
                } else {
                    placeable = placeableMo549measureBRTryo03;
                    i4 = i43;
                    i5 = 0;
                }
                if (placeableMo549measureBRTryo0 != null) {
                    i6 = i44;
                    i7 = placeableMo549measureBRTryo0.height;
                } else {
                    i6 = i44;
                    i7 = 0;
                }
                Placeable placeable14 = placeableMo549measureBRTryo04;
                if (placeableMo549measureBRTryo02 != null) {
                    placeable2 = placeableMo549measureBRTryo0;
                    i8 = placeableMo549measureBRTryo02.height;
                } else {
                    placeable2 = placeableMo549measureBRTryo0;
                    i8 = 0;
                }
                if (placeableMo549measureBRTryo06 != null) {
                    Placeable placeable15 = placeable;
                    i9 = placeableMo549measureBRTryo06.height;
                    placeable3 = placeable15;
                } else {
                    placeable3 = placeable;
                    i9 = 0;
                }
                if (placeableMo549measureBRTryo07 != null) {
                    Placeable placeable16 = placeable3;
                    int i45 = placeableMo549measureBRTryo07.height;
                    placeable4 = placeableMo549measureBRTryo02;
                    i10 = i6;
                    f = f2;
                    placeable6 = placeable16;
                    placeable5 = placeableMo549measureBRTryo07;
                    ref$ObjectRef = ref$ObjectRef2;
                    i11 = i45;
                    placeable7 = placeableMo549measureBRTryo06;
                    placeable8 = placeable14;
                    placeable9 = placeable2;
                    i12 = 0;
                    i13 = i42;
                    placeable10 = placeableMo549measureBRTryo05;
                    i14 = iM735constrainWidthK40F9xA;
                    measureScope2 = measureScope;
                    textFieldMeasurePolicy = this;
                } else {
                    placeable4 = placeableMo549measureBRTryo02;
                    i10 = i6;
                    placeable5 = placeableMo549measureBRTryo07;
                    f = f2;
                    placeable6 = placeable3;
                    ref$ObjectRef = ref$ObjectRef2;
                    i11 = 0;
                    placeable7 = placeableMo549measureBRTryo06;
                    placeable8 = placeable14;
                    placeable9 = placeable2;
                    i12 = 0;
                    i13 = i42;
                    placeable10 = placeableMo549measureBRTryo05;
                    i14 = iM735constrainWidthK40F9xA;
                    textFieldMeasurePolicy = this;
                    measureScope2 = measureScope;
                }
                int iM309calculateHeightmKXJcVc$1 = textFieldMeasurePolicy.m309calculateHeightmKXJcVc$1(measureScope2, i13, i4, i10, i5, i7, i8, i9, i11, j, f);
                int i46 = iM309calculateHeightmKXJcVc$1 - i41;
                int size9 = list.size();
                int i47 = i12;
                while (i47 < size9) {
                    Measurable measurable9 = (Measurable) list.get(i47);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable9), "Container")) {
                        Placeable placeableMo549measureBRTryo08 = measurable9.mo549measureBRTryo0(ConstraintsKt.Constraints(i14 != Integer.MAX_VALUE ? i14 : i12, i14, i46 != Integer.MAX_VALUE ? i46 : i12, i46));
                        TextFieldMeasurePolicy$$ExternalSyntheticLambda2 textFieldMeasurePolicy$$ExternalSyntheticLambda2 = new TextFieldMeasurePolicy$$ExternalSyntheticLambda2();
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$0 = ref$ObjectRef;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$2 = textFieldMeasurePolicy;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$3 = i46;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$4 = iMo52roundToPx0680j_4;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$5 = measureScope2;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$6 = i14;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$7 = iM309calculateHeightmKXJcVc$1;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$8 = placeable10;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$9 = placeable7;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$10 = placeable6;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$11 = placeable8;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$12 = placeable9;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$13 = placeable4;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$14 = placeableMo549measureBRTryo08;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$15 = placeable5;
                        textFieldMeasurePolicy$$ExternalSyntheticLambda2.f$16 = f;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, i14, iM309calculateHeightmKXJcVc$1, null, textFieldMeasurePolicy$$ExternalSyntheticLambda2, 4, null);
                    }
                    i47++;
                    measureScope2 = measureScope;
                }
                throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            fInvoke = f2;
            i28++;
            placeableMo549measureBRTryo04 = placeableMo549measureBRTryo04;
            placeableMo549measureBRTryo0 = placeableMo549measureBRTryo0;
            ref$ObjectRef2 = ref$ObjectRef2;
            size7 = i30;
            jM736offsetNN6EwU = jM736offsetNN6EwU;
            measurable6 = measurable6;
            i27 = i29;
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicHeight$1(intrinsicMeasureScope, list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(2));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return intrinsicWidth(list, i, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0(0));
    }
}
