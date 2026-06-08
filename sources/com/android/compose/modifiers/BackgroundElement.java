package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends ModifierNodeElement {
    public Function0 alpha;
    public Function0 color;
    public Shape shape;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function0 function0 = this.color;
        Function0 function02 = this.alpha;
        Shape shape = this.shape;
        BackgroundNode backgroundNode = new BackgroundNode();
        backgroundNode.color = function0;
        backgroundNode.alpha = function02;
        backgroundNode.shape = shape;
        backgroundNode.lastSize = 9205357640488583168L;
        return backgroundNode;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && Intrinsics.areEqual(this.color, backgroundElement.color) && Intrinsics.areEqual(this.alpha, backgroundElement.alpha) && Intrinsics.areEqual(this.shape, backgroundElement.shape);
    }

    public final int hashCode() {
        return this.shape.hashCode() + ((this.alpha.hashCode() + (this.color.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        BackgroundNode backgroundNode = (BackgroundNode) node;
        backgroundNode.color = this.color;
        backgroundNode.alpha = this.alpha;
        backgroundNode.shape = this.shape;
    }
}
