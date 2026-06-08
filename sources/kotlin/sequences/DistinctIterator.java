package kotlin.sequences;

import androidx.compose.runtime.saveable.SaverKt$$ExternalSyntheticLambda1;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DistinctIterator extends AbstractIterator {
    public SaverKt$$ExternalSyntheticLambda1 keySelector;
    public HashSet observed;
    public Iterator source;

    @Override // kotlin.collections.AbstractIterator
    public final void computeNext() {
        while (this.source.hasNext()) {
            Object next = this.source.next();
            if (this.observed.add(next)) {
                this.nextValue = next;
                this.state = 1;
                return;
            }
        }
        this.state = 2;
    }
}
