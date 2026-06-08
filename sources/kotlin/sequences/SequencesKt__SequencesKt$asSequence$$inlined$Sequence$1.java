package kotlin.sequences;

import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 implements Sequence {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_asSequence$inlined;

    public /* synthetic */ SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case 0:
                return (Iterator) this.$this_asSequence$inlined;
            default:
                Object obj = this.$this_asSequence$inlined;
                SequencesKt__SequencesKt$sequenceOf$1$1 sequencesKt__SequencesKt$sequenceOf$1$1 = new SequencesKt__SequencesKt$sequenceOf$1$1();
                sequencesKt__SequencesKt$sequenceOf$1$1.$element = obj;
                sequencesKt__SequencesKt$sequenceOf$1$1._hasNext = true;
                VarHandle.storeStoreFence();
                return sequencesKt__SequencesKt$sequenceOf$1$1;
        }
    }
}
