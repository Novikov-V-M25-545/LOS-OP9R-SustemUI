package androidx.compose.foundation.relocation;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BringIntoViewResponderNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BringIntoViewResponderNode f$0;
    public /* synthetic */ NodeCoordinator f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BringIntoViewResponderNode bringIntoViewResponderNode = this.f$0;
        Rect rectBringIntoView$localRect = BringIntoViewResponderNode.bringIntoView$localRect(bringIntoViewResponderNode, this.f$1, this.f$2);
        if (rectBringIntoView$localRect == null) {
            return null;
        }
        ContentInViewNode contentInViewNode = bringIntoViewResponderNode.responder;
        if (IntSize.m762equalsimpl0(contentInViewNode.viewportSize, 0L)) {
            InlineClassHelperKt.throwIllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return rectBringIntoView$localRect.m394translatek4lQ0M(contentInViewNode.m67relocationOffsetfbGrOKE(rectBringIntoView$localRect, contentInViewNode.viewportSize, 0L) ^ (-9223372034707292160L));
    }
}
