package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.compose.ui.platform.AndroidComposeView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PointerInputChangeEventProducer {
    public LongSparseArray previousPointerInputData;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PointerInputData {
        public boolean down;
        public long positionOnScreen;
        public long uptime;
    }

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
    public final InternalPointerEvent produce(PointerInputEvent pointerInputEvent, AndroidComposeView androidComposeView) {
        int i;
        long jM631screenToLocalMKHz9U;
        long j;
        boolean z;
        LongSparseArray longSparseArray = this.previousPointerInputData;
        LongSparseArray longSparseArray2 = new LongSparseArray(((ArrayList) pointerInputEvent.pointers).size());
        ArrayList arrayList = (ArrayList) pointerInputEvent.pointers;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            PointerInputEventData pointerInputEventData = (PointerInputEventData) arrayList.get(i2);
            long j2 = pointerInputEventData.id;
            long j3 = pointerInputEventData.uptime;
            PointerInputData pointerInputData = (PointerInputData) longSparseArray.get(j2);
            if (pointerInputData == null) {
                i = i2;
                j = j3;
                jM631screenToLocalMKHz9U = pointerInputEventData.position;
                z = false;
            } else {
                long j4 = pointerInputData.uptime;
                boolean z2 = pointerInputData.down;
                i = i2;
                jM631screenToLocalMKHz9U = androidComposeView.m631screenToLocalMKHz9U(pointerInputData.positionOnScreen);
                j = j4;
                z = z2;
            }
            long j5 = pointerInputEventData.id;
            ArrayList arrayList2 = arrayList;
            int i3 = size;
            longSparseArray2.put(j5, new PointerInputChange(j5, pointerInputEventData.uptime, pointerInputEventData.position, pointerInputEventData.down, pointerInputEventData.pressure, j, jM631screenToLocalMKHz9U, z, pointerInputEventData.type, pointerInputEventData.historical, pointerInputEventData.scrollDelta, pointerInputEventData.originalEventPosition));
            boolean z3 = pointerInputEventData.down;
            if (z3) {
                long j6 = pointerInputEventData.positionOnScreen;
                PointerInputData pointerInputData2 = new PointerInputData();
                pointerInputData2.uptime = j3;
                pointerInputData2.positionOnScreen = j6;
                pointerInputData2.down = z3;
                VarHandle.storeStoreFence();
                longSparseArray.put(j2, pointerInputData2);
            } else {
                longSparseArray.remove(j2);
            }
            i2 = i + 1;
            arrayList = arrayList2;
            size = i3;
        }
        InternalPointerEvent internalPointerEvent = new InternalPointerEvent();
        internalPointerEvent.changes = longSparseArray2;
        internalPointerEvent.pointerInputEvent = pointerInputEvent;
        VarHandle.storeStoreFence();
        return internalPointerEvent;
    }
}
