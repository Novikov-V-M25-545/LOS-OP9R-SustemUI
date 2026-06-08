package com.android.systemui.qs.panels.data.repository;

import android.R;
import android.content.res.Resources;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StockTilesRepository {
    public final boolean shouldRemoveRbcTile;
    public final List stockTiles;

    public StockTilesRepository(Resources resources) {
        this.shouldRemoveRbcTile = resources.getBoolean(R.bool.config_forceSystemPackagesQueryable);
        List listSplit$default = StringsKt.split$default(resources.getString(com.android.wm.shell.R.string.quick_settings_tiles_stock), new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            String str = (String) obj;
            if (!this.shouldRemoveRbcTile || !str.equals("reduce_brightness")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(TileSpec.Companion.create((String) obj2));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (!(((TileSpec) obj3) instanceof TileSpec.Invalid)) {
                arrayList3.add(obj3);
            }
        }
        this.stockTiles = arrayList3;
    }
}
