package androidx.compose.material3;

import androidx.compose.foundation.gestures.DragScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderState$dragScope$1 implements DragScope {
    public /* synthetic */ SliderState this$0;

    @Override // androidx.compose.foundation.gestures.DragScope
    public final void dragBy(float f) {
        this.this$0.dispatchRawDelta(f);
    }
}
