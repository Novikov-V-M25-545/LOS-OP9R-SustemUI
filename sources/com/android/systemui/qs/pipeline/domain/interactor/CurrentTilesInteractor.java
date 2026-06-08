package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.Dumpable;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface CurrentTilesInteractor extends Dumpable {
    default List getCurrentQSTiles() {
        Iterable iterable = (Iterable) ((CurrentTilesInteractorImpl) this).currentTiles.$$delegate_0.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileModel) it.next()).tile);
        }
        return arrayList;
    }

    default List getCurrentTilesSpecs() {
        Iterable iterable = (Iterable) ((CurrentTilesInteractorImpl) this).currentTiles.$$delegate_0.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileModel) it.next()).spec);
        }
        return arrayList;
    }
}
