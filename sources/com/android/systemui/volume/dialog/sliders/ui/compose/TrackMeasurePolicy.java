package com.android.systemui.volume.dialog.sliders.ui.compose;

import androidx.compose.material3.OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.material3.SliderState;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.volume.dialog.sliders.ui.compose.Contents;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TrackMeasurePolicy implements MeasurePolicy {
    public float gapSize;
    public boolean isVertical;
    public Map isVisible;
    public boolean shouldMirrorIcons;
    public SliderState sliderState;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = (Measurable) list.get(i);
            Object layoutId = LayoutIdKt.getLayoutId(measurable);
            Contents.Track track = Contents.Track.INSTANCE;
            if (Intrinsics.areEqual(layoutId, track)) {
                Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
                int iMin = Math.min(placeableMo549measureBRTryo0.width, placeableMo549measureBRTryo0.height);
                long jM719copyZbe2FdA$default = Constraints.m719copyZbe2FdA$default(j, 0, iMin, 0, iMin, 5, null);
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put(track, placeableMo549measureBRTryo0);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Measurable measurable2 = (Measurable) it.next();
                    if (!Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), track)) {
                        Contents mirrored = (Contents) LayoutIdKt.getLayoutId(measurable2);
                        if (this.shouldMirrorIcons) {
                            mirrored = mirrored.getMirrored();
                        }
                        mapBuilder.put(mirrored, measurable2.mo549measureBRTryo0(jM719copyZbe2FdA$default));
                    }
                }
                MapBuilder mapBuilderBuild = mapBuilder.build();
                int i2 = placeableMo549measureBRTryo0.width;
                int i3 = placeableMo549measureBRTryo0.height;
                TrackMeasurePolicy$$ExternalSyntheticLambda0 trackMeasurePolicy$$ExternalSyntheticLambda0 = new TrackMeasurePolicy$$ExternalSyntheticLambda0();
                trackMeasurePolicy$$ExternalSyntheticLambda0.f$0 = this;
                trackMeasurePolicy$$ExternalSyntheticLambda0.f$1 = mapBuilderBuild;
                trackMeasurePolicy$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default(measureScope, i2, i3, null, trackMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
            }
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }
}
