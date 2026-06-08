package androidx.compose.ui.scrollcapture;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollCapture {
    public ParcelableSnapshotMutableState scrollCaptureInProgress$delegate;

    /* JADX INFO: renamed from: androidx.compose.ui.scrollcapture.ScrollCapture$onScrollCaptureSearch$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((MutableVector) this.receiver).add((ScrollCaptureCandidate) obj);
            return Unit.INSTANCE;
        }
    }

    public final void onScrollCaptureSearch(AndroidComposeView androidComposeView, SemanticsOwner semanticsOwner, CoroutineContext coroutineContext, Consumer consumer) {
        Object obj;
        MutableVector mutableVector = new MutableVector(0, new ScrollCaptureCandidate[16]);
        ScrollCapture_androidKt.visitScrollCaptureCandidates(semanticsOwner.getUnmergedRootSemanticsNode(), 0, new AnonymousClass1(1, mutableVector, MutableVector.class, "add", "add(Ljava/lang/Object;)Z", 8));
        Arrays.sort(mutableVector.content, 0, mutableVector.size, ComparisonsKt___ComparisonsJvmKt.compareBy(new Function1() { // from class: androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(((ScrollCaptureCandidate) obj2).depth);
            }
        }, new Function1() { // from class: androidx.compose.ui.scrollcapture.ScrollCapture.onScrollCaptureSearch.3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Integer.valueOf(((ScrollCaptureCandidate) obj2).viewportBoundsInWindow.getHeight());
            }
        }));
        int i = mutableVector.size;
        if (i == 0) {
            obj = null;
        } else {
            obj = mutableVector.content[i - 1];
        }
        ScrollCaptureCandidate scrollCaptureCandidate = (ScrollCaptureCandidate) obj;
        if (scrollCaptureCandidate == null) {
            return;
        }
        IntRect intRect = scrollCaptureCandidate.viewportBoundsInWindow;
        ContextScope contextScopeCoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineContext);
        SemanticsNode semanticsNode = scrollCaptureCandidate.node;
        ComposeScrollCaptureCallback composeScrollCaptureCallback = new ComposeScrollCaptureCallback();
        composeScrollCaptureCallback.node = semanticsNode;
        composeScrollCaptureCallback.viewportBoundsInWindow = intRect;
        composeScrollCaptureCallback.listener = this;
        composeScrollCaptureCallback.composeView = androidComposeView;
        composeScrollCaptureCallback.coroutineScope = CoroutineScopeKt.plus(contextScopeCoroutineScope, DisableAnimationMotionDurationScale.INSTANCE);
        int height = intRect.getHeight();
        ComposeScrollCaptureCallback$scrollTracker$1 composeScrollCaptureCallback$scrollTracker$1 = new ComposeScrollCaptureCallback$scrollTracker$1(composeScrollCaptureCallback, null);
        RelativeScroller relativeScroller = new RelativeScroller();
        relativeScroller.viewportSize = height;
        relativeScroller.scrollBy = composeScrollCaptureCallback$scrollTracker$1;
        VarHandle.storeStoreFence();
        composeScrollCaptureCallback.scrollTracker = relativeScroller;
        VarHandle.storeStoreFence();
        NodeCoordinator nodeCoordinator = scrollCaptureCandidate.coordinates;
        Rect rectLocalBoundingBoxOf = LayoutCoordinatesKt.findRootCoordinates(nodeCoordinator).localBoundingBoxOf(nodeCoordinator, true);
        long jM758getTopLeftnOccac = intRect.m758getTopLeftnOccac();
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(androidComposeView, RectHelper_androidKt.toAndroidRect(IntRectKt.roundToIntRect(rectLocalBoundingBoxOf)), new Point((int) (jM758getTopLeftnOccac >> 32), (int) (jM758getTopLeftnOccac & 4294967295L)), composeScrollCaptureCallback);
        scrollCaptureTarget.setScrollBounds(RectHelper_androidKt.toAndroidRect(intRect));
        consumer.accept(scrollCaptureTarget);
    }
}
