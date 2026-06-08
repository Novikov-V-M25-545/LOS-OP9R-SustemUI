package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.tileimpl.QSTileImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideBinaryOrLevelOldFlashlightTileFactory implements Provider {
    public static QSTileImpl provideBinaryOrLevelOldFlashlightTile(Provider provider) {
        QSTileImpl qSTileImpl = (QSTileImpl) provider.get();
        qSTileImpl.getClass();
        return qSTileImpl;
    }
}
