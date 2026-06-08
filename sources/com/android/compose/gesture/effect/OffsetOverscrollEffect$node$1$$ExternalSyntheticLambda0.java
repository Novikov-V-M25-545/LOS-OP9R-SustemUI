package com.android.compose.gesture.effect;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import com.android.compose.ui.util.SpaceVectorConverter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OffsetOverscrollEffect$node$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MeasureScope f$0;
    public /* synthetic */ OffsetOverscrollEffect f$1;
    public /* synthetic */ Placeable f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MeasureScope measureScope = this.f$0;
        OffsetOverscrollEffect offsetOverscrollEffect = this.f$1;
        Placeable placeable = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        float f = OffsetOverscrollEffect.MaxDistance;
        int iComputeOffset = OffsetOverscrollEffect.Companion.computeOffset(measureScope, offsetOverscrollEffect.getOverscrollDistance());
        if (iComputeOffset != 0) {
            SpaceVectorConverter spaceVectorConverter = offsetOverscrollEffect.lastConverter;
            if (spaceVectorConverter == null) {
                throw new IllegalStateException("lastConverter is null, make sure to call requireConverter() only when overscrollDistance != 0f");
            }
            Placeable.PlacementScope.m571placeWithLayeraW9wM$default(placementScope, placeable, spaceVectorConverter.mo827toIntOffsetBjo55l4(iComputeOffset), null, 6);
        } else {
            placementScope.place(placeable, 0, 0, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
