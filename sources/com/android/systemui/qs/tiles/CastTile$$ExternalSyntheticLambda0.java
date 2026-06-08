package com.android.systemui.qs.tiles;

import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ CastTile f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CastTile castTile = this.f$0;
        DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) obj;
        castTile.getClass();
        boolean z = (defaultConnectionModel.wifi.isDefault || defaultConnectionModel.ethernet.isDefault) && !defaultConnectionModel.mobile.isDefault;
        if (z != castTile.mCastTransportAllowed) {
            castTile.mCastTransportAllowed = z;
            if (castTile.mHotspotEnabled) {
                return;
            }
            castTile.refreshState(null);
        }
    }
}
