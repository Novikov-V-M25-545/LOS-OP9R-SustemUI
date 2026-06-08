package com.android.compose.ui.graphics;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DrawInContainerElement extends ModifierNodeElement {
    public Function2 clipPath;
    public Function0 enabled;
    public ContainerState state;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        ContainerState containerState = this.state;
        Function0 function0 = this.enabled;
        Function2 function2 = this.clipPath;
        DrawInContainerNode drawInContainerNode = new DrawInContainerNode();
        drawInContainerNode.state = containerState;
        drawInContainerNode.enabled = function0;
        drawInContainerNode.clipPath = function2;
        drawInContainerNode.lastOffsetInWindow$delegate = SnapshotStateKt.mutableStateOf$default(Offset.m379boximpl(0L));
        drawInContainerNode.zIndex$delegate = new ParcelableSnapshotMutableFloatState(0.0f);
        VarHandle.storeStoreFence();
        return drawInContainerNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawInContainerElement)) {
            return false;
        }
        DrawInContainerElement drawInContainerElement = (DrawInContainerElement) obj;
        return Intrinsics.areEqual(this.state, drawInContainerElement.state) && Intrinsics.areEqual(this.enabled, drawInContainerElement.enabled) && Float.compare(0.0f, 0.0f) == 0 && Intrinsics.areEqual(this.clipPath, drawInContainerElement.clipPath);
    }

    public final int hashCode() {
        return this.clipPath.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m((this.enabled.hashCode() + (this.state.hashCode() * 31)) * 31, 0.0f, 31);
    }

    public final String toString() {
        return "DrawInContainerElement(state=" + this.state + ", enabled=" + this.enabled + ", zIndex=0.0, clipPath=" + this.clipPath + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        DrawInContainerNode drawInContainerNode = (DrawInContainerNode) node;
        drawInContainerNode.state = this.state;
        drawInContainerNode.enabled = this.enabled;
        drawInContainerNode.zIndex$delegate.setFloatValue(0.0f);
        drawInContainerNode.clipPath = this.clipPath;
    }
}
