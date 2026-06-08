package androidx.compose.foundation.gestures;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollableNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollableNode f$0;

    public /* synthetic */ ScrollableNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ScrollableNode scrollableNode = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(scrollableNode.isAttached);
            default:
                FocusTargetNode focusTargetNode = scrollableNode.focusTargetModifierNode;
                if (focusTargetNode.node.isAttached) {
                    FocusStateImpl focusState$1 = focusTargetNode.getFocusState$1();
                    if (focusState$1.getHasFocus()) {
                        if (focusState$1.isFocused()) {
                            return RectKt.m395Recttz77jQw(0L, IntSizeKt.m764toSizeozmzZPI(DelegatableNodeKt.requireLayoutCoordinates(focusTargetNode).measuredSize));
                        }
                        FocusTargetNode focusTargetNode2 = ((AndroidComposeView) DelegatableNodeKt.requireOwner(focusTargetNode)).focusOwner.activeFocusTargetNode;
                        if (focusTargetNode2 != null) {
                            return DelegatableNodeKt.requireLayoutCoordinates(focusTargetNode).localBoundingBoxOf(DelegatableNodeKt.requireLayoutCoordinates(focusTargetNode2), false);
                        }
                    }
                }
                return null;
        }
    }
}
