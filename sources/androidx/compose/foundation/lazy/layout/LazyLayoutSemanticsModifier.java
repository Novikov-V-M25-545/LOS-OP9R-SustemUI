package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends ModifierNodeElement {
    public Function0 itemProviderLambda;
    public Orientation orientation;
    public LazyLayoutSemanticState state;
    public boolean userScrollEnabled;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function0 function0 = this.itemProviderLambda;
        LazyLayoutSemanticState lazyLayoutSemanticState = this.state;
        Orientation orientation = this.orientation;
        boolean z = this.userScrollEnabled;
        LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode = new LazyLayoutSemanticsModifierNode();
        lazyLayoutSemanticsModifierNode.itemProviderLambda = function0;
        lazyLayoutSemanticsModifierNode.state = lazyLayoutSemanticState;
        lazyLayoutSemanticsModifierNode.orientation = orientation;
        lazyLayoutSemanticsModifierNode.userScrollEnabled = z;
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3(1);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3.f$0 = lazyLayoutSemanticsModifierNode;
        VarHandle.storeStoreFence();
        lazyLayoutSemanticsModifierNode.indexForKeyMapping = lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3;
        lazyLayoutSemanticsModifierNode.updateCachedSemanticsValues();
        VarHandle.storeStoreFence();
        return lazyLayoutSemanticsModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.itemProviderLambda == lazyLayoutSemanticsModifier.itemProviderLambda && Intrinsics.areEqual(this.state, lazyLayoutSemanticsModifier.state) && this.orientation == lazyLayoutSemanticsModifier.orientation && this.userScrollEnabled == lazyLayoutSemanticsModifier.userScrollEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + TransitionData$$ExternalSyntheticOutline0.m((this.orientation.hashCode() + ((this.state.hashCode() + (this.itemProviderLambda.hashCode() * 31)) * 31)) * 31, 31, this.userScrollEnabled);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode = (LazyLayoutSemanticsModifierNode) node;
        Function0 function0 = this.itemProviderLambda;
        LazyLayoutSemanticState lazyLayoutSemanticState = this.state;
        Orientation orientation = this.orientation;
        boolean z = this.userScrollEnabled;
        lazyLayoutSemanticsModifierNode.itemProviderLambda = function0;
        lazyLayoutSemanticsModifierNode.state = lazyLayoutSemanticState;
        if (lazyLayoutSemanticsModifierNode.orientation != orientation) {
            lazyLayoutSemanticsModifierNode.orientation = orientation;
            SemanticsModifierNodeKt.invalidateSemantics(lazyLayoutSemanticsModifierNode);
        }
        if (lazyLayoutSemanticsModifierNode.userScrollEnabled == z) {
            return;
        }
        lazyLayoutSemanticsModifierNode.userScrollEnabled = z;
        lazyLayoutSemanticsModifierNode.updateCachedSemanticsValues();
        SemanticsModifierNodeKt.invalidateSemantics(lazyLayoutSemanticsModifierNode);
    }
}
