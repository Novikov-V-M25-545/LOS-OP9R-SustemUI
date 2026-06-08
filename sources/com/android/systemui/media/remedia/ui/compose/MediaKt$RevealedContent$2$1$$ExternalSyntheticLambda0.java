package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$RevealedContent$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Placeable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fAbs;
        Function0 function0 = this.f$0;
        Placeable placeable = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            long jMo551getSizeYbymL2g = coordinates.mo551getSizeYbymL2g();
            float fFloatValue = ((Number) function0.invoke()).floatValue();
            if (fFloatValue >= 0.0f) {
                fAbs = ((Math.abs(fFloatValue) * ((int) (jMo551getSizeYbymL2g >> 32))) - placeable.getMeasuredWidth()) / 2;
            } else {
                fAbs = ((1 - (Math.abs(fFloatValue) / 2)) * ((int) (jMo551getSizeYbymL2g >> 32))) - (placeable.getMeasuredWidth() / 2);
            }
            placementScope.place(placeable, Math.round(fAbs), (((int) (jMo551getSizeYbymL2g & 4294967295L)) - placeable.getMeasuredHeight()) / 2, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
