package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.net.TetheringManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.util.ConcurrentUtils;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.DataSaverController$Listener;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.statusbar.policy.HotspotController$Callback;
import com.android.systemui.statusbar.policy.HotspotControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HotspotTile extends QSTileImpl {
    public final DataSaverControllerImpl mDataSaverController;
    public final HotspotControllerImpl mHotspotController;
    public boolean mListening;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CallbackInfo {
        public boolean isDataSaverEnabled;
        public boolean isHotspotEnabled;
        public int numConnectedDevices;

        public final String toString() {
            StringBuilder sb = new StringBuilder("CallbackInfo[isHotspotEnabled=");
            sb.append(this.isHotspotEnabled);
            sb.append(",numConnectedDevices=");
            sb.append(this.numConnectedDevices);
            sb.append(",isDataSaverEnabled=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isDataSaverEnabled, ']');
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HotspotAndDataSaverCallbacks implements HotspotController$Callback, DataSaverController$Listener {
        public CallbackInfo mCallbackInfo;
        public /* synthetic */ HotspotTile this$0;

        @Override // com.android.systemui.statusbar.policy.DataSaverController$Listener
        public final void onDataSaverChanged(boolean z) {
            CallbackInfo callbackInfo = this.mCallbackInfo;
            callbackInfo.isDataSaverEnabled = z;
            this.this$0.refreshState(callbackInfo);
        }

        @Override // com.android.systemui.statusbar.policy.HotspotController$Callback
        public final void onHotspotAvailabilityChanged(boolean z) {
            HotspotTile hotspotTile = this.this$0;
            if (z) {
                return;
            }
            Log.d(hotspotTile.TAG, "Tile removed. Hotspot no longer available");
            hotspotTile.mHost.removeTile(hotspotTile.mTileSpec);
        }

        @Override // com.android.systemui.statusbar.policy.HotspotController$Callback
        public final void onHotspotChanged(int i, boolean z) {
            CallbackInfo callbackInfo = this.mCallbackInfo;
            callbackInfo.isHotspotEnabled = z;
            callbackInfo.numConnectedDevices = i;
            this.this$0.refreshState(callbackInfo);
        }
    }

    public HotspotTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, HotspotControllerImpl hotspotControllerImpl, DataSaverControllerImpl dataSaverControllerImpl) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        HotspotAndDataSaverCallbacks hotspotAndDataSaverCallbacks = new HotspotAndDataSaverCallbacks();
        hotspotAndDataSaverCallbacks.this$0 = this;
        hotspotAndDataSaverCallbacks.mCallbackInfo = new CallbackInfo();
        VarHandle.storeStoreFence();
        this.mHotspotController = hotspotControllerImpl;
        this.mDataSaverController = dataSaverControllerImpl;
        hotspotControllerImpl.getClass();
        hotspotControllerImpl.observe(this.mLifecycle, hotspotAndDataSaverCallbacks);
        dataSaverControllerImpl.getClass();
        dataSaverControllerImpl.observe(this.mLifecycle, hotspotAndDataSaverCallbacks);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("com.android.settings.WIFI_TETHER_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 120;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_hotspot_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        if (z || !this.mDataSaverController.mPolicyManager.getRestrictBackground()) {
            refreshState(z ? null : QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
            HotspotControllerImpl hotspotControllerImpl = this.mHotspotController;
            if (hotspotControllerImpl.mWaitingForTerminalState) {
                if (HotspotControllerImpl.DEBUG) {
                    Log.d("HotspotController", "Ignoring setHotspotEnabled; waiting for terminal state.");
                }
            } else {
                if (z) {
                    hotspotControllerImpl.mTetheringManager.stopTethering(0);
                    return;
                }
                hotspotControllerImpl.mWaitingForTerminalState = true;
                if (HotspotControllerImpl.DEBUG) {
                    Log.d("HotspotController", "Starting tethering");
                }
                TetheringManager tetheringManager = hotspotControllerImpl.mTetheringManager;
                TetheringManager.TetheringRequest tetheringRequestBuild = new TetheringManager.TetheringRequest.Builder(0).setShouldShowEntitlementUi(false).build();
                Executor executor = ConcurrentUtils.DIRECT_EXECUTOR;
                HotspotControllerImpl.AnonymousClass2 anonymousClass2 = new HotspotControllerImpl.AnonymousClass2();
                anonymousClass2.this$0 = hotspotControllerImpl;
                VarHandle.storeStoreFence();
                tetheringManager.startTethering(tetheringRequestBuild, executor, anonymousClass2);
            }
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        if (z) {
            refreshState(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleUpdateState(com.android.systemui.plugins.qs.QSTile.State r8, java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.HotspotTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$State, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.mHotspotController.isHotspotSupported();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }
}
