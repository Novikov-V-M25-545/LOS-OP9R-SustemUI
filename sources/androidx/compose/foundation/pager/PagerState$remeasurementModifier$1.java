package androidx.compose.foundation.pager;

import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.node.LayoutNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PagerState$remeasurementModifier$1 implements RemeasurementModifier {
    public /* synthetic */ DefaultPagerState this$0;

    @Override // androidx.compose.ui.layout.RemeasurementModifier
    public final void onRemeasurementAvailable(LayoutNode layoutNode) {
        this.this$0.remeasurement$delegate.setValue(layoutNode);
    }
}
