package androidx.compose.foundation;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollState$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScrollState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScrollState scrollState = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = scrollState.value$delegate;
        float intValue = parcelableSnapshotMutableIntState.getIntValue() + fFloatValue + scrollState.accumulator;
        float fCoerceIn = RangesKt.coerceIn(intValue, 0.0f, scrollState._maxValueState.getIntValue());
        boolean z = intValue == fCoerceIn;
        float intValue2 = fCoerceIn - parcelableSnapshotMutableIntState.getIntValue();
        int iRound = Math.round(intValue2);
        parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + iRound);
        scrollState.accumulator = intValue2 - iRound;
        if (!z) {
            fFloatValue = intValue2;
        }
        return Float.valueOf(fFloatValue);
    }
}
