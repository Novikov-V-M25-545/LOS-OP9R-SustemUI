package androidx.compose.ui.platform;

import androidx.compose.ui.node.OwnerScope;
import androidx.compose.ui.semantics.ScrollAxisRange;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollObservationScope implements OwnerScope {
    public List allScopes;
    public ScrollAxisRange horizontalScrollAxisRange;
    public Float oldXValue;
    public Float oldYValue;
    public int semanticsNodeId;
    public ScrollAxisRange verticalScrollAxisRange;

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean isValidOwnerScope() {
        return this.allScopes.contains(this);
    }
}
