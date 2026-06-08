package com.android.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import androidx.lifecycle.LifecycleKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothAdapter;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.satellite.SatelliteDialogUtils;
import com.android.systemui.animation.Expandable;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.BluetoothController$Callback;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BluetoothTile extends QSTileImpl {
    public static final String TAG = null;
    public CachedBluetoothDevice mBatteryCallbackRegisteredDevice;
    public final BluetoothTile$$ExternalSyntheticLambda2 mBatteryChangedCallback;
    public final AnonymousClass1 mCallback;
    Job mClickJob;
    public final BluetoothControllerImpl mController;
    public final Lazy mDetailsContentViewModel;
    public final Executor mExecutor;
    public final FeatureFlags mFeatureFlags;
    public final BluetoothTile$$ExternalSyntheticLambda1 mMetadataChangedListener;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.BluetoothTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BluetoothController$Callback {
        public /* synthetic */ BluetoothTile this$0;

        @Override // com.android.systemui.statusbar.policy.BluetoothController$Callback
        public final void onBluetoothDevicesChanged() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.BluetoothController$Callback
        public final void onBluetoothStateChange() {
            this.this$0.refreshState(null);
        }
    }

    static {
        new Intent("android.settings.BLUETOOTH_SETTINGS");
    }

    public BluetoothTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, BluetoothControllerImpl bluetoothControllerImpl, FeatureFlags featureFlags, Lazy lazy) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mBatteryCallbackRegisteredDevice = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass1;
        BluetoothTile$$ExternalSyntheticLambda1 bluetoothTile$$ExternalSyntheticLambda1 = new BluetoothTile$$ExternalSyntheticLambda1();
        bluetoothTile$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMetadataChangedListener = bluetoothTile$$ExternalSyntheticLambda1;
        BluetoothTile$$ExternalSyntheticLambda2 bluetoothTile$$ExternalSyntheticLambda2 = new BluetoothTile$$ExternalSyntheticLambda2();
        bluetoothTile$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryChangedCallback = bluetoothTile$$ExternalSyntheticLambda2;
        this.mController = bluetoothControllerImpl;
        bluetoothControllerImpl.observe(this.mLifecycle, anonymousClass1);
        this.mExecutor = new HandlerExecutor(handler);
        this.mFeatureFlags = featureFlags;
        this.mDetailsContentViewModel = lazy;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean getDetailsViewModel(Consumer consumer) {
        BluetoothTile$$ExternalSyntheticLambda0 bluetoothTile$$ExternalSyntheticLambda0 = new BluetoothTile$$ExternalSyntheticLambda0(0);
        bluetoothTile$$ExternalSyntheticLambda0.f$0 = this;
        bluetoothTile$$ExternalSyntheticLambda0.f$1 = consumer;
        VarHandle.storeStoreFence();
        handleClickWithSatelliteCheck(bluetoothTile$$ExternalSyntheticLambda0);
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("android.settings.BLUETOOTH_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 113;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_bluetooth_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        BluetoothTile$$ExternalSyntheticLambda0 bluetoothTile$$ExternalSyntheticLambda0 = new BluetoothTile$$ExternalSyntheticLambda0(1);
        bluetoothTile$$ExternalSyntheticLambda0.f$0 = this;
        bluetoothTile$$ExternalSyntheticLambda0.f$1 = expandable;
        VarHandle.storeStoreFence();
        handleClickWithSatelliteCheck(bluetoothTile$$ExternalSyntheticLambda0);
    }

    public final void handleClickWithSatelliteCheck(Runnable runnable) {
        Job job = this.mClickJob;
        if (job == null || job.isCompleted()) {
            Context context = this.mContext;
            BluetoothTile$$ExternalSyntheticLambda6 bluetoothTile$$ExternalSyntheticLambda6 = new BluetoothTile$$ExternalSyntheticLambda6();
            bluetoothTile$$ExternalSyntheticLambda6.f$0 = runnable;
            VarHandle.storeStoreFence();
            this.mClickJob = SatelliteDialogUtils.mayStartSatelliteWarningDialog(context, LifecycleKt.getCoroutineScope(getLifecycle()), 1, bluetoothTile$$ExternalSyntheticLambda6);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSecondaryClick(Expandable expandable) {
        BluetoothTile$$ExternalSyntheticLambda4 bluetoothTile$$ExternalSyntheticLambda4 = new BluetoothTile$$ExternalSyntheticLambda4();
        bluetoothTile$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        handleClickWithSatelliteCheck(bluetoothTile$$ExternalSyntheticLambda4);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (z) {
            return;
        }
        unregisterBatteryChangedCallback();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x013a  */
    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleUpdateState(com.android.systemui.plugins.qs.QSTile.State r11, java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.BluetoothTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$State, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.mController.mLocalBluetoothManager != null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.handlesSecondaryClick = true;
        return booleanState;
    }

    public final void toggleBluetooth() {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        refreshState(z ? QSTileImpl.ARG_SHOW_TRANSIENT_DISABLING : QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
        LocalBluetoothManager localBluetoothManager = this.mController.mLocalBluetoothManager;
        if (localBluetoothManager != null) {
            LocalBluetoothAdapter localBluetoothAdapter = localBluetoothManager.mLocalAdapter;
            if (!z ? localBluetoothAdapter.mAdapter.enable() : localBluetoothAdapter.mAdapter.disable()) {
                localBluetoothAdapter.setBluetoothStateInt(!z ? 11 : 13);
            } else if (localBluetoothAdapter.mAdapter.getState() != localBluetoothAdapter.mState) {
                localBluetoothAdapter.setBluetoothStateInt(localBluetoothAdapter.mAdapter.getState());
            }
        }
    }

    public final void unregisterBatteryChangedCallback() {
        CachedBluetoothDevice cachedBluetoothDevice = this.mBatteryCallbackRegisteredDevice;
        if (cachedBluetoothDevice == null) {
            return;
        }
        cachedBluetoothDevice.unregisterCallback(this.mBatteryChangedCallback);
        this.mBatteryCallbackRegisteredDevice = null;
    }
}
