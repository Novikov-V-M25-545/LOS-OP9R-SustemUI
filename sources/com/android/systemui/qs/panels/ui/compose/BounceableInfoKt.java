package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BounceableInfoKt {
    public static final BounceableInfo bounceableInfo(List list, SizedTile sizedTile, int i, int i2, int i3, boolean z, boolean z2) {
        boolean z3 = i2 == i3 - sizedTile.getWidth();
        BounceableTileViewModel bounceableTileViewModel = (BounceableTileViewModel) CollectionsKt.getOrNull(i - 1, list);
        BounceableTileViewModel bounceableTileViewModel2 = null;
        if (bounceableTileViewModel == null || z) {
            bounceableTileViewModel = null;
        }
        BounceableTileViewModel bounceableTileViewModel3 = (BounceableTileViewModel) CollectionsKt.getOrNull(i + 1, list);
        if (bounceableTileViewModel3 != null && !z2) {
            bounceableTileViewModel2 = bounceableTileViewModel3;
        }
        BounceableTileViewModel bounceableTileViewModel4 = (BounceableTileViewModel) list.get(i);
        BounceableInfo bounceableInfo = new BounceableInfo();
        bounceableInfo.bounceable = bounceableTileViewModel4;
        bounceableInfo.previousTile = bounceableTileViewModel;
        bounceableInfo.nextTile = bounceableTileViewModel2;
        bounceableInfo.bounceEnd = true ^ z3;
        VarHandle.storeStoreFence();
        return bounceableInfo;
    }
}
