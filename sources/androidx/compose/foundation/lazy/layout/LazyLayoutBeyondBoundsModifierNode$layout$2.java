package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.ui.layout.BeyondBoundsLayout$BeyondBoundsScope;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutBeyondBoundsModifierNode$layout$2 implements BeyondBoundsLayout$BeyondBoundsScope {
    public /* synthetic */ int $direction;
    public /* synthetic */ Ref$ObjectRef $interval;
    public /* synthetic */ LazyLayoutBeyondBoundsModifierNode this$0;

    @Override // androidx.compose.ui.layout.BeyondBoundsLayout$BeyondBoundsScope
    public final boolean getHasMoreContent() {
        return this.this$0.m161hasMoreContentFR3nfPY((LazyLayoutBeyondBoundsInfo.Interval) this.$interval.element, this.$direction);
    }
}
