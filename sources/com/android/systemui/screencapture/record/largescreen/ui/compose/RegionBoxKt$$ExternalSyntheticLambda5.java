package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ RegionBoxState f$0;
    public /* synthetic */ Density f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Rect f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Icon f$7;
    public /* synthetic */ float f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ButtonPlacement buttonPlacement;
        RegionBoxState regionBoxState = this.f$0;
        Density density = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Rect rect = this.f$4;
        String str = this.f$5;
        Function0 function0 = this.f$6;
        Icon icon = this.f$7;
        float f3 = this.f$8;
        SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
        Constraints constraints = (Constraints) obj2;
        RegionBoxKt$$ExternalSyntheticLambda14 regionBoxKt$$ExternalSyntheticLambda14 = new RegionBoxKt$$ExternalSyntheticLambda14(0);
        regionBoxKt$$ExternalSyntheticLambda14.f$0 = rect;
        regionBoxKt$$ExternalSyntheticLambda14.f$1 = density;
        regionBoxKt$$ExternalSyntheticLambda14.f$2 = regionBoxState;
        VarHandle.storeStoreFence();
        Placeable placeableMo549measureBRTryo0 = (regionBoxState.getDragMode() == DragMode.RESIZING || regionBoxState.getDragMode() == DragMode.DRAWING) ? ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose("dimensionPill", ComposableLambdaKt.composableLambdaInstance(-1044457174, true, regionBoxKt$$ExternalSyntheticLambda14)))).mo549measureBRTryo0(constraints.value) : null;
        float fMo55toDpu2uoSUM = placeableMo549measureBRTryo0 != null ? density.mo55toDpu2uoSUM(placeableMo549measureBRTryo0.height) : Dp.m739constructorimpl(0);
        float fM739constructorimpl = Dp.m739constructorimpl(16);
        RegionBoxKt$$ExternalSyntheticLambda14 regionBoxKt$$ExternalSyntheticLambda142 = new RegionBoxKt$$ExternalSyntheticLambda14(1);
        regionBoxKt$$ExternalSyntheticLambda142.f$0 = str;
        regionBoxKt$$ExternalSyntheticLambda142.f$1 = function0;
        regionBoxKt$$ExternalSyntheticLambda142.f$2 = icon;
        VarHandle.storeStoreFence();
        Placeable placeable = placeableMo549measureBRTryo0;
        Measurable measurable = (Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose("buttonMeasurer", ComposableLambdaKt.composableLambdaInstance(2101350954, true, regionBoxKt$$ExternalSyntheticLambda142)));
        long j = constraints.value;
        Placeable placeableMo549measureBRTryo02 = measurable.mo549measureBRTryo0(j);
        float fMo55toDpu2uoSUM2 = density.mo55toDpu2uoSUM(placeableMo549measureBRTryo02.width);
        float fMo55toDpu2uoSUM3 = density.mo55toDpu2uoSUM(placeableMo549measureBRTryo02.height);
        if (Float.compare(f, fMo55toDpu2uoSUM2) <= 0 || Float.compare(f2, fMo55toDpu2uoSUM3) <= 0) {
            float floatValue = regionBoxState.screenWidth$delegate.getFloatValue();
            float floatValue2 = regionBoxState.screenHeight$delegate.getFloatValue();
            float f4 = placeableMo549measureBRTryo02.width;
            float f5 = placeableMo549measureBRTryo02.height;
            float fMo58toPx0680j_4 = density.mo58toPx0680j_4(fM739constructorimpl);
            float f6 = rect.left;
            float f7 = rect.bottom;
            float f8 = rect.top;
            float f9 = rect.right;
            float f10 = f9 - f6;
            float f11 = ((f10 - f4) / 2.0f) + f6;
            float f12 = (f8 - f5) - fMo58toPx0680j_4;
            float f13 = ((f10 + f4) / 2.0f) + f6;
            float f14 = f8 - fMo58toPx0680j_4;
            if (f11 < 0.0f || f12 < 0.0f || f13 > floatValue || f14 > floatValue2) {
                float fMo58toPx0680j_42 = density.mo58toPx0680j_4(fMo55toDpu2uoSUM) + f7 + fMo58toPx0680j_4;
                float f15 = fMo58toPx0680j_42 + f5;
                if (f11 < 0.0f || fMo58toPx0680j_42 < 0.0f || f13 > floatValue || f15 > floatValue2) {
                    float f16 = f9 + fMo58toPx0680j_4;
                    float f17 = f7 - f8;
                    buttonPlacement = (f16 < 0.0f || ((f17 - f5) / 2.0f) + f8 < 0.0f || f16 + f4 > floatValue || ((f17 + f5) / 2.0f) + f8 > floatValue2) ? ButtonPlacement.Left : ButtonPlacement.Right;
                } else {
                    buttonPlacement = ButtonPlacement.Bottom;
                }
            } else {
                buttonPlacement = ButtonPlacement.Top;
            }
        } else {
            buttonPlacement = ButtonPlacement.Inside;
        }
        RegionBoxKt$$ExternalSyntheticLambda16 regionBoxKt$$ExternalSyntheticLambda16 = new RegionBoxKt$$ExternalSyntheticLambda16();
        regionBoxKt$$ExternalSyntheticLambda16.f$0 = buttonPlacement;
        regionBoxKt$$ExternalSyntheticLambda16.f$1 = rect;
        regionBoxKt$$ExternalSyntheticLambda16.f$2 = placeableMo549measureBRTryo02;
        regionBoxKt$$ExternalSyntheticLambda16.f$3 = density;
        regionBoxKt$$ExternalSyntheticLambda16.f$4 = regionBoxState;
        regionBoxKt$$ExternalSyntheticLambda16.f$5 = str;
        regionBoxKt$$ExternalSyntheticLambda16.f$6 = function0;
        regionBoxKt$$ExternalSyntheticLambda16.f$7 = icon;
        regionBoxKt$$ExternalSyntheticLambda16.f$8 = fM739constructorimpl;
        regionBoxKt$$ExternalSyntheticLambda16.f$9 = fMo55toDpu2uoSUM;
        VarHandle.storeStoreFence();
        Placeable placeableMo549measureBRTryo03 = ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose("captureButton", ComposableLambdaKt.composableLambdaInstance(1628745814, true, regionBoxKt$$ExternalSyntheticLambda16)))).mo549measureBRTryo0(j);
        RegionBoxKt$$ExternalSyntheticLambda17 regionBoxKt$$ExternalSyntheticLambda17 = new RegionBoxKt$$ExternalSyntheticLambda17();
        regionBoxKt$$ExternalSyntheticLambda17.f$0 = f;
        regionBoxKt$$ExternalSyntheticLambda17.f$1 = f2;
        regionBoxKt$$ExternalSyntheticLambda17.f$2 = f3;
        VarHandle.storeStoreFence();
        Placeable placeableMo549measureBRTryo04 = ((Measurable) CollectionsKt.first(subcomposeMeasureScope.subcompose("selectionBox", ComposableLambdaKt.composableLambdaInstance(-1796132437, true, regionBoxKt$$ExternalSyntheticLambda17)))).mo549measureBRTryo0(j);
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        RegionBoxKt$$ExternalSyntheticLambda18 regionBoxKt$$ExternalSyntheticLambda18 = new RegionBoxKt$$ExternalSyntheticLambda18();
        regionBoxKt$$ExternalSyntheticLambda18.f$0 = placeableMo549measureBRTryo04;
        regionBoxKt$$ExternalSyntheticLambda18.f$1 = placeable;
        regionBoxKt$$ExternalSyntheticLambda18.f$2 = placeableMo549measureBRTryo03;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(subcomposeMeasureScope, iM726getMaxWidthimpl, iM725getMaxHeightimpl, null, regionBoxKt$$ExternalSyntheticLambda18, 4, null);
    }
}
