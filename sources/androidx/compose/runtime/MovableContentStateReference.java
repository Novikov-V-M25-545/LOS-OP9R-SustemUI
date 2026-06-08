package androidx.compose.runtime;

import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MovableContentStateReference {
    public final Anchor anchor;
    public final CompositionImpl composition;
    public final MovableContent content;
    public List invalidations;
    public final PersistentCompositionLocalHashMap locals;
    public final List nestedReferences;
    public final Object parameter;
    public final SlotTable slotTable;

    public MovableContentStateReference(MovableContent movableContent, Object obj, CompositionImpl compositionImpl, SlotTable slotTable, Anchor anchor, List list, PersistentCompositionLocalHashMap persistentCompositionLocalHashMap, List list2) {
        this.content = movableContent;
        this.parameter = obj;
        this.composition = compositionImpl;
        this.slotTable = slotTable;
        this.anchor = anchor;
        this.invalidations = list;
        this.locals = persistentCompositionLocalHashMap;
        this.nestedReferences = list2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void transferPendingInvalidations$runtime() {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.MovableContentStateReference.transferPendingInvalidations$runtime():void");
    }
}
