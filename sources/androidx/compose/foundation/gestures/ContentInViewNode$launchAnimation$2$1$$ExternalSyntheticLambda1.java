package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ContentInViewNode f$0;
    public /* synthetic */ UpdatableAnimationState f$1;
    public /* synthetic */ BringIntoViewSpec f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit;
        ContentInViewNode contentInViewNode = this.f$0;
        UpdatableAnimationState updatableAnimationState = this.f$1;
        BringIntoViewSpec bringIntoViewSpec = this.f$2;
        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = contentInViewNode.bringIntoViewRequests;
        while (true) {
            MutableVector mutableVector = bringIntoViewRequestPriorityQueue.requests;
            int i = mutableVector.size;
            unit = Unit.INSTANCE;
            if (i == 0) {
                break;
            }
            if (i == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Rect rect = (Rect) ((ContentInViewNode.Request) mutableVector.content[i - 1]).currentBounds.invoke();
            if (!(rect == null ? true : ContentInViewNode.m65isMaxVisibleEQwtKw$default(contentInViewNode, rect, 0L, 0L, 3))) {
                break;
            }
            MutableVector mutableVector2 = bringIntoViewRequestPriorityQueue.requests;
            ((ContentInViewNode.Request) mutableVector2.removeAt(mutableVector2.size - 1)).continuation.resumeWith(unit);
        }
        if (contentInViewNode.trackingFocusedChild) {
            Rect rect2 = (Rect) contentInViewNode.getFocusedRect.invoke();
            if (rect2 != null && ContentInViewNode.m65isMaxVisibleEQwtKw$default(contentInViewNode, rect2, 0L, 0L, 3)) {
                contentInViewNode.trackingFocusedChild = false;
            }
        }
        updatableAnimationState.value = ContentInViewNode.m64access$calculateScrollDeltaI_oMVgE(contentInViewNode, bringIntoViewSpec, 0L);
        return unit;
    }
}
