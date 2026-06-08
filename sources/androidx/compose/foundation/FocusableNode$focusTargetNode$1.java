package androidx.compose.foundation;

import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class FocusableNode$focusTargetNode$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((FocusStateImpl) obj, (FocusStateImpl) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(FocusStateImpl focusStateImpl, FocusStateImpl focusStateImpl2) {
        boolean zIsFocused;
        FocusableNode focusableNode = (FocusableNode) this.receiver;
        if (focusableNode.isAttached && (zIsFocused = focusStateImpl2.isFocused()) != focusStateImpl.isFocused()) {
            Function1 function1 = focusableNode.onFocusChange;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zIsFocused));
            }
            if (zIsFocused) {
                BuildersKt.launch$default(focusableNode.getCoroutineScope(), null, null, new FocusableNode$onFocusStateChange$1(focusableNode, null), 3);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                FocusableNode$$ExternalSyntheticLambda1 focusableNode$$ExternalSyntheticLambda1 = new FocusableNode$$ExternalSyntheticLambda1();
                focusableNode$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
                focusableNode$$ExternalSyntheticLambda1.f$1 = focusableNode;
                VarHandle.storeStoreFence();
                ObserverModifierNodeKt.observeReads(focusableNode, focusableNode$$ExternalSyntheticLambda1);
                LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) ref$ObjectRef.element;
                if (lazyLayoutPinnableItem != null) {
                    lazyLayoutPinnableItem.pin();
                } else {
                    lazyLayoutPinnableItem = null;
                }
                focusableNode.pinnedHandle = lazyLayoutPinnableItem;
                NodeCoordinator nodeCoordinator = focusableNode.globalLayoutCoordinates;
                if (nodeCoordinator != null && nodeCoordinator.getTail().isAttached) {
                    focusableNode.getFocusedBoundsObserver();
                }
            } else {
                LazyLayoutPinnableItem lazyLayoutPinnableItem2 = focusableNode.pinnedHandle;
                if (lazyLayoutPinnableItem2 != null) {
                    lazyLayoutPinnableItem2.release();
                }
                focusableNode.pinnedHandle = null;
                focusableNode.getFocusedBoundsObserver();
            }
            SemanticsModifierNodeKt.invalidateSemantics(focusableNode);
            MutableInteractionSource mutableInteractionSource = focusableNode.interactionSource;
            if (mutableInteractionSource != null) {
                if (!zIsFocused) {
                    FocusInteraction$Focus focusInteraction$Focus = focusableNode.focusedInteraction;
                    if (focusInteraction$Focus != null) {
                        focusableNode.emitWithFallback(mutableInteractionSource, new FocusInteraction$Unfocus(focusInteraction$Focus));
                        focusableNode.focusedInteraction = null;
                        return;
                    }
                    return;
                }
                FocusInteraction$Focus focusInteraction$Focus2 = focusableNode.focusedInteraction;
                if (focusInteraction$Focus2 != null) {
                    focusableNode.emitWithFallback(mutableInteractionSource, new FocusInteraction$Unfocus(focusInteraction$Focus2));
                    focusableNode.focusedInteraction = null;
                }
                FocusInteraction$Focus focusInteraction$Focus3 = new FocusInteraction$Focus();
                focusableNode.emitWithFallback(mutableInteractionSource, focusInteraction$Focus3);
                focusableNode.focusedInteraction = focusInteraction$Focus3;
            }
        }
    }
}
