package androidx.compose.material3;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderState f$0;

    public /* synthetic */ SliderKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2 = this.$r8$classId;
        SliderState sliderState = this.f$0;
        switch (i2) {
            case 0:
                IntSize intSize = (IntSize) obj;
                sliderState.thumbWidth$delegate.setIntValue((int) (intSize.packedValue >> 32));
                sliderState.thumbHeight$delegate.setIntValue((int) (intSize.packedValue & 4294967295L));
                break;
            case 1:
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = sliderState.valueState$delegate;
                float fFloatValue = ((Float) obj).floatValue();
                ClosedFloatRange closedFloatRange = (ClosedFloatRange) sliderState.valueRange;
                float fCoerceIn = RangesKt.coerceIn(fFloatValue, closedFloatRange._start, closedFloatRange._endInclusive);
                int i3 = sliderState.steps;
                boolean z = false;
                if (i3 > 0 && (i = i3 + 1) >= 0) {
                    float fAbs = fCoerceIn;
                    float f = fAbs;
                    int i4 = 0;
                    while (true) {
                        float fLerp = MathHelpersKt.lerp(closedFloatRange._start, closedFloatRange._endInclusive, i4 / i);
                        float f2 = fLerp - fCoerceIn;
                        if (Math.abs(f2) <= fAbs) {
                            fAbs = Math.abs(f2);
                            f = fLerp;
                        }
                        if (i4 != i) {
                            i4++;
                        } else {
                            fCoerceIn = f;
                        }
                    }
                }
                if (fCoerceIn != parcelableSnapshotMutableFloatState.getFloatValue()) {
                    if (fCoerceIn != parcelableSnapshotMutableFloatState.getFloatValue()) {
                        Function1 function1 = sliderState.onValueChange;
                        if (function1 != null) {
                            function1.invoke(Float.valueOf(fCoerceIn));
                        } else {
                            sliderState.setValue(fCoerceIn);
                        }
                    }
                    Function0 function0 = sliderState.onValueChangeFinished;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                sliderState.dispatchRawDelta(0.0f);
                sliderState.gestureEndAction.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
