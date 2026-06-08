package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ButtonComponent$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ MutableIntState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        MutableIntState mutableIntState = this.f$1;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (LayoutCoordinatesKt.boundsInRoot((LayoutCoordinates) obj).m389getBottomCenterF1C5BW0() >> 32));
        float f2 = f / 2;
        ((ParcelableSnapshotMutableIntState) mutableIntState).setIntValue(fIntBitsToFloat < f2 ? 3 : fIntBitsToFloat > f2 ? 5 : 1);
        return Unit.INSTANCE;
    }
}
