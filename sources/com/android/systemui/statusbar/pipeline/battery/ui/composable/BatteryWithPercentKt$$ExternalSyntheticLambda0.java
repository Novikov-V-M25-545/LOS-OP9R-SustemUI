package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import android.graphics.Rect;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.spatial.RelativeLayoutBounds;
import androidx.compose.ui.unit.IntRect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryWithPercentKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        IntRect boundsInScreen = ((RelativeLayoutBounds) obj).getBoundsInScreen();
        mutableState.setValue(new Rect(boundsInScreen.left, boundsInScreen.top, boundsInScreen.right, boundsInScreen.bottom));
        return Unit.INSTANCE;
    }
}
