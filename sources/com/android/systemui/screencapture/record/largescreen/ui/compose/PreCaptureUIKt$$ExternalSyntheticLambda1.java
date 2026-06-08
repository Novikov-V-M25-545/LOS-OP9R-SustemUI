package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.lifecycle.Hydrator$StateDelegateProvider$provideDelegate$1;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreCaptureUIKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreCaptureViewModel f$0;

    public /* synthetic */ PreCaptureUIKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        PreCaptureViewModel preCaptureViewModel = this.f$0;
        switch (i) {
            case 0:
                Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates) obj);
                android.graphics.Rect rect = new android.graphics.Rect(MathKt.roundToInt(rectBoundsInWindow.left), MathKt.roundToInt(rectBoundsInWindow.top), MathKt.roundToInt(rectBoundsInWindow.right), MathKt.roundToInt(rectBoundsInWindow.bottom));
                StateFlowImpl stateFlowImpl = preCaptureViewModel.toolbarBoundsSource;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, rect);
                break;
            case 1:
                Hydrator$StateDelegateProvider$provideDelegate$1 hydrator$StateDelegateProvider$provideDelegate$1 = preCaptureViewModel.toolbarOpacity$delegate;
                KProperty kProperty = PreCaptureViewModel.$$delegatedProperties[5];
                ((ReusableGraphicsLayerScope) obj).setAlpha(((Number) hydrator$StateDelegateProvider$provideDelegate$1.$internalState.getValue()).floatValue());
                break;
            case 2:
                android.graphics.Rect rect2 = (android.graphics.Rect) obj;
                preCaptureViewModel.regionBoxSource.setValue(rect2);
                preCaptureViewModel.updateToolbarOpacityForRegionBox(rect2, false);
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                KProperty[] kPropertyArr = PreCaptureViewModel.$$delegatedProperties;
                preCaptureViewModel.updateToolbarOpacityForRegionBox(null, zBooleanValue);
                break;
        }
        return unit;
    }
}
