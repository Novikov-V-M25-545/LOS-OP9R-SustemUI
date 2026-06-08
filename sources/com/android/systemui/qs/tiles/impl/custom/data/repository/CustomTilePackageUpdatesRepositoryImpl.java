package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.content.IntentFilter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTilePackageUpdatesRepositoryImpl implements CustomTilePackageUpdatesRepository {
    public static final IntentFilter INTENT_FILTER = null;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addDataScheme("package");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
    }
}
