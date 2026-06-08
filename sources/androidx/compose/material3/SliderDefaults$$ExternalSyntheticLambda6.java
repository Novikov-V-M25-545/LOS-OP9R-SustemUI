package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda6 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ SliderState f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        SliderState sliderState = this.f$1;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(((Constraints) obj3).value);
        int iMo52roundToPx0680j_4 = Dp.m740equalsimpl0(f, Dp.Unspecified) ? sliderState.orientation == Orientation.Vertical ? placeableMo549measureBRTryo0.width / 2 : placeableMo549measureBRTryo0.height / 2 : measureScope.mo52roundToPx0680j_4(f);
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        Pair pair = new Pair(SliderKt.CornerSizeAlignmentLine, Integer.valueOf(iMo52roundToPx0680j_4));
        Map mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        SliderDefaults$$ExternalSyntheticLambda9 sliderDefaults$$ExternalSyntheticLambda9 = new SliderDefaults$$ExternalSyntheticLambda9();
        sliderDefaults$$ExternalSyntheticLambda9.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return measureScope.layout(i, i2, mapSingletonMap, sliderDefaults$$ExternalSyntheticLambda9);
    }
}
