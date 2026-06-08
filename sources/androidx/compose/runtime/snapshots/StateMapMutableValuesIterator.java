package androidx.compose.runtime.snapshots;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateMapMutableValuesIterator extends StateMapMutableIterator implements Iterator, KMappedMarker {
    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = this.next;
        if (entry == null) {
            throw new IllegalStateException();
        }
        advance();
        return entry.getValue();
    }
}
