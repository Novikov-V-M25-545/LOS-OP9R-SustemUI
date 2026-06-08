package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AccessibilityUtilKt {
    public static final float HorizontalSemanticsBoundsPadding;
    public static final Modifier IncreaseHorizontalSemanticsBounds;
    public static final Modifier IncreaseVerticalSemanticsBounds;
    public static final float VerticalSemanticsBoundsPadding;

    static {
        float f = 10;
        float fM739constructorimpl = Dp.m739constructorimpl(f);
        HorizontalSemanticsBoundsPadding = fM739constructorimpl;
        float fM739constructorimpl2 = Dp.m739constructorimpl(f);
        VerticalSemanticsBoundsPadding = fM739constructorimpl2;
        Modifier.Companion companion = Modifier.Companion;
        final int i = 0;
        IncreaseHorizontalSemanticsBounds = PaddingKt.m126paddingVpY3zN4$default(SemanticsModifierKt.semantics(LayoutModifierKt.layout(companion, new Function3() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        MeasureScope measureScope = (MeasureScope) obj;
                        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(AccessibilityUtilKt.HorizontalSemanticsBoundsPadding);
                        long j = ((Constraints) obj3).value;
                        int i2 = iMo52roundToPx0680j_4 * 2;
                        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(i2, 0, j));
                        int i3 = placeableMo549measureBRTryo0.height;
                        int i4 = placeableMo549measureBRTryo0.width - i2;
                        AccessibilityUtilKt$$ExternalSyntheticLambda3 accessibilityUtilKt$$ExternalSyntheticLambda3 = new AccessibilityUtilKt$$ExternalSyntheticLambda3(1);
                        accessibilityUtilKt$$ExternalSyntheticLambda3.f$0 = placeableMo549measureBRTryo0;
                        accessibilityUtilKt$$ExternalSyntheticLambda3.f$1 = iMo52roundToPx0680j_4;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope, i4, i3, null, accessibilityUtilKt$$ExternalSyntheticLambda3, 4, null);
                    default:
                        MeasureScope measureScope2 = (MeasureScope) obj;
                        int iMo52roundToPx0680j_42 = measureScope2.mo52roundToPx0680j_4(AccessibilityUtilKt.VerticalSemanticsBoundsPadding);
                        int i5 = iMo52roundToPx0680j_42 * 2;
                        Placeable placeableMo549measureBRTryo02 = ((Measurable) obj2).mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(0, i5, ((Constraints) obj3).value));
                        int i6 = placeableMo549measureBRTryo02.height - i5;
                        int i7 = placeableMo549measureBRTryo02.width;
                        AccessibilityUtilKt$$ExternalSyntheticLambda3 accessibilityUtilKt$$ExternalSyntheticLambda32 = new AccessibilityUtilKt$$ExternalSyntheticLambda3(0);
                        accessibilityUtilKt$$ExternalSyntheticLambda32.f$0 = placeableMo549measureBRTryo02;
                        accessibilityUtilKt$$ExternalSyntheticLambda32.f$1 = iMo52roundToPx0680j_42;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, i7, i6, null, accessibilityUtilKt$$ExternalSyntheticLambda32, 4, null);
                }
            }
        }), true, new AccessibilityUtilKt$$ExternalSyntheticLambda1()), fM739constructorimpl, 0.0f, 2, null);
        final int i2 = 1;
        IncreaseVerticalSemanticsBounds = PaddingKt.m126paddingVpY3zN4$default(SemanticsModifierKt.semantics(LayoutModifierKt.layout(companion, new Function3() { // from class: androidx.compose.material3.internal.AccessibilityUtilKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        MeasureScope measureScope = (MeasureScope) obj;
                        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(AccessibilityUtilKt.HorizontalSemanticsBoundsPadding);
                        long j = ((Constraints) obj3).value;
                        int i22 = iMo52roundToPx0680j_4 * 2;
                        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(i22, 0, j));
                        int i3 = placeableMo549measureBRTryo0.height;
                        int i4 = placeableMo549measureBRTryo0.width - i22;
                        AccessibilityUtilKt$$ExternalSyntheticLambda3 accessibilityUtilKt$$ExternalSyntheticLambda3 = new AccessibilityUtilKt$$ExternalSyntheticLambda3(1);
                        accessibilityUtilKt$$ExternalSyntheticLambda3.f$0 = placeableMo549measureBRTryo0;
                        accessibilityUtilKt$$ExternalSyntheticLambda3.f$1 = iMo52roundToPx0680j_4;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope, i4, i3, null, accessibilityUtilKt$$ExternalSyntheticLambda3, 4, null);
                    default:
                        MeasureScope measureScope2 = (MeasureScope) obj;
                        int iMo52roundToPx0680j_42 = measureScope2.mo52roundToPx0680j_4(AccessibilityUtilKt.VerticalSemanticsBoundsPadding);
                        int i5 = iMo52roundToPx0680j_42 * 2;
                        Placeable placeableMo549measureBRTryo02 = ((Measurable) obj2).mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(0, i5, ((Constraints) obj3).value));
                        int i6 = placeableMo549measureBRTryo02.height - i5;
                        int i7 = placeableMo549measureBRTryo02.width;
                        AccessibilityUtilKt$$ExternalSyntheticLambda3 accessibilityUtilKt$$ExternalSyntheticLambda32 = new AccessibilityUtilKt$$ExternalSyntheticLambda3(0);
                        accessibilityUtilKt$$ExternalSyntheticLambda32.f$0 = placeableMo549measureBRTryo02;
                        accessibilityUtilKt$$ExternalSyntheticLambda32.f$1 = iMo52roundToPx0680j_42;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, i7, i6, null, accessibilityUtilKt$$ExternalSyntheticLambda32, 4, null);
                }
            }
        }), true, new AccessibilityUtilKt$$ExternalSyntheticLambda1()), 0.0f, fM739constructorimpl2, 1, null);
    }
}
