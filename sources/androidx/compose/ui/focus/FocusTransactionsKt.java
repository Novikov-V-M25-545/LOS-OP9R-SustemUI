package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.NoWhenBranchMatchedException;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FocusTransactionsKt {
    public static final boolean clearFocus(FocusTargetNode focusTargetNode, boolean z) {
        int iOrdinal = focusTargetNode.getFocusState$1().ordinal();
        if (iOrdinal == 0) {
            ((AndroidComposeView) DelegatableNodeKt.requireOwner(focusTargetNode)).focusOwner.setActiveFocusTargetNode(null);
            focusTargetNode.dispatchFocusCallbacks$ui_release(FocusStateImpl.Active, FocusStateImpl.Inactive);
            return true;
        }
        if (iOrdinal == 1) {
            FocusTargetNode activeChild = FocusTraversalKt.getActiveChild(focusTargetNode);
            if (!(activeChild != null ? clearFocus(activeChild, z) : true)) {
                return false;
            }
            focusTargetNode.dispatchFocusCallbacks$ui_release(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
            return true;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (z) {
            ((AndroidComposeView) DelegatableNodeKt.requireOwner(focusTargetNode)).focusOwner.setActiveFocusTargetNode(null);
            focusTargetNode.dispatchFocusCallbacks$ui_release(FocusStateImpl.Captured, FocusStateImpl.Inactive);
        }
        return z;
    }

    /* JADX INFO: renamed from: performCustomClearFocus-Mxy_nc0, reason: not valid java name */
    public static final CustomDestinationResult m365performCustomClearFocusMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        int iOrdinal = focusTargetNode.getFocusState$1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode activeChild = FocusTraversalKt.getActiveChild(focusTargetNode);
                if (activeChild == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                CustomDestinationResult customDestinationResultM365performCustomClearFocusMxy_nc0 = m365performCustomClearFocusMxy_nc0(activeChild, i);
                CustomDestinationResult customDestinationResult = CustomDestinationResult.None;
                if (customDestinationResultM365performCustomClearFocusMxy_nc0 == customDestinationResult) {
                    customDestinationResultM365performCustomClearFocusMxy_nc0 = null;
                }
                if (customDestinationResultM365performCustomClearFocusMxy_nc0 != null) {
                    return customDestinationResultM365performCustomClearFocusMxy_nc0;
                }
                if (focusTargetNode.isProcessingCustomExit) {
                    return customDestinationResult;
                }
                focusTargetNode.isProcessingCustomExit = true;
                try {
                    FocusPropertiesImpl focusPropertiesImplFetchFocusProperties$ui_release = focusTargetNode.fetchFocusProperties$ui_release();
                    CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = new CancelIndicatingFocusBoundaryScope(i);
                    FocusOwnerImpl focusOwnerImpl = ((AndroidComposeView) DelegatableNodeKt.requireOwner(focusTargetNode)).focusOwner;
                    FocusTargetNode focusTargetNode2 = focusOwnerImpl.activeFocusTargetNode;
                    focusPropertiesImplFetchFocusProperties$ui_release.onExit.invoke(cancelIndicatingFocusBoundaryScope);
                    FocusTargetNode focusTargetNode3 = focusOwnerImpl.activeFocusTargetNode;
                    if (!cancelIndicatingFocusBoundaryScope.isCanceled) {
                        return (focusTargetNode2 == focusTargetNode3 || focusTargetNode3 == null) ? customDestinationResult : FocusRequester.Redirect == FocusRequester.Cancel ? CustomDestinationResult.Cancelled : CustomDestinationResult.Redirected;
                    }
                    FocusRequester focusRequester = FocusRequester.Default;
                    return CustomDestinationResult.Cancelled;
                } finally {
                    focusTargetNode.isProcessingCustomExit = false;
                }
            }
            if (iOrdinal == 2) {
                return CustomDestinationResult.Cancelled;
            }
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX INFO: renamed from: performCustomEnter-Mxy_nc0, reason: not valid java name */
    public static final CustomDestinationResult m366performCustomEnterMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        if (!focusTargetNode.isProcessingCustomEnter) {
            focusTargetNode.isProcessingCustomEnter = true;
            try {
                FocusPropertiesImpl focusPropertiesImplFetchFocusProperties$ui_release = focusTargetNode.fetchFocusProperties$ui_release();
                CancelIndicatingFocusBoundaryScope cancelIndicatingFocusBoundaryScope = new CancelIndicatingFocusBoundaryScope(i);
                FocusOwnerImpl focusOwnerImpl = ((AndroidComposeView) DelegatableNodeKt.requireOwner(focusTargetNode)).focusOwner;
                FocusTargetNode focusTargetNode2 = focusOwnerImpl.activeFocusTargetNode;
                focusPropertiesImplFetchFocusProperties$ui_release.onEnter.invoke(cancelIndicatingFocusBoundaryScope);
                FocusTargetNode focusTargetNode3 = focusOwnerImpl.activeFocusTargetNode;
                if (cancelIndicatingFocusBoundaryScope.isCanceled) {
                    FocusRequester focusRequester = FocusRequester.Default;
                    return CustomDestinationResult.Cancelled;
                }
                if (focusTargetNode2 != focusTargetNode3 && focusTargetNode3 != null) {
                    return FocusRequester.Redirect == FocusRequester.Cancel ? CustomDestinationResult.Cancelled : CustomDestinationResult.Redirected;
                }
            } finally {
                focusTargetNode.isProcessingCustomEnter = false;
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX INFO: renamed from: performCustomRequestFocus-Mxy_nc0, reason: not valid java name */
    public static final CustomDestinationResult m367performCustomRequestFocusMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        Modifier.Node nodeAccess$pop;
        NodeChain nodeChain;
        int iOrdinal = focusTargetNode.getFocusState$1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                FocusTargetNode activeChild = FocusTraversalKt.getActiveChild(focusTargetNode);
                if (activeChild != null) {
                    return m365performCustomClearFocusMxy_nc0(activeChild, i);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!focusTargetNode.node.isAttached) {
                    InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                }
                Modifier.Node node = focusTargetNode.node.parent;
                LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode);
                loop0: while (true) {
                    if (layoutNodeRequireLayoutNode == null) {
                        nodeAccess$pop = null;
                        break;
                    }
                    if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
                        while (node != null) {
                            if ((node.kindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
                                nodeAccess$pop = node;
                                MutableVector mutableVector = null;
                                while (nodeAccess$pop != null) {
                                    if (nodeAccess$pop instanceof FocusTargetNode) {
                                        break loop0;
                                    }
                                    if ((nodeAccess$pop.kindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                        int i2 = 0;
                                        for (Modifier.Node node2 = ((DelegatingNode) nodeAccess$pop).delegate; node2 != null; node2 = node2.child) {
                                            if ((node2.kindSet & LineageHardwareManager.FEATURE_VIBRATOR) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nodeAccess$pop = node2;
                                                } else {
                                                    if (mutableVector == null) {
                                                        mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                                    }
                                                    if (nodeAccess$pop != null) {
                                                        mutableVector.add(nodeAccess$pop);
                                                        nodeAccess$pop = null;
                                                    }
                                                    mutableVector.add(node2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                                }
                            }
                            node = node.parent;
                        }
                    }
                    layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                    node = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
                }
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeAccess$pop;
                if (focusTargetNode2 == null) {
                    return CustomDestinationResult.None;
                }
                int iOrdinal2 = focusTargetNode2.getFocusState$1().ordinal();
                if (iOrdinal2 == 0) {
                    return m366performCustomEnterMxy_nc0(focusTargetNode2, i);
                }
                if (iOrdinal2 == 1) {
                    return m367performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
                }
                if (iOrdinal2 == 2) {
                    return CustomDestinationResult.Cancelled;
                }
                if (iOrdinal2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                CustomDestinationResult customDestinationResultM367performCustomRequestFocusMxy_nc0 = m367performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
                CustomDestinationResult customDestinationResult = customDestinationResultM367performCustomRequestFocusMxy_nc0 != CustomDestinationResult.None ? customDestinationResultM367performCustomRequestFocusMxy_nc0 : null;
                return customDestinationResult == null ? m366performCustomEnterMxy_nc0(focusTargetNode2, i) : customDestinationResult;
            }
        }
        return CustomDestinationResult.None;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01eb A[ADDED_TO_REGION, LOOP:9: B:142:0x01eb->B:149:0x01fd, LOOP_START, PHI: r12
  0x01eb: PHI (r12v3 int) = (r12v2 int), (r12v4 int) binds: [B:141:0x01e9, B:149:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean performRequestFocus(final androidx.compose.ui.focus.FocusTargetNode r18) {
        /*
            Method dump skipped, instruction units count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusTransactionsKt.performRequestFocus(androidx.compose.ui.focus.FocusTargetNode):boolean");
    }
}
