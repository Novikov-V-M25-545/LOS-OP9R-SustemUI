package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionData;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SourceInformationSlotTableGroup implements CompositionData, Iterable, KMappedMarker {
    public RelativeGroupPath identityPath;
    public int parent;
    public GroupSourceInformation sourceInformation;
    public SlotTable table;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new SourceInformationGroupIterator(this.table, this.parent, this.sourceInformation, this.identityPath);
    }
}
