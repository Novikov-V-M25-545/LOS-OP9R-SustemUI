package androidx.compose.runtime;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.runtime.tooling.CompositionData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SlotTable implements CompositionData, Iterable, KMappedMarker {
    public MutableIntObjectMap calledByMap;
    public int groupsSize;
    public int readers;
    public int slotsSize;
    public HashMap sourceInformationMap;
    public int version;
    public boolean writer;
    public int[] groups = new int[0];
    public Object[] slots = new Object[0];
    public final Object lock = new Object();
    public ArrayList anchors = new ArrayList();

    public final int anchorIndex(Anchor anchor) {
        if (this.writer) {
            ComposerKt.composeImmediateRuntimeError("Use active SlotWriter to determine anchor location instead");
        }
        if (!anchor.getValid()) {
            PreconditionsKt.throwIllegalArgumentException("Anchor refers to a group that was removed");
        }
        return anchor.location;
    }

    public final void collectSourceInformation() {
        this.sourceInformationMap = new HashMap();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new GroupIterator(this, 0, this.groupsSize);
    }

    public final SlotReader openReader() {
        if (this.writer) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.readers++;
        SlotReader slotReader = new SlotReader();
        slotReader.table = this;
        slotReader.groups = this.groups;
        int i = this.groupsSize;
        slotReader.groupsSize = i;
        slotReader.slots = this.slots;
        slotReader.slotsSize = this.slotsSize;
        slotReader.currentEnd = i;
        slotReader.parent = -1;
        slotReader.currentSlotStack = new IntStack();
        VarHandle.storeStoreFence();
        return slotReader;
    }

    public final SlotWriter openWriter() {
        if (this.writer) {
            ComposerKt.composeImmediateRuntimeError("Cannot start a writer when another writer is pending");
        }
        if (this.readers > 0) {
            ComposerKt.composeImmediateRuntimeError("Cannot start a writer when a reader is pending");
        }
        this.writer = true;
        this.version++;
        SlotWriter slotWriter = new SlotWriter();
        slotWriter.table = this;
        int[] iArr = this.groups;
        slotWriter.groups = iArr;
        Object[] objArr = this.slots;
        slotWriter.slots = objArr;
        slotWriter.anchors = this.anchors;
        slotWriter.sourceInformationMap = this.sourceInformationMap;
        slotWriter.calledByMap = this.calledByMap;
        int i = this.groupsSize;
        slotWriter.groupGapStart = i;
        slotWriter.groupGapLen = (iArr.length / 5) - i;
        int i2 = this.slotsSize;
        slotWriter.slotsGapStart = i2;
        slotWriter.slotsGapLen = objArr.length - i2;
        slotWriter.slotsGapOwner = i;
        slotWriter.startStack = new IntStack();
        slotWriter.endStack = new IntStack();
        slotWriter.nodeCountStack = new IntStack();
        slotWriter.currentGroupEnd = i;
        slotWriter.parent = -1;
        VarHandle.storeStoreFence();
        return slotWriter;
    }

    public final boolean ownsAnchor(Anchor anchor) {
        int iSearch;
        return anchor.getValid() && (iSearch = SlotTableKt.search(this.anchors, anchor.location, this.groupsSize)) >= 0 && Intrinsics.areEqual(this.anchors.get(iSearch), anchor);
    }

    public final GroupSourceInformation sourceInformationOf(int i) {
        int i2;
        ArrayList arrayList;
        int iSearch;
        HashMap map = this.sourceInformationMap;
        if (map != null) {
            if (this.writer) {
                ComposerKt.composeImmediateRuntimeError("use active SlotWriter to crate an anchor for location instead");
            }
            Anchor anchor = (i < 0 || i >= (i2 = this.groupsSize) || (iSearch = SlotTableKt.search((arrayList = this.anchors), i, i2)) < 0) ? null : (Anchor) arrayList.get(iSearch);
            if (anchor != null) {
                return (GroupSourceInformation) map.get(anchor);
            }
        }
        return null;
    }
}
