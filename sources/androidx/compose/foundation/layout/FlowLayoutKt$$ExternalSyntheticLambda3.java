package androidx.compose.foundation.layout;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.MeasureResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlowLayoutKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ MutableVector f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableVector mutableVector = this.f$0;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            ((MeasureResult) objArr[i2]).placeChildren();
        }
        return Unit.INSTANCE;
    }
}
