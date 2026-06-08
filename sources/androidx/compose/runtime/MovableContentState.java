package androidx.compose.runtime;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectList;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.collection.ExtensionsKt$sortBy$$inlined$sortBy$1;
import com.android.systemui.compose.EnableCommand$enableCompositionTracing$1;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MovableContentState {
    public SlotTable slotTable;

    public static final void extractNestedStates$lambda$4$closeToGroupContaining(SlotWriter slotWriter, int i) {
        while (slotWriter.parent >= 0 && slotWriter.currentGroupEnd <= i) {
            slotWriter.skipToGroupEnd();
            slotWriter.endGroup();
        }
    }

    public final MutableScatterMap extractNestedStates$runtime(Applier applier, ObjectList objectList) {
        int i;
        SlotTable slotTable = this.slotTable;
        Object[] objArr = objectList.content;
        int i2 = objectList._size;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            if (slotTable.ownsAnchor(((MovableContentStateReference) objArr[i3]).anchor)) {
                i3++;
            } else {
                MutableObjectList mutableObjectList = new MutableObjectList();
                Object[] objArr2 = objectList.content;
                int i4 = objectList._size;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object obj = objArr2[i5];
                    if (slotTable.ownsAnchor(((MovableContentStateReference) obj).anchor)) {
                        mutableObjectList.add(obj);
                    }
                }
                objectList = mutableObjectList;
            }
        }
        MovableContentState$$ExternalSyntheticLambda0 movableContentState$$ExternalSyntheticLambda0 = new MovableContentState$$ExternalSyntheticLambda0();
        movableContentState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (objectList._size > 1) {
            Comparable comparable = (Comparable) movableContentState$$ExternalSyntheticLambda0.invoke(objectList.get(0));
            int i6 = objectList._size;
            int i7 = 1;
            while (true) {
                if (i7 >= i6) {
                    break;
                }
                Comparable comparable2 = (Comparable) movableContentState$$ExternalSyntheticLambda0.invoke(objectList.get(i7));
                if (comparable.compareTo(comparable2) > 0) {
                    MutableObjectList mutableObjectList2 = new MutableObjectList(objectList._size);
                    Object[] objArr3 = objectList.content;
                    int i8 = objectList._size;
                    for (int i9 = 0; i9 < i8; i9++) {
                        mutableObjectList2.add(objArr3[i9]);
                    }
                    MutableObjectList.ObjectListMutableList objectListMutableList = mutableObjectList2.list;
                    if (objectListMutableList == null) {
                        objectListMutableList = new MutableObjectList.ObjectListMutableList();
                        objectListMutableList.objectList = mutableObjectList2;
                        VarHandle.storeStoreFence();
                        mutableObjectList2.list = objectListMutableList;
                    }
                    if (objectListMutableList.objectList._size > 1) {
                        ExtensionsKt$sortBy$$inlined$sortBy$1 extensionsKt$sortBy$$inlined$sortBy$1 = new ExtensionsKt$sortBy$$inlined$sortBy$1();
                        extensionsKt$sortBy$$inlined$sortBy$1.$selector = movableContentState$$ExternalSyntheticLambda0;
                        VarHandle.storeStoreFence();
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(objectListMutableList, extensionsKt$sortBy$$inlined$sortBy$1);
                    }
                    objectList = mutableObjectList2;
                } else {
                    i7++;
                    comparable = comparable2;
                }
            }
        }
        if (objectList.isEmpty()) {
            return ScatterMapKt.EmptyScatterMap;
        }
        long[] jArr = ScatterMapKt.EmptyGroup;
        MutableScatterMap mutableScatterMap = new MutableScatterMap();
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        try {
            Object[] objArr4 = objectList.content;
            int i10 = objectList._size;
            for (int i11 = 0; i11 < i10; i11++) {
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) objArr4[i11];
                int iAnchorIndex = slotWriterOpenWriter.anchorIndex(movableContentStateReference.anchor);
                int iParent = slotWriterOpenWriter.parent(iAnchorIndex, slotWriterOpenWriter.groups);
                extractNestedStates$lambda$4$closeToGroupContaining(slotWriterOpenWriter, iParent);
                extractNestedStates$lambda$4$closeToGroupContaining(slotWriterOpenWriter, iParent);
                while (true) {
                    i = slotWriterOpenWriter.currentGroup;
                    if (i == iParent || i == slotWriterOpenWriter.currentGroupEnd) {
                        break;
                    }
                    EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
                    if (iParent < slotWriterOpenWriter.groupSize(i) + i) {
                        slotWriterOpenWriter.startGroup();
                    } else {
                        slotWriterOpenWriter.skipGroup();
                    }
                }
                if (i != iParent) {
                    ComposerKt.composeImmediateRuntimeError("Unexpected slot table structure");
                }
                slotWriterOpenWriter.startGroup();
                slotWriterOpenWriter.advanceBy(iAnchorIndex - slotWriterOpenWriter.currentGroup);
                mutableScatterMap.set(movableContentStateReference, ComposerKt.extractMovableContentAtCurrent(movableContentStateReference.composition, movableContentStateReference, slotWriterOpenWriter, applier));
            }
            extractNestedStates$lambda$4$closeToGroupContaining(slotWriterOpenWriter, Integer.MAX_VALUE);
            slotWriterOpenWriter.close(true);
            return mutableScatterMap;
        } catch (Throwable th) {
            slotWriterOpenWriter.close(false);
            throw th;
        }
    }
}
