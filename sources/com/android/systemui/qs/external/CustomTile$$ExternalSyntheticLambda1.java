package com.android.systemui.qs.external;

import android.service.quicksettings.Tile;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomTile$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ CustomTile f$0;
    public /* synthetic */ Tile f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CustomTile customTile = this.f$0;
        Tile tile = this.f$1;
        customTile.applyTileState(tile, true);
        if (customTile.mServiceManager.mStateManager.isActiveTile()) {
            CustomTileStatePersisterImpl customTileStatePersisterImpl = customTile.mCustomTileStatePersister;
            TileServiceKey tileServiceKey = customTile.mKey;
            customTileStatePersisterImpl.getClass();
            customTileStatePersisterImpl.sharedPreferences.edit().putString(tileServiceKey.string, CustomTileStatePersisterKt.writeToString(tile)).apply();
        }
    }
}
