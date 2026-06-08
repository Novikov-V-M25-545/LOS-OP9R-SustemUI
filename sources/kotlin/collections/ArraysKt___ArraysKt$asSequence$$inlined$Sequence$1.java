package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIntIterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 implements Sequence {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_asSequence$inlined;

    public /* synthetic */ ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case 0:
                return ArrayIteratorKt.iterator((Object[]) this.$this_asSequence$inlined);
            default:
                int[] iArr = (int[]) this.$this_asSequence$inlined;
                ArrayIntIterator arrayIntIterator = new ArrayIntIterator();
                arrayIntIterator.array = iArr;
                VarHandle.storeStoreFence();
                return arrayIntIterator;
        }
    }
}
