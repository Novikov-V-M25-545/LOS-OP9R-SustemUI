package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultScrollableState$scrollScope$1 implements ScrollScope {
    public /* synthetic */ DefaultScrollableState this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        DefaultScrollableState defaultScrollableState = this.this$0;
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        float fFloatValue = ((Number) defaultScrollableState.onDelta.invoke(Float.valueOf(f))).floatValue();
        defaultScrollableState.isLastScrollForwardState.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        defaultScrollableState.isLastScrollBackwardState.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
