package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.qs.pipeline.data.model.AllowedTiles;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HsuTilesRepository {
    public final AllowedTiles allowedTiles;

    public HsuTilesRepository(Resources resources) {
        AllowedTiles allowedTiles;
        String[] stringArray = resources.getStringArray(R.array.hsu_allow_list_qs_tiles);
        if (stringArray.length != 0) {
            ArrayList arrayList = new ArrayList(stringArray.length);
            for (String str : stringArray) {
                str.getClass();
                arrayList.add(TileSpec.Companion.create(str));
            }
            AllowedTiles.SpecificTiles specificTiles = new AllowedTiles.SpecificTiles();
            specificTiles.tiles = arrayList;
            VarHandle.storeStoreFence();
            allowedTiles = specificTiles;
        } else {
            allowedTiles = AllowedTiles.AllTiles.INSTANCE;
        }
        this.allowedTiles = allowedTiles;
    }
}
