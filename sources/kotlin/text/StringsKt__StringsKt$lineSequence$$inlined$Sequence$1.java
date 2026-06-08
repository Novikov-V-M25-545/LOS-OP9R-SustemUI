package kotlin.text;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StringsKt__StringsKt$lineSequence$$inlined$Sequence$1 implements Sequence {
    public /* synthetic */ CharSequence $this_lineSequence$inlined;

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        CharSequence charSequence = this.$this_lineSequence$inlined;
        LinesIterator linesIterator = new LinesIterator();
        linesIterator.string = charSequence;
        VarHandle.storeStoreFence();
        return linesIterator;
    }
}
