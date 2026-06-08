package androidx.compose.foundation;

import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CombinedClickableElement extends ModifierNodeElement {
    public final boolean hapticFeedbackEnabled;
    public final IndicationNodeFactory indicationNodeFactory;
    public final MutableInteractionSource interactionSource;
    public final Function0 onClick;
    public final String onClickLabel;
    public final Function0 onLongClick;
    public final String onLongClickLabel;
    public final boolean useLocalIndication;

    public CombinedClickableElement(MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, String str, Function0 function0, String str2, Function0 function02, boolean z2) {
        this.interactionSource = mutableInteractionSource;
        this.indicationNodeFactory = indicationNodeFactory;
        this.useLocalIndication = z;
        this.onClickLabel = str;
        this.onClick = function0;
        this.onLongClickLabel = str2;
        this.onLongClick = function02;
        this.hapticFeedbackEnabled = z2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        CombinedClickableNode combinedClickableNode = new CombinedClickableNode(this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, true, this.onClickLabel, null, this.onClick);
        combinedClickableNode.onLongClickLabel = this.onLongClickLabel;
        combinedClickableNode.onLongClick = this.onLongClick;
        combinedClickableNode.hapticFeedbackEnabled = this.hapticFeedbackEnabled;
        int i = LongObjectMapKt.$r8$clinit;
        combinedClickableNode.longKeyPressJobs = new MutableLongObjectMap(6);
        combinedClickableNode.doubleKeyClickStates = new MutableLongObjectMap(6);
        VarHandle.storeStoreFence();
        return combinedClickableNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return Intrinsics.areEqual(this.interactionSource, combinedClickableElement.interactionSource) && Intrinsics.areEqual(this.indicationNodeFactory, combinedClickableElement.indicationNodeFactory) && this.useLocalIndication == combinedClickableElement.useLocalIndication && Intrinsics.areEqual(this.onClickLabel, combinedClickableElement.onClickLabel) && this.onClick == combinedClickableElement.onClick && Intrinsics.areEqual(this.onLongClickLabel, combinedClickableElement.onLongClickLabel) && this.onLongClick == combinedClickableElement.onLongClick && this.hapticFeedbackEnabled == combinedClickableElement.hapticFeedbackEnabled;
    }

    public final int hashCode() {
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        int iHashCode = (mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0) * 31;
        IndicationNodeFactory indicationNodeFactory = this.indicationNodeFactory;
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (indicationNodeFactory != null ? indicationNodeFactory.hashCode() : 0)) * 31, 31, this.useLocalIndication), 31, true);
        String str = this.onClickLabel;
        int iHashCode2 = (this.onClick.hashCode() + ((iM + (str != null ? str.hashCode() : 0)) * 961)) * 31;
        String str2 = this.onLongClickLabel;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Function0 function0 = this.onLongClick;
        return Boolean.hashCode(this.hapticFeedbackEnabled) + ((iHashCode3 + (function0 != null ? function0.hashCode() : 0)) * 961);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl;
        CombinedClickableNode combinedClickableNode = (CombinedClickableNode) node;
        combinedClickableNode.hapticFeedbackEnabled = this.hapticFeedbackEnabled;
        String str = combinedClickableNode.onLongClickLabel;
        String str2 = this.onLongClickLabel;
        if (!Intrinsics.areEqual(str, str2)) {
            combinedClickableNode.onLongClickLabel = str2;
            SemanticsModifierNodeKt.invalidateSemantics(combinedClickableNode);
        }
        boolean z = false;
        boolean z2 = combinedClickableNode.onLongClick == null;
        Function0 function0 = this.onLongClick;
        if (z2 != (function0 == null)) {
            combinedClickableNode.disposeInteractions();
            SemanticsModifierNodeKt.invalidateSemantics(combinedClickableNode);
            z = true;
        }
        combinedClickableNode.onLongClick = function0;
        boolean z3 = !combinedClickableNode.enabled ? true : z;
        combinedClickableNode.m23updateCommonO2vRcR0(this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, true, this.onClickLabel, null, this.onClick);
        if (!z3 || (suspendingPointerInputModifierNodeImpl = combinedClickableNode.pointerInputNode) == null) {
            return;
        }
        suspendingPointerInputModifierNodeImpl.resetPointerInputHandler();
    }
}
