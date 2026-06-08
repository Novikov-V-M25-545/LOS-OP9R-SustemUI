package com.android.systemui.qs.tiles;

import android.app.Dialog;
import android.content.Intent;
import android.media.MediaRouter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Button;
import androidx.lifecycle.LifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.dialog.CastDetailsViewModel;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.policy.CastController$Callback;
import com.android.systemui.statusbar.policy.CastControllerImpl;
import com.android.systemui.statusbar.policy.CastDevice;
import com.android.systemui.statusbar.policy.HotspotController$Callback;
import com.android.systemui.statusbar.policy.HotspotControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CastTile extends QSTileImpl {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass62 mCastDetailsViewModelFactory;
    public boolean mCastTransportAllowed;
    public final CastControllerImpl mController;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final AnonymousClass1 mHotspotCallback;
    public boolean mHotspotEnabled;
    public final KeyguardStateController mKeyguard;
    public final CastTile$$ExternalSyntheticLambda0 mNetworkModelConsumer;
    public final ShadeDialogContextInteractorImpl mShadeDialogContextInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.CastTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements HotspotController$Callback {
        public /* synthetic */ CastTile this$0;

        @Override // com.android.systemui.statusbar.policy.HotspotController$Callback
        public final void onHotspotChanged(int i, boolean z) {
            CastTile castTile = this.this$0;
            if (z != castTile.mHotspotEnabled) {
                castTile.mHotspotEnabled = z;
                if (castTile.mCastTransportAllowed) {
                    return;
                }
                castTile.refreshState(null);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback implements CastController$Callback, KeyguardStateController.Callback {
        public /* synthetic */ CastTile this$0;

        @Override // com.android.systemui.statusbar.policy.CastController$Callback
        public final void onCastDevicesChanged() {
            this.this$0.refreshState(null);
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            this.this$0.refreshState(null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DialogHolder {
        public Dialog mDialog;
    }

    public CastTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, CastControllerImpl castControllerImpl, KeyguardStateController keyguardStateController, HotspotControllerImpl hotspotControllerImpl, DialogTransitionAnimator dialogTransitionAnimator, ConnectivityRepositoryImpl connectivityRepositoryImpl, TileJavaAdapter tileJavaAdapter, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass62 anonymousClass62) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        Callback callback = new Callback();
        callback.this$0 = this;
        VarHandle.storeStoreFence();
        CastTile$$ExternalSyntheticLambda0 castTile$$ExternalSyntheticLambda0 = new CastTile$$ExternalSyntheticLambda0();
        castTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNetworkModelConsumer = castTile$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHotspotCallback = anonymousClass1;
        this.mController = castControllerImpl;
        this.mKeyguard = keyguardStateController;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractorImpl;
        this.mCastDetailsViewModelFactory = anonymousClass62;
        castControllerImpl.getClass();
        castControllerImpl.observe(this.mLifecycle, callback);
        keyguardStateController.getClass();
        keyguardStateController.observe(this.mLifecycle, callback);
        ReadonlyStateFlow readonlyStateFlow = connectivityRepositoryImpl.defaultConnections;
        tileJavaAdapter.getClass();
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(getLifecycle()), null, null, null, new TileJavaAdapter$bind$1(this, readonlyStateFlow, castTile$$ExternalSyntheticLambda0, null), 7);
        hotspotControllerImpl.getClass();
        hotspotControllerImpl.observe(this.mLifecycle, anonymousClass1);
    }

    public final List getActiveDevices() {
        ArrayList arrayList = new ArrayList();
        for (CastDevice castDevice : this.mController.getCastDevices()) {
            if (castDevice.isCasting) {
                arrayList.add(castDevice);
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean getDetailsViewModel(Consumer consumer) {
        CastDetailsViewModel castDetailsViewModelCreate = this.mCastDetailsViewModelFactory.create(this.mShadeDialogContextInteractor.getContext(), 4);
        CastTile$$ExternalSyntheticLambda1 castTile$$ExternalSyntheticLambda1 = new CastTile$$ExternalSyntheticLambda1(0);
        castTile$$ExternalSyntheticLambda1.f$0 = this;
        castTile$$ExternalSyntheticLambda1.f$1 = consumer;
        castTile$$ExternalSyntheticLambda1.f$2 = castDetailsViewModelCreate;
        VarHandle.storeStoreFence();
        handleClick$1(castTile$$ExternalSyntheticLambda1);
        return true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("android.settings.CAST_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 114;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_cast_title);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        CastTile$$ExternalSyntheticLambda3 castTile$$ExternalSyntheticLambda3 = new CastTile$$ExternalSyntheticLambda3(0);
        castTile$$ExternalSyntheticLambda3.f$0 = this;
        castTile$$ExternalSyntheticLambda3.f$1 = expandable;
        VarHandle.storeStoreFence();
        handleClick$1(castTile$$ExternalSyntheticLambda3);
    }

    public final void handleClick$1(Runnable runnable) {
        if (((QSTile.BooleanState) this.mState).state == 0) {
            return;
        }
        List activeDevices = getActiveDevices();
        List activeDevices2 = getActiveDevices();
        if (activeDevices2.isEmpty() || (((CastDevice) ((ArrayList) activeDevices2).get(0)).tag instanceof MediaRouter.RouteInfo)) {
            runnable.run();
        } else {
            this.mController.stopCasting((CastDevice) ((ArrayList) activeDevices).get(0), 5);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleLongClick(Expandable expandable) {
        handleClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.DEBUG) {
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("handleSetListening ", this.TAG, z);
        }
        if (z) {
            return;
        }
        synchronized (this.mController.mDiscoveringLock) {
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        String string = this.mContext.getString(R.string.quick_settings_cast_title);
        booleanState.label = string;
        booleanState.contentDescription = string;
        ArrayList arrayList = new ArrayList();
        booleanState.value = false;
        Iterator it = this.mController.getCastDevices().iterator();
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CastDevice castDevice = (CastDevice) it.next();
            CastDevice.CastState castState = castDevice.state;
            if (castState == CastDevice.CastState.Connected) {
                booleanState.value = true;
                String string2 = castDevice.name;
                if (string2 == null) {
                    string2 = this.mContext.getString(R.string.quick_settings_cast_device_default_name);
                }
                booleanState.secondaryLabel = string2;
                arrayList.add(this.mContext.getString(R.string.accessibility_cast_name, booleanState.label));
                z = false;
            } else if (castState == CastDevice.CastState.Connecting) {
                z = true;
            }
        }
        if (z && !booleanState.value) {
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_connecting);
        }
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.ic_cast_connected : R.drawable.ic_cast, this.mContext);
        if ((this.mCastTransportAllowed || this.mHotspotEnabled) || booleanState.value) {
            boolean z2 = booleanState.value;
            booleanState.state = z2 ? 2 : 1;
            if (!z2) {
                booleanState.secondaryLabel = "";
            }
            booleanState.expandedAccessibilityClassName = Button.class.getName();
            List activeDevices = getActiveDevices();
            booleanState.forceExpandIcon = activeDevices.isEmpty() || (((CastDevice) ((ArrayList) activeDevices).get(0)).tag instanceof MediaRouter.RouteInfo);
        } else {
            booleanState.state = 0;
            booleanState.secondaryLabel = this.mContext.getString(R.string.quick_settings_cast_no_network);
            booleanState.forceExpandIcon = false;
        }
        if (!TextUtils.isEmpty(booleanState.secondaryLabel)) {
            arrayList.add(booleanState.secondaryLabel);
        }
        booleanState.stateDescription = String.join(", ", arrayList);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        handleRefreshState(null);
        this.mController.mMediaRouter.rebindAsUser(i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.handlesLongClick = false;
        return booleanState;
    }
}
