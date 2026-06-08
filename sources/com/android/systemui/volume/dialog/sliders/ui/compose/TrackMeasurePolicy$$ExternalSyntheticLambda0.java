package com.android.systemui.volume.dialog.sliders.ui.compose;

import androidx.compose.material3.SliderState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import com.android.systemui.volume.dialog.sliders.ui.compose.Contents;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.MapBuilderKeys;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TrackMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TrackMeasurePolicy f$0;
    public /* synthetic */ MapBuilder f$1;
    public /* synthetic */ Placeable f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TrackMeasurePolicy trackMeasurePolicy = this.f$0;
        MapBuilder mapBuilder = this.f$1;
        Placeable placeable = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        float f = trackMeasurePolicy.gapSize;
        boolean z = trackMeasurePolicy.isVertical;
        SliderState sliderState = trackMeasurePolicy.sliderState;
        int iMo52roundToPx0680j_4 = placementScope.mo52roundToPx0680j_4(f);
        float coercedValueAsFraction = trackMeasurePolicy.shouldMirrorIcons ? 1 - sliderState.getCoercedValueAsFraction() : sliderState.getCoercedValueAsFraction();
        for (Contents contents : (MapBuilderKeys) mapBuilder.keySet()) {
            Placeable placeable2 = (Placeable) MapsKt.getValue(mapBuilder, contents);
            if (z) {
                placementScope.place(placeable2, 0, contents.calculatePosition(placeable2.height, placeable.height, iMo52roundToPx0680j_4, coercedValueAsFraction), 0.0f);
            } else {
                placementScope.place(placeable2, contents.calculatePosition(placeable2.width, placeable.width, iMo52roundToPx0680j_4, coercedValueAsFraction), 0, 0.0f);
            }
            if (!Intrinsics.areEqual(contents, Contents.Track.INSTANCE)) {
                ((MutableState) MapsKt.getValue(trackMeasurePolicy.isVisible, contents)).setValue(Boolean.valueOf(contents.isVisible(z ? placeable2.height : placeable2.width, z ? placeable.height : placeable.width, iMo52roundToPx0680j_4, coercedValueAsFraction)));
            }
        }
        return Unit.INSTANCE;
    }
}
