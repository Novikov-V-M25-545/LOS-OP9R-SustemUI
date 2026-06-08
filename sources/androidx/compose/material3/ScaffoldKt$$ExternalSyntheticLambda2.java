package androidx.compose.material3;

import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScaffoldKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ WindowInsets f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ ScaffoldKt$ScaffoldLayout$contentPadding$1$1 f$6;
    public /* synthetic */ Function2 f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMo52roundToPx0680j_4;
        int iMo52roundToPx0680j_42;
        int i;
        FabPlacement fabPlacement;
        WindowInsets windowInsets;
        Integer numValueOf;
        int iIntValue;
        int bottom;
        WindowInsets windowInsets2 = this.f$0;
        Function2 function2 = this.f$1;
        Function2 function22 = this.f$2;
        Function2 function23 = this.f$3;
        int i2 = this.f$4;
        Function2 function24 = this.f$5;
        ScaffoldKt$ScaffoldLayout$contentPadding$1$1 scaffoldKt$ScaffoldLayout$contentPadding$1$1 = this.f$6;
        Function2 function25 = this.f$7;
        SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
        Constraints constraints = (Constraints) obj2;
        float f = ScaffoldKt.FabSpacing;
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(constraints.value);
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(constraints.value);
        long jM719copyZbe2FdA$default = Constraints.m719copyZbe2FdA$default(constraints.value, 0, 0, 0, 0, 10, null);
        int left = windowInsets2.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection());
        int right = windowInsets2.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection());
        int bottom2 = windowInsets2.getBottom(subcomposeMeasureScope);
        Placeable placeableMo549measureBRTryo0 = ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.TopBar, function2))).mo549measureBRTryo0(jM719copyZbe2FdA$default);
        int i3 = (-left) - right;
        int i4 = -bottom2;
        Placeable placeableMo549measureBRTryo02 = ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Snackbar, function22))).mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(i3, i4, jM719copyZbe2FdA$default));
        Placeable placeableMo549measureBRTryo03 = ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Fab, function23))).mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(i3, i4, jM719copyZbe2FdA$default));
        int i5 = placeableMo549measureBRTryo03.width;
        if (i5 == 0 && placeableMo549measureBRTryo03.height == 0) {
            fabPlacement = null;
        } else {
            int i6 = placeableMo549measureBRTryo03.height;
            if (i2 == 0) {
                if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                    iMo52roundToPx0680j_4 = subcomposeMeasureScope.mo52roundToPx0680j_4(f);
                    i = iMo52roundToPx0680j_4 + left;
                } else {
                    iMo52roundToPx0680j_42 = subcomposeMeasureScope.mo52roundToPx0680j_4(f);
                    i = ((iM726getMaxWidthimpl - iMo52roundToPx0680j_42) - i5) - right;
                }
            } else if (i2 != 2 && i2 != 3) {
                i = (((iM726getMaxWidthimpl - i5) + left) - right) / 2;
            } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                iMo52roundToPx0680j_42 = subcomposeMeasureScope.mo52roundToPx0680j_4(f);
                i = ((iM726getMaxWidthimpl - iMo52roundToPx0680j_42) - i5) - right;
            } else {
                iMo52roundToPx0680j_4 = subcomposeMeasureScope.mo52roundToPx0680j_4(f);
                i = iMo52roundToPx0680j_4 + left;
            }
            fabPlacement = new FabPlacement();
            fabPlacement.left = i;
            fabPlacement.height = i6;
            VarHandle.storeStoreFence();
        }
        Placeable placeableMo549measureBRTryo04 = ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.BottomBar, function24))).mo549measureBRTryo0(jM719copyZbe2FdA$default);
        int i7 = 0;
        boolean z = placeableMo549measureBRTryo04.width == 0 && placeableMo549measureBRTryo04.height == 0;
        if (fabPlacement != null) {
            int i8 = fabPlacement.height;
            if (z || i2 == 3) {
                int iMo52roundToPx0680j_43 = subcomposeMeasureScope.mo52roundToPx0680j_4(f) + i8;
                windowInsets = windowInsets2;
                bottom = iMo52roundToPx0680j_43 + windowInsets.getBottom(subcomposeMeasureScope);
            } else {
                bottom = subcomposeMeasureScope.mo52roundToPx0680j_4(f) + placeableMo549measureBRTryo04.height + i8;
                windowInsets = windowInsets2;
            }
            numValueOf = Integer.valueOf(bottom);
        } else {
            windowInsets = windowInsets2;
            numValueOf = null;
        }
        int i9 = placeableMo549measureBRTryo02.height;
        if (i9 != 0) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(placeableMo549measureBRTryo04.height);
                if (z) {
                    numValueOf2 = null;
                }
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : windowInsets.getBottom(subcomposeMeasureScope);
            }
            i7 = iIntValue + i9;
        }
        InsetsPaddingValues insetsPaddingValues = new InsetsPaddingValues(windowInsets, subcomposeMeasureScope);
        Integer num = numValueOf;
        scaffoldKt$ScaffoldLayout$contentPadding$1$1.paddingHolder$delegate.setValue(new PaddingValuesImpl(PaddingKt.calculateStartPadding(insetsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), (placeableMo549measureBRTryo0.width == 0 && placeableMo549measureBRTryo0.height == 0) ? insetsPaddingValues.mo115calculateTopPaddingD9Ej5fM() : subcomposeMeasureScope.mo55toDpu2uoSUM(placeableMo549measureBRTryo0.height), PaddingKt.calculateEndPadding(insetsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), z ? insetsPaddingValues.mo112calculateBottomPaddingD9Ej5fM() : subcomposeMeasureScope.mo55toDpu2uoSUM(placeableMo549measureBRTryo04.height)));
        Placeable placeableMo549measureBRTryo05 = ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.MainContent, function25))).mo549measureBRTryo0(jM719copyZbe2FdA$default);
        ScaffoldKt$$ExternalSyntheticLambda4 scaffoldKt$$ExternalSyntheticLambda4 = new ScaffoldKt$$ExternalSyntheticLambda4();
        scaffoldKt$$ExternalSyntheticLambda4.f$0 = placeableMo549measureBRTryo05;
        scaffoldKt$$ExternalSyntheticLambda4.f$1 = placeableMo549measureBRTryo0;
        scaffoldKt$$ExternalSyntheticLambda4.f$2 = placeableMo549measureBRTryo02;
        scaffoldKt$$ExternalSyntheticLambda4.f$3 = iM726getMaxWidthimpl;
        scaffoldKt$$ExternalSyntheticLambda4.f$4 = windowInsets;
        scaffoldKt$$ExternalSyntheticLambda4.f$5 = subcomposeMeasureScope;
        scaffoldKt$$ExternalSyntheticLambda4.f$6 = iM725getMaxHeightimpl;
        scaffoldKt$$ExternalSyntheticLambda4.f$7 = i7;
        scaffoldKt$$ExternalSyntheticLambda4.f$8 = placeableMo549measureBRTryo04;
        scaffoldKt$$ExternalSyntheticLambda4.f$9 = fabPlacement;
        scaffoldKt$$ExternalSyntheticLambda4.f$10 = placeableMo549measureBRTryo03;
        scaffoldKt$$ExternalSyntheticLambda4.f$11 = num;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(subcomposeMeasureScope, iM726getMaxWidthimpl, iM725getMaxHeightimpl, null, scaffoldKt$$ExternalSyntheticLambda4, 4, null);
    }
}
