package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerInputEventProcessor {
    public HitPathTracker hitPathTracker;
    public HitTestResult hitResult;
    public boolean isProcessing;
    public PointerInputChangeEventProducer pointerInputChangeEventProducer;
    public LayoutNode root;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: process-BIzXfog, reason: not valid java name */
    public final int m535processBIzXfog(PointerInputEvent pointerInputEvent, AndroidComposeView androidComposeView, boolean z) {
        byte b;
        int i;
        int i2;
        HitPathTracker hitPathTracker = this.hitPathTracker;
        HitTestResult hitTestResult = this.hitResult;
        if (this.isProcessing) {
            return 0;
        }
        try {
            this.isProcessing = true;
            InternalPointerEvent internalPointerEventProduce = this.pointerInputChangeEventProducer.produce(pointerInputEvent, androidComposeView);
            LongSparseArray longSparseArray = internalPointerEventProduce.changes;
            int size = longSparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                PointerInputChange pointerInputChange = (PointerInputChange) longSparseArray.valueAt(i3);
                if (!pointerInputChange.pressed && !pointerInputChange.previousPressed) {
                }
                b = false;
                break;
            }
            b = true;
            int size2 = longSparseArray.size();
            for (int i4 = 0; i4 < size2; i4++) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) longSparseArray.valueAt(i4);
                if (b != false || PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange2)) {
                    LayoutNode layoutNode = this.root;
                    long j = pointerInputChange2.position;
                    HitTestResult hitTestResult2 = this.hitResult;
                    int i5 = pointerInputChange2.type;
                    LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.ErrorMeasurePolicy;
                    layoutNode.m584hitTest6fMxITs$ui_release(j, hitTestResult2, i5, true);
                    if (!hitTestResult.values.isEmpty()) {
                        hitPathTracker.m529addHitPathQJqDSyo(pointerInputChange2.id, hitTestResult, PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange2));
                        hitTestResult.clear();
                    }
                }
            }
            boolean zDispatchChanges = hitPathTracker.dispatchChanges(internalPointerEventProduce, z);
            if (internalPointerEventProduce.suppressMovementConsumption) {
                i = 0;
            } else {
                int size3 = longSparseArray.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    PointerInputChange pointerInputChange3 = (PointerInputChange) longSparseArray.valueAt(i6);
                    if (!Offset.m381equalsimpl0(PointerEventKt.positionChangeInternal(pointerInputChange3, true), 0L) && pointerInputChange3.isConsumed()) {
                        i = 1;
                        break;
                    }
                }
                i = 0;
            }
            int size4 = longSparseArray.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size4) {
                    i2 = 0;
                    break;
                }
                if (((PointerInputChange) longSparseArray.valueAt(i7)).isConsumed()) {
                    i2 = 1;
                    break;
                }
                i7++;
            }
            int i8 = (zDispatchChanges ? 1 : 0) | (i << 1) | (i2 << 2);
            this.isProcessing = false;
            return i8;
        } catch (Throwable th) {
            this.isProcessing = false;
            throw th;
        }
    }
}
