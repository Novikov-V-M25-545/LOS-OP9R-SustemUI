package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.ui.node.DrawModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LazyLayoutItemAnimator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LazyLayoutItemAnimator.DisplayingDisappearingItemsNode displayingDisappearingItemsNode = this.f$0.displayingNode;
        if (displayingDisappearingItemsNode != null) {
            DrawModifierNodeKt.invalidateDraw(displayingDisappearingItemsNode);
        }
        return Unit.INSTANCE;
    }
}
