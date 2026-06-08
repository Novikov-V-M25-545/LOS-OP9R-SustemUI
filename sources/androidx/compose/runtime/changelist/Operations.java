package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Operations extends OperationsDebugStringFormattable {
    public int intArgsSize;
    public int objectArgsSize;
    public int opCodesSize;
    public Operation[] opCodes = new Operation[16];
    public int[] intArgs = new int[16];
    public Object[] objectArgs = new Object[16];

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OpIterator {
        public int intIdx;
        public int objIdx;
        public int opIdx;
        public /* synthetic */ Operations this$0;

        public final int getInt(int i) {
            return this.this$0.intArgs[this.intIdx + i];
        }

        /* JADX INFO: renamed from: getObject-31yXWZQ, reason: not valid java name */
        public final Object m328getObject31yXWZQ(int i) {
            return this.this$0.objectArgs[this.objIdx + i];
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class WriteScope {
        /* JADX INFO: renamed from: setObject-DKhxnng, reason: not valid java name */
        public static final void m329setObjectDKhxnng(Operations operations, int i, Object obj) {
            operations.objectArgs[(operations.objectArgsSize - operations.opCodes[operations.opCodesSize - 1].objects) + i] = obj;
        }

        /* JADX INFO: renamed from: setObjects-4uCC6AY, reason: not valid java name */
        public static final void m330setObjects4uCC6AY(Operations operations, int i, Object obj, int i2, Object obj2) {
            int i3 = operations.objectArgsSize - operations.opCodes[operations.opCodesSize - 1].objects;
            Object[] objArr = operations.objectArgs;
            objArr[i + i3] = obj;
            objArr[i3 + i2] = obj2;
        }

        /* JADX INFO: renamed from: setObjects-t7hvbck, reason: not valid java name */
        public static final void m331setObjectst7hvbck(Operations operations, Object obj, Object obj2, Object obj3) {
            int i = operations.objectArgsSize - operations.opCodes[operations.opCodesSize - 1].objects;
            Object[] objArr = operations.objectArgs;
            objArr[i] = obj;
            objArr[i + 1] = obj2;
            objArr[i + 2] = obj3;
        }
    }

    public final void clear() {
        this.opCodesSize = 0;
        this.intArgsSize = 0;
        Arrays.fill(this.objectArgs, 0, this.objectArgsSize, (Object) null);
        this.objectArgsSize = 0;
    }

    public final void executeAndFlushAllPendingOperations(Applier applier, SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher, OperationErrorContext operationErrorContext) throws IllegalAccessException, InvocationTargetException {
        if (isNotEmpty()) {
            OpIterator opIterator = new OpIterator();
            opIterator.this$0 = this;
            VarHandle.storeStoreFence();
            while (true) {
                Operation operation = opIterator.this$0.opCodes[opIterator.opIdx];
                Anchor groupAnchor = operation.getGroupAnchor(opIterator);
                Applier applier2 = applier;
                SlotWriter slotWriter2 = slotWriter;
                RememberEventDispatcher rememberEventDispatcher2 = rememberEventDispatcher;
                OperationErrorContext operationErrorContext2 = operationErrorContext;
                try {
                    operation.execute(opIterator, applier2, slotWriter2, rememberEventDispatcher2, operationErrorContext2);
                    int i = opIterator.opIdx;
                    Operations operations = opIterator.this$0;
                    int i2 = operations.opCodesSize;
                    if (i < i2) {
                        Operation operation2 = operations.opCodes[i];
                        opIterator.intIdx += operation2.ints;
                        opIterator.objIdx += operation2.objects;
                        int i3 = i + 1;
                        opIterator.opIdx = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        applier = applier2;
                        slotWriter = slotWriter2;
                        rememberEventDispatcher = rememberEventDispatcher2;
                        operationErrorContext = operationErrorContext2;
                    } else {
                        break;
                    }
                } finally {
                }
            }
        }
        clear();
    }

    public final boolean isEmpty() {
        return this.opCodesSize == 0;
    }

    public final boolean isNotEmpty() {
        return this.opCodesSize != 0;
    }

    public final void pushOp(Operation operation) {
        int i = this.opCodesSize;
        Operation[] operationArr = this.opCodes;
        int length = operationArr.length;
        int i2 = LineageHardwareManager.FEATURE_VIBRATOR;
        if (i == length) {
            Operation[] operationArr2 = new Operation[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(operationArr, 0, operationArr2, 0, i);
            this.opCodes = operationArr2;
        }
        int i3 = this.intArgsSize;
        int i4 = operation.ints;
        int i5 = operation.objects;
        int i6 = i3 + i4;
        int[] iArr = this.intArgs;
        int length2 = iArr.length;
        if (i6 > length2) {
            int i7 = (length2 > 1024 ? 1024 : length2) + length2;
            if (i7 >= i6) {
                i6 = i7;
            }
            int[] iArr2 = new int[i6];
            ArraysKt.copyInto(0, 0, length2, iArr, iArr2);
            this.intArgs = iArr2;
        }
        int i8 = this.objectArgsSize + i5;
        Object[] objArr = this.objectArgs;
        int length3 = objArr.length;
        if (i8 > length3) {
            if (length3 <= 1024) {
                i2 = length3;
            }
            int i9 = i2 + length3;
            if (i9 >= i8) {
                i8 = i9;
            }
            Object[] objArr2 = new Object[i8];
            System.arraycopy(objArr, 0, objArr2, 0, length3);
            this.objectArgs = objArr2;
        }
        Operation[] operationArr3 = this.opCodes;
        int i10 = this.opCodesSize;
        this.opCodesSize = i10 + 1;
        operationArr3[i10] = operation;
        this.intArgsSize += operation.ints;
        this.objectArgsSize += i5;
    }
}
