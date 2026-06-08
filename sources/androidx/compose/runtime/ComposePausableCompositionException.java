package androidx.compose.runtime;

import androidx.collection.IntList;
import androidx.collection.MutableObjectList;
import androidx.collection.ObjectList;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ComposePausableCompositionException extends Exception {
    private final ObjectList instances;
    private final int lastOperation;
    private final IntList operations;
    private final ObjectList reused;

    public ComposePausableCompositionException(ObjectList objectList, MutableObjectList mutableObjectList, IntList intList, int i, Throwable th) {
        super(th);
        this.instances = objectList;
        this.reused = mutableObjectList;
        this.operations = intList;
        this.lastOperation = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return StringsKt__IndentKt.trimMargin$default("\n            |Exception while applying pausable composition. Last 10 operations:\n            |" + CollectionsKt.joinToString$default(CollectionsKt.takeLast(10, SequencesKt.toList(SequencesKt__SequenceBuilderKt.sequence(new ComposePausableCompositionException$operationsSequence$1(this, null)))), "\n", null, null, null, 62) + "\n            ");
    }
}
