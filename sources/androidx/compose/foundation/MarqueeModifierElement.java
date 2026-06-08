package androidx.compose.foundation;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MarqueeModifierElement extends ModifierNodeElement {
    public int delayMillis;
    public int initialDelayMillis;
    public int iterations;
    public MarqueeSpacing$Companion$$ExternalSyntheticLambda0 spacing;
    public float velocity;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        int i = this.iterations;
        int i2 = this.delayMillis;
        int i3 = this.initialDelayMillis;
        MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0 = this.spacing;
        float f = this.velocity;
        MarqueeModifierNode marqueeModifierNode = new MarqueeModifierNode();
        marqueeModifierNode.iterations = i;
        marqueeModifierNode.delayMillis = i2;
        marqueeModifierNode.initialDelayMillis = i3;
        marqueeModifierNode.velocity = f;
        marqueeModifierNode.contentWidth$delegate = new ParcelableSnapshotMutableIntState(0);
        marqueeModifierNode.containerWidth$delegate = new ParcelableSnapshotMutableIntState(0);
        marqueeModifierNode.hasFocus$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        marqueeModifierNode.spacing$delegate = SnapshotStateKt.mutableStateOf$default(marqueeSpacing$Companion$$ExternalSyntheticLambda0);
        MarqueeAnimationMode marqueeAnimationMode = new MarqueeAnimationMode();
        VarHandle.storeStoreFence();
        marqueeModifierNode.animationMode$delegate = SnapshotStateKt.mutableStateOf$default(marqueeAnimationMode);
        marqueeModifierNode.offset = AnimatableKt.Animatable(0.0f, 0.01f);
        MarqueeModifierNode$$ExternalSyntheticLambda2 marqueeModifierNode$$ExternalSyntheticLambda2 = new MarqueeModifierNode$$ExternalSyntheticLambda2();
        marqueeModifierNode$$ExternalSyntheticLambda2.f$0 = marqueeSpacing$Companion$$ExternalSyntheticLambda0;
        marqueeModifierNode$$ExternalSyntheticLambda2.f$1 = marqueeModifierNode;
        VarHandle.storeStoreFence();
        marqueeModifierNode.spacingPx$delegate = SnapshotStateKt.derivedStateOf(marqueeModifierNode$$ExternalSyntheticLambda2);
        VarHandle.storeStoreFence();
        return marqueeModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarqueeModifierElement)) {
            return false;
        }
        MarqueeModifierElement marqueeModifierElement = (MarqueeModifierElement) obj;
        return this.iterations == marqueeModifierElement.iterations && this.delayMillis == marqueeModifierElement.delayMillis && this.initialDelayMillis == marqueeModifierElement.initialDelayMillis && Intrinsics.areEqual(this.spacing, marqueeModifierElement.spacing) && Dp.m740equalsimpl0(this.velocity, marqueeModifierElement.velocity);
    }

    public final int hashCode() {
        int iHashCode = (hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.initialDelayMillis, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.delayMillis, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(0, Integer.hashCode(this.iterations) * 31, 31), 31), 31)) * 31;
        float f = this.velocity;
        float f2 = Dp.Hairline;
        return Float.hashCode(f) + iHashCode;
    }

    public final String toString() {
        return "MarqueeModifierElement(iterations=" + this.iterations + ", animationMode=Immediately, delayMillis=" + this.delayMillis + ", initialDelayMillis=" + this.initialDelayMillis + ", spacing=" + this.spacing + ", velocity=" + ((Object) Dp.m741toStringimpl(this.velocity)) + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        MarqueeModifierNode marqueeModifierNode = (MarqueeModifierNode) node;
        int i = this.iterations;
        int i2 = this.delayMillis;
        int i3 = this.initialDelayMillis;
        MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0 = this.spacing;
        float f = this.velocity;
        marqueeModifierNode.spacing$delegate.setValue(marqueeSpacing$Companion$$ExternalSyntheticLambda0);
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = marqueeModifierNode.animationMode$delegate;
        MarqueeAnimationMode marqueeAnimationMode = new MarqueeAnimationMode();
        VarHandle.storeStoreFence();
        parcelableSnapshotMutableState.setValue(marqueeAnimationMode);
        if (marqueeModifierNode.iterations == i && marqueeModifierNode.delayMillis == i2 && marqueeModifierNode.initialDelayMillis == i3 && Dp.m740equalsimpl0(marqueeModifierNode.velocity, f)) {
            return;
        }
        marqueeModifierNode.iterations = i;
        marqueeModifierNode.delayMillis = i2;
        marqueeModifierNode.initialDelayMillis = i3;
        marqueeModifierNode.velocity = f;
        marqueeModifierNode.restartAnimation();
    }
}
