package androidx.compose.runtime;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SourceInformationGroupIterator implements Iterator, KMappedMarker {
    public final GroupSourceInformation group;
    public int index;
    public final int parent;
    public final SlotTable table;
    public final int version;

    public SourceInformationGroupIterator(SlotTable slotTable, int i, GroupSourceInformation groupSourceInformation, SourceInformationGroupPath sourceInformationGroupPath) {
        this.table = slotTable;
        this.parent = i;
        this.group = groupSourceInformation;
        this.version = slotTable.version;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ArrayList arrayList = this.group.groups;
        return arrayList != null && this.index < arrayList.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        ArrayList arrayList = this.group.groups;
        if (arrayList != null) {
            int i = this.index;
            this.index = i + 1;
            obj = arrayList.get(i);
        } else {
            obj = null;
        }
        if (obj instanceof Anchor) {
            return new SlotTableGroup(this.table, ((Anchor) obj).location, this.version);
        }
        if (!(obj instanceof GroupSourceInformation)) {
            ComposerKt.composeRuntimeError("Unexpected group information structure");
            throw new KotlinNothingValueException();
        }
        SlotTable slotTable = this.table;
        int i2 = this.parent;
        RelativeGroupPath relativeGroupPath = new RelativeGroupPath();
        SourceInformationSlotTableGroup sourceInformationSlotTableGroup = new SourceInformationSlotTableGroup();
        sourceInformationSlotTableGroup.table = slotTable;
        sourceInformationSlotTableGroup.parent = i2;
        sourceInformationSlotTableGroup.sourceInformation = (GroupSourceInformation) obj;
        sourceInformationSlotTableGroup.identityPath = relativeGroupPath;
        VarHandle.storeStoreFence();
        return sourceInformationSlotTableGroup;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
