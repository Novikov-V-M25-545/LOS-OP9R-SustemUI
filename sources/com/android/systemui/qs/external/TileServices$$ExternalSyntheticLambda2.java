package com.android.systemui.qs.external;

import android.content.ComponentName;
import android.util.Log;
import com.android.systemui.qs.external.TileServices;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileServices$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TileServices$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomTileInterface customTileInterface;
        switch (this.$r8$classId) {
            case 0:
                TileServices tileServices = (TileServices) this.f$0;
                String strConcat = (String) this.f$1;
                StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) tileServices.mStatusBarIconController;
                statusBarIconControllerImpl.getClass();
                if (!strConcat.endsWith("__external")) {
                    strConcat = strConcat.concat("__external");
                }
                statusBarIconControllerImpl.removeAllIconsForSlot(strConcat, false);
                return;
            default:
                TileServices.AnonymousClass2 anonymousClass2 = (TileServices.AnonymousClass2) this.f$0;
                ComponentName componentName = (ComponentName) this.f$1;
                TileServices tileServices2 = anonymousClass2.this$0;
                synchronized (tileServices2.mServices) {
                    try {
                        int userId = ((UserTrackerImpl) tileServices2.mUserTracker).getUserId();
                        synchronized (tileServices2.mServices) {
                            customTileInterface = (CustomTileInterface) tileServices2.mTiles.get(userId, componentName);
                            break;
                        }
                        if (customTileInterface == null) {
                            Log.d("TileServices", "Couldn't find tile for " + componentName + "(" + userId + ")");
                            return;
                        }
                        TileServiceManager tileServiceManager = (TileServiceManager) tileServices2.mServices.get(customTileInterface);
                        if (tileServiceManager == null) {
                            Log.e("TileServices", "No TileServiceManager found in requestListening for tile " + customTileInterface.getTileSpec());
                            return;
                        } else {
                            if (tileServiceManager.mStateManager.isActiveTile()) {
                                tileServiceManager.setBindRequested(true);
                                tileServiceManager.mListeningFromRequest.set(true);
                                tileServiceManager.mStateManager.onStartListening();
                                return;
                            }
                            return;
                        }
                    } finally {
                    }
                }
        }
    }
}
