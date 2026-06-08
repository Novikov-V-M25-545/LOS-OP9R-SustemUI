package androidx.compose.runtime;

import android.os.Trace;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import com.android.systemui.compose.EnableCommand$enableCompositionTracing$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ComposerKt {
    public static EnableCommand$enableCompositionTracing$1 compositionTracer;
    public static final OpaqueKey invocation = new OpaqueKey("provider");
    public static final OpaqueKey provider = new OpaqueKey("provider");
    public static final OpaqueKey compositionLocalMap = new OpaqueKey("compositionLocalMap");
    public static final OpaqueKey providerMaps = new OpaqueKey("providers");
    public static final OpaqueKey reference = new OpaqueKey("reference");
    public static final ComposerKt$$ExternalSyntheticLambda0 InvalidationLocationAscending = new ComposerKt$$ExternalSyntheticLambda0();

    public static final void access$removeRange(List list, int i, int i2) {
        int iFindLocation = findLocation(i, list);
        if (iFindLocation < 0) {
            iFindLocation = -(iFindLocation + 1);
        }
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (iFindLocation >= arrayList.size() || ((Invalidation) arrayList.get(iFindLocation)).location >= i2) {
                return;
            }
        }
    }

    public static final void collectNodesFrom$lambda$8$collectFromGroup(SlotReader slotReader, List list, int i) {
        boolean zIsNode = slotReader.isNode(i);
        int[] iArr = slotReader.groups;
        if (zIsNode) {
            list.add(slotReader.node(i));
            return;
        }
        int iAccess$groupSize = SlotTableKt.access$groupSize(i, iArr) + i;
        for (int i2 = i + 1; i2 < iAccess$groupSize; i2 += iArr[(i2 * 5) + 3]) {
            collectNodesFrom$lambda$8$collectFromGroup(slotReader, list, i2);
        }
    }

    public static final void composeImmediateRuntimeError(String str) {
        throw new ComposeRuntimeError(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void composeRuntimeError(String str) {
        throw new ComposeRuntimeError(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final MovableContentState extractMovableContentAtCurrent(CompositionImpl compositionImpl, MovableContentStateReference movableContentStateReference, SlotWriter slotWriter, Applier applier) {
        SlotTable slotTable = new SlotTable();
        if (slotWriter.sourceInformationMap != null) {
            slotTable.collectSourceInformation();
        }
        if (slotWriter.calledByMap != null) {
            slotTable.calledByMap = new MutableIntObjectMap((Object) null);
        }
        int i = slotWriter.currentGroup;
        if (applier != null && slotWriter.nodeCount(i) > 0) {
            int iParent = slotWriter.parent;
            while (iParent > 0 && !slotWriter.isNode(iParent)) {
                iParent = slotWriter.parent(iParent, slotWriter.groups);
            }
            if (iParent >= 0 && slotWriter.isNode(iParent)) {
                Object objNode = slotWriter.node(iParent);
                int i2 = iParent + 1;
                int iGroupSize = slotWriter.groupSize(iParent) + iParent;
                int iNodeCount = 0;
                while (i2 < iGroupSize) {
                    int iGroupSize2 = slotWriter.groupSize(i2) + i2;
                    if (iGroupSize2 > i) {
                        break;
                    }
                    iNodeCount += slotWriter.isNode(i2) ? 1 : slotWriter.nodeCount(i2);
                    i2 = iGroupSize2;
                }
                int iNodeCount2 = slotWriter.isNode(i) ? 1 : slotWriter.nodeCount(i);
                applier.down(objNode);
                applier.remove(iNodeCount, iNodeCount2);
                applier.up();
            }
        }
        SlotWriter slotWriterOpenWriter = slotTable.openWriter();
        try {
            slotWriterOpenWriter.beginInsert();
            slotWriterOpenWriter.startGroup(126665345, movableContentStateReference.content, false, Composer.Companion.getEmpty());
            SlotWriter.markGroup$default(slotWriterOpenWriter);
            slotWriterOpenWriter.update(movableContentStateReference.parameter);
            List listMoveTo = slotWriter.moveTo(movableContentStateReference.anchor, slotWriterOpenWriter);
            slotWriterOpenWriter.skipGroup();
            slotWriterOpenWriter.endGroup();
            slotWriterOpenWriter.endInsert();
            slotWriterOpenWriter.close(true);
            MovableContentState movableContentState = new MovableContentState();
            movableContentState.slotTable = slotTable;
            VarHandle.storeStoreFence();
            if (!listMoveTo.isEmpty()) {
                int size = listMoveTo.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Anchor anchor = (Anchor) listMoveTo.get(i3);
                    if (slotTable.ownsAnchor(anchor)) {
                        int iAnchorIndex = slotTable.anchorIndex(anchor);
                        int iAccess$slotAnchor = SlotTableKt.access$slotAnchor(iAnchorIndex, slotTable.groups);
                        int i4 = iAnchorIndex + 1;
                        if (((i4 < slotTable.groupsSize ? slotTable.groups[(i4 * 5) + 4] : slotTable.slots.length) - iAccess$slotAnchor > 0 ? slotTable.slots[iAccess$slotAnchor] : Composer.Companion.getEmpty()) instanceof RecomposeScopeImpl) {
                            ComposerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1 composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1 = new ComposerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1();
                            composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1.$composition = compositionImpl;
                            composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1.$reference = movableContentStateReference;
                            VarHandle.storeStoreFence();
                            slotWriterOpenWriter = slotTable.openWriter();
                            try {
                                RecomposeScopeImpl.Companion.adoptAnchoredScopes$runtime(slotWriterOpenWriter, listMoveTo, composerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1);
                                slotWriterOpenWriter.close(true);
                                return movableContentState;
                            } finally {
                            }
                        }
                    }
                }
            }
            return movableContentState;
        } finally {
        }
    }

    public static final int findLocation(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iCompare = Intrinsics.compare(((Invalidation) list.get(i3)).location, i);
            if (iCompare < 0) {
                i2 = i3 + 1;
            } else {
                if (iCompare <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final Object getKey(Object obj, Object obj2, Object obj3) {
        JoinedKey joinedKey = obj instanceof JoinedKey ? (JoinedKey) obj : null;
        if (joinedKey == null) {
            return null;
        }
        Object obj4 = joinedKey.right;
        Object obj5 = joinedKey.left;
        if (obj5.equals(obj2) && Intrinsics.areEqual(obj4, obj3)) {
            return obj;
        }
        Object key = getKey(obj5, obj2, obj3);
        return key == null ? getKey(obj4, obj2, obj3) : key;
    }

    public static final boolean isTraceInProgress() {
        return compositionTracer != null && Trace.isEnabled();
    }

    public static final void removeCurrentGroup(SlotWriter slotWriter, RememberEventDispatcher rememberEventDispatcher) {
        int i = slotWriter.currentGroup;
        ComposerKt$$ExternalSyntheticLambda1 composerKt$$ExternalSyntheticLambda1 = new ComposerKt$$ExternalSyntheticLambda1();
        composerKt$$ExternalSyntheticLambda1.f$0 = rememberEventDispatcher;
        VarHandle.storeStoreFence();
        slotWriter.forAllDataInRememberOrder(i, composerKt$$ExternalSyntheticLambda1);
        slotWriter.removeGroup();
    }

    public static final void removeData(SlotWriter slotWriter, int i, Object obj) {
        int iDataIndexToDataAddress = slotWriter.dataIndexToDataAddress(i);
        Object[] objArr = slotWriter.slots;
        Object obj2 = objArr[iDataIndexToDataAddress];
        objArr[iDataIndexToDataAddress] = Composer.Companion.getEmpty();
        if (obj == obj2) {
            return;
        }
        composeImmediateRuntimeError("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }

    public static final void traceEventEnd() {
        if (compositionTracer != null) {
            Trace.traceEnd(4096L);
        }
    }

    public static final void traceEventStart(String str) {
        if (compositionTracer != null) {
            Trace.traceBegin(4096L, str);
        }
    }
}
