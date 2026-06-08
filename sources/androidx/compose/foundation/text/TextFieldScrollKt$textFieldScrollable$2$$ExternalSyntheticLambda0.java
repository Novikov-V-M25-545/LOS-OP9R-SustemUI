package androidx.compose.foundation.text;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldScrollKt$textFieldScrollable$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TextFieldScrollerPosition f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextFieldScrollerPosition textFieldScrollerPosition = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = textFieldScrollerPosition.offset$delegate;
        float floatValue = parcelableSnapshotMutableFloatState.getFloatValue() + fFloatValue;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = textFieldScrollerPosition.maximum$delegate;
        if (floatValue > parcelableSnapshotMutableFloatState2.getFloatValue()) {
            fFloatValue = parcelableSnapshotMutableFloatState2.getFloatValue() - parcelableSnapshotMutableFloatState.getFloatValue();
        } else if (floatValue < 0.0f) {
            fFloatValue = -parcelableSnapshotMutableFloatState.getFloatValue();
        }
        parcelableSnapshotMutableFloatState.setFloatValue(parcelableSnapshotMutableFloatState.getFloatValue() + fFloatValue);
        return Float.valueOf(fFloatValue);
    }
}
