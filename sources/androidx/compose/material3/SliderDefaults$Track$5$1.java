package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderDefaults$Track$5$1 implements Function3 {
    public static final SliderDefaults$Track$5$1 INSTANCE = new SliderDefaults$Track$5$1(0);
    public static final SliderDefaults$Track$5$1 INSTANCE$1 = new SliderDefaults$Track$5$1(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SliderDefaults$Track$5$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                long j = ((Offset) obj2).packedValue;
                long j2 = ((Color) obj3).value;
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                SliderDefaults.m293drawStopIndicatorx3O1jOs((DrawScope) obj, j, SliderDefaults.TickSize, j2);
                break;
            default:
                long j3 = ((Offset) obj2).packedValue;
                long j4 = ((Color) obj3).value;
                SliderDefaults sliderDefaults2 = SliderDefaults.INSTANCE;
                SliderDefaults.m293drawStopIndicatorx3O1jOs((DrawScope) obj, j3, SliderDefaults.TickSize, j4);
                break;
        }
        return unit;
    }
}
