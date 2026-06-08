package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.IntStack;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposerChangeListWriter {
    public ChangeList changeList;
    public ComposerImpl composer;
    public boolean implicitRootStart;
    public int moveCount;
    public int moveFrom;
    public int moveTo;
    public ArrayList pendingDownNodes;
    public int pendingUps;
    public int removeFrom;
    public boolean startedGroup;
    public IntStack startedGroups;
    public int writersReaderDelta;

    public final void moveUp() {
        realizeNodeMovementOperations();
        if (this.pendingDownNodes.isEmpty()) {
            this.pendingUps++;
        } else {
            this.pendingDownNodes.remove(r1.size() - 1);
        }
    }

    public final void pushPendingUpsAndDowns() {
        int i = this.pendingUps;
        if (i > 0) {
            Operations operations = this.changeList.operations;
            operations.pushOp(Operation.Ups.INSTANCE);
            operations.intArgs[operations.intArgsSize - operations.opCodes[operations.opCodesSize - 1].ints] = i;
            this.pendingUps = 0;
        }
        if (this.pendingDownNodes.isEmpty()) {
            return;
        }
        ChangeList changeList = this.changeList;
        ArrayList arrayList = this.pendingDownNodes;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        changeList.getClass();
        if (size != 0) {
            Operations operations2 = changeList.operations;
            operations2.pushOp(Operation.Downs.INSTANCE);
            Operations.WriteScope.m329setObjectDKhxnng(operations2, 0, objArr);
        }
        this.pendingDownNodes.clear();
    }

    public final void realizeNodeMovementOperations() {
        int i = this.moveCount;
        if (i > 0) {
            int i2 = this.removeFrom;
            if (i2 >= 0) {
                pushPendingUpsAndDowns();
                Operations operations = this.changeList.operations;
                operations.pushOp(Operation.RemoveNode.INSTANCE);
                int i3 = operations.intArgsSize - operations.opCodes[operations.opCodesSize - 1].ints;
                int[] iArr = operations.intArgs;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.removeFrom = -1;
            } else {
                int i4 = this.moveTo;
                int i5 = this.moveFrom;
                pushPendingUpsAndDowns();
                Operations operations2 = this.changeList.operations;
                operations2.pushOp(Operation.MoveNode.INSTANCE);
                int i6 = operations2.intArgsSize - operations2.opCodes[operations2.opCodesSize - 1].ints;
                int[] iArr2 = operations2.intArgs;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    public final void realizeOperationLocation(boolean z) {
        ComposerImpl composerImpl = this.composer;
        int i = z ? composerImpl.reader.parent : composerImpl.reader.currentGroup;
        int i2 = i - this.writersReaderDelta;
        if (i2 < 0) {
            ComposerKt.composeImmediateRuntimeError("Tried to seek backward");
        }
        if (i2 > 0) {
            Operations operations = this.changeList.operations;
            operations.pushOp(Operation.AdvanceSlotsBy.INSTANCE);
            operations.intArgs[operations.intArgsSize - operations.opCodes[operations.opCodesSize - 1].ints] = i2;
            this.writersReaderDelta = i;
        }
    }

    public final void recordSlotEditing() {
        int i;
        IntStack intStack = this.startedGroups;
        SlotReader slotReader = this.composer.reader;
        if (slotReader.groupsSize <= 0 || intStack.peekOr(-2) == (i = slotReader.parent)) {
            return;
        }
        if (!this.startedGroup && this.implicitRootStart) {
            realizeOperationLocation(false);
            this.changeList.operations.pushOp(Operation.EnsureRootGroupStarted.INSTANCE);
            this.startedGroup = true;
        }
        if (i > 0) {
            Anchor anchor = slotReader.anchor(i);
            intStack.push(i);
            realizeOperationLocation(false);
            Operations operations = this.changeList.operations;
            operations.pushOp(Operation.EnsureGroupStarted.INSTANCE);
            Operations.WriteScope.m329setObjectDKhxnng(operations, 0, anchor);
            this.startedGroup = true;
        }
    }

    public final void removeNode(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                ComposerKt.composeImmediateRuntimeError("Invalid remove index " + i);
            }
            if (this.removeFrom == i) {
                this.moveCount += i2;
                return;
            }
            realizeNodeMovementOperations();
            this.removeFrom = i;
            this.moveCount = i2;
        }
    }
}
