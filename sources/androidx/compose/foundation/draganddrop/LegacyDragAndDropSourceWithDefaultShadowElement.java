package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.draganddrop.LegacyDragAndDropSourceNode;
import androidx.compose.foundation.draganddrop.LegacyDragSourceNodeWithDefaultPainter;
import androidx.compose.foundation.draganddrop.LegacyDragSourceNodeWithDefaultPainter.AnonymousClass2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LegacyDragAndDropSourceWithDefaultShadowElement extends ModifierNodeElement {
    public Function2 dragAndDropSourceHandler;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function2 function2 = this.dragAndDropSourceHandler;
        LegacyDragSourceNodeWithDefaultPainter legacyDragSourceNodeWithDefaultPainter = new LegacyDragSourceNodeWithDefaultPainter();
        legacyDragSourceNodeWithDefaultPainter.dragAndDropSourceHandler = function2;
        CacheDrawScopeDragShadowCallback cacheDrawScopeDragShadowCallback = new CacheDrawScopeDragShadowCallback();
        legacyDragSourceNodeWithDefaultPainter.delegate(new CacheDrawModifierNodeImpl(new CacheDrawScope(), new LegacyDragSourceNodeWithDefaultPainter$cacheDrawScopeDragShadowCallback$1$1(1, cacheDrawScopeDragShadowCallback, CacheDrawScopeDragShadowCallback.class, "cachePicture", "cachePicture(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", 0)));
        LegacyDragSourceNodeWithDefaultPainter$$ExternalSyntheticLambda0 legacyDragSourceNodeWithDefaultPainter$$ExternalSyntheticLambda0 = new LegacyDragSourceNodeWithDefaultPainter$$ExternalSyntheticLambda0();
        legacyDragSourceNodeWithDefaultPainter$$ExternalSyntheticLambda0.f$0 = cacheDrawScopeDragShadowCallback;
        VarHandle.storeStoreFence();
        LegacyDragSourceNodeWithDefaultPainter.AnonymousClass2 anonymousClass2 = legacyDragSourceNodeWithDefaultPainter.new AnonymousClass2(null);
        LegacyDragAndDropSourceNode legacyDragAndDropSourceNode = new LegacyDragAndDropSourceNode();
        legacyDragAndDropSourceNode.drawDragDecoration = legacyDragSourceNodeWithDefaultPainter$$ExternalSyntheticLambda0;
        legacyDragAndDropSourceNode.dragAndDropSourceHandler = anonymousClass2;
        DragAndDropNode dragAndDropNode = new DragAndDropNode(2, null);
        legacyDragAndDropSourceNode.delegate(dragAndDropNode);
        LegacyDragAndDropSourceNode.AnonymousClass1 anonymousClass1 = new LegacyDragAndDropSourceNode.AnonymousClass1();
        anonymousClass1.this$0 = legacyDragAndDropSourceNode;
        anonymousClass1.$dragAndDropModifierNode = dragAndDropNode;
        VarHandle.storeStoreFence();
        legacyDragAndDropSourceNode.delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(anonymousClass1));
        legacyDragSourceNodeWithDefaultPainter.delegate(legacyDragAndDropSourceNode);
        return legacyDragSourceNodeWithDefaultPainter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LegacyDragAndDropSourceWithDefaultShadowElement) {
            return Intrinsics.areEqual(this.dragAndDropSourceHandler, ((LegacyDragAndDropSourceWithDefaultShadowElement) obj).dragAndDropSourceHandler);
        }
        return false;
    }

    public final int hashCode() {
        return this.dragAndDropSourceHandler.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((LegacyDragSourceNodeWithDefaultPainter) node).dragAndDropSourceHandler = this.dragAndDropSourceHandler;
    }
}
