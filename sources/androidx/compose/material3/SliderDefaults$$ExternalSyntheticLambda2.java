package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderColors f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                SliderColors sliderColors = this.f$0;
                boolean z = this.f$1;
                DrawScope drawScope = (DrawScope) obj;
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                long jM291trackColorWaAFU9c$material3 = sliderColors.m291trackColorWaAFU9c$material3(z, true);
                SliderDefaults.m293drawStopIndicatorx3O1jOs(drawScope, ((Offset) obj2).packedValue, SliderDefaults.TrackStopIndicatorSize, jM291trackColorWaAFU9c$material3);
                break;
            default:
                SliderColors sliderColors2 = this.f$0;
                boolean z2 = this.f$1;
                DrawScope drawScope2 = (DrawScope) obj;
                SliderDefaults sliderDefaults2 = SliderDefaults.INSTANCE;
                long jM291trackColorWaAFU9c$material32 = sliderColors2.m291trackColorWaAFU9c$material3(z2, true);
                SliderDefaults.m293drawStopIndicatorx3O1jOs(drawScope2, ((Offset) obj2).packedValue, SliderDefaults.TrackStopIndicatorSize, jM291trackColorWaAFU9c$material32);
                break;
        }
        return unit;
    }
}
