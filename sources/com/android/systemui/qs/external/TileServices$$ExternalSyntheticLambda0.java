package com.android.systemui.qs.external;

import android.os.IBinder;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileServices$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ StringBuilder f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        StringBuilder sb = this.f$0;
        CustomTileInterface customTileInterface = (CustomTileInterface) obj2;
        sb.append(((IBinder) obj).toString());
        sb.append(":");
        sb.append(customTileInterface.getComponent().flattenToShortString());
        sb.append(":");
        sb.append(customTileInterface.getUser());
        sb.append(",");
    }
}
