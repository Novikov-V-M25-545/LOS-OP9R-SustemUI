package androidx.compose.ui.scrollcapture;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.scrollcapture.ScrollCapture;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwnerKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollCapture_androidKt {
    public static final void visitScrollCaptureCandidates(SemanticsNode semanticsNode, int i, Function1 function1) {
        SemanticsNode semanticsNode2;
        MutableVector mutableVector = new MutableVector(0, new SemanticsNode[16]);
        List children$ui_release = semanticsNode.getChildren$ui_release(false, false);
        while (true) {
            mutableVector.addAll(mutableVector.size, children$ui_release);
            while (true) {
                int i2 = mutableVector.size;
                if (i2 == 0) {
                    return;
                }
                semanticsNode2 = (SemanticsNode) mutableVector.removeAt(i2 - 1);
                boolean zIsHidden = SemanticsOwnerKt.isHidden(semanticsNode2);
                SemanticsConfiguration semanticsConfiguration = semanticsNode2.unmergedConfig;
                if (!zIsHidden) {
                    if (semanticsConfiguration.props.containsKey(SemanticsProperties.Disabled)) {
                        continue;
                    } else {
                        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = semanticsNode2.findCoordinatorToGetBounds$ui_release();
                        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release == null) {
                            throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("Expected semantics node to have a coordinator.");
                        }
                        IntRect intRectRoundToIntRect = IntRectKt.roundToIntRect(LayoutCoordinatesKt.boundsInWindow(nodeCoordinatorFindCoordinatorToGetBounds$ui_release));
                        if (intRectRoundToIntRect.left < intRectRoundToIntRect.right && intRectRoundToIntRect.top < intRectRoundToIntRect.bottom) {
                            Function2 function2 = (Function2) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsActions.ScrollByOffset);
                            ScrollAxisRange scrollAxisRange = (ScrollAxisRange) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.VerticalScrollAxisRange);
                            if (function2 == null || scrollAxisRange == null || ((Number) scrollAxisRange.maxValue.invoke()).floatValue() <= 0.0f) {
                                break;
                            }
                            int i3 = i + 1;
                            ScrollCaptureCandidate scrollCaptureCandidate = new ScrollCaptureCandidate();
                            scrollCaptureCandidate.node = semanticsNode2;
                            scrollCaptureCandidate.depth = i3;
                            scrollCaptureCandidate.viewportBoundsInWindow = intRectRoundToIntRect;
                            scrollCaptureCandidate.coordinates = nodeCoordinatorFindCoordinatorToGetBounds$ui_release;
                            VarHandle.storeStoreFence();
                            ((ScrollCapture.AnonymousClass1) function1).invoke(scrollCaptureCandidate);
                            visitScrollCaptureCandidates(semanticsNode2, i3, function1);
                        }
                    }
                }
            }
            children$ui_release = semanticsNode2.getChildren$ui_release(false, false);
        }
    }
}
