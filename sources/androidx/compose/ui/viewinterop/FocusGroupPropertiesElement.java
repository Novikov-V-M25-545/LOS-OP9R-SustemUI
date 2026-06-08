package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.CancelIndicatingFocusBoundaryScope;
import androidx.compose.ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.AndroidComposeView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FocusGroupPropertiesElement extends ModifierNodeElement {
    public static final FocusGroupPropertiesElement INSTANCE = new FocusGroupPropertiesElement();

    private FocusGroupPropertiesElement() {
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        final FocusGroupPropertiesNode focusGroupPropertiesNode = new FocusGroupPropertiesNode();
        focusGroupPropertiesNode.onEnter = new Function1() { // from class: androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$onEnter$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = (CancelIndicatingFocusBoundaryScope) obj;
                View viewAccess$getEmbeddedView = FocusGroupNode_androidKt.access$getEmbeddedView(focusGroupPropertiesNode);
                if (!viewAccess$getEmbeddedView.isFocused() && !viewAccess$getEmbeddedView.hasFocus()) {
                    if (!FocusInteropUtils_androidKt.requestInteropFocus(viewAccess$getEmbeddedView, FocusInteropUtils_androidKt.m356toAndroidFocusDirection3ESFkO8(cancelIndicatingFocusBoundaryScope.requestedFocusDirection), FocusGroupNode_androidKt.access$getCurrentlyFocusedRect(((AndroidComposeView) DelegatableNodeKt.requireOwner(focusGroupPropertiesNode)).focusOwner, DelegatableNode_androidKt.requireView(focusGroupPropertiesNode), viewAccess$getEmbeddedView))) {
                        cancelIndicatingFocusBoundaryScope.isCanceled = true;
                    }
                }
                return Unit.INSTANCE;
            }
        };
        focusGroupPropertiesNode.onExit = new Function1() { // from class: androidx.compose.ui.viewinterop.FocusGroupPropertiesNode$onExit$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = (CancelIndicatingFocusBoundaryScope) obj;
                View viewAccess$getEmbeddedView = FocusGroupNode_androidKt.access$getEmbeddedView(focusGroupPropertiesNode);
                if (viewAccess$getEmbeddedView.hasFocus()) {
                    FocusOwnerImpl focusOwnerImpl = ((AndroidComposeView) DelegatableNodeKt.requireOwner(focusGroupPropertiesNode)).focusOwner;
                    View viewRequireView = DelegatableNode_androidKt.requireView(focusGroupPropertiesNode);
                    if (viewAccess$getEmbeddedView instanceof ViewGroup) {
                        Rect rectAccess$getCurrentlyFocusedRect = FocusGroupNode_androidKt.access$getCurrentlyFocusedRect(focusOwnerImpl, viewRequireView, viewAccess$getEmbeddedView);
                        Integer numM356toAndroidFocusDirection3ESFkO8 = FocusInteropUtils_androidKt.m356toAndroidFocusDirection3ESFkO8(cancelIndicatingFocusBoundaryScope.requestedFocusDirection);
                        int iIntValue = numM356toAndroidFocusDirection3ESFkO8 != null ? numM356toAndroidFocusDirection3ESFkO8.intValue() : 130;
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View view = focusGroupPropertiesNode.focusedChild;
                        View viewFindNextFocus = view != null ? focusFinder.findNextFocus((ViewGroup) viewRequireView, view, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) viewRequireView, rectAccess$getCurrentlyFocusedRect, iIntValue);
                        if (viewFindNextFocus != null && FocusGroupNode_androidKt.access$containsDescendant(viewAccess$getEmbeddedView, viewFindNextFocus)) {
                            viewFindNextFocus.requestFocus(iIntValue, rectAccess$getCurrentlyFocusedRect);
                            cancelIndicatingFocusBoundaryScope.isCanceled = true;
                        } else if (!viewRequireView.requestFocus()) {
                            throw new IllegalStateException("host view did not take focus");
                        }
                    } else if (!viewRequireView.requestFocus()) {
                        throw new IllegalStateException("host view did not take focus");
                    }
                }
                return Unit.INSTANCE;
            }
        };
        VarHandle.storeStoreFence();
        return focusGroupPropertiesNode;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return "FocusGroupProperties".hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void update(Modifier.Node node) {
    }
}
