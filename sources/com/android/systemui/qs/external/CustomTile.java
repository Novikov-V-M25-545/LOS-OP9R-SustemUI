package com.android.systemui.qs.external;

import android.app.IUriGrantsManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.metrics.LogMaker;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.service.quicksettings.Tile;
import android.util.Log;
import android.view.IWindowManager;
import android.widget.Button;
import android.widget.Switch;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.DisplayTracker;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTile extends QSTileImpl implements CustomTileInterface {
    public ComponentName mComponent;
    public CustomTileStatePersisterImpl mCustomTileStatePersister;
    public Icon mDefaultIcon;
    public DisplayTracker mDisplayTracker;
    public Expandable mExpandableClicked;
    public IUriGrantsManager mIUriGrantsManager;
    public AtomicBoolean mInitialDefaultIconFetched;
    public boolean mIsShowingDialog;
    public boolean mIsTokenGranted;
    public TileServiceKey mKey;
    public boolean mListening;
    public TileLifecycleManager mService;
    public TileServiceManager mServiceManager;
    public int mServiceUid;
    public Tile mTile;
    public TileServices mTileServices;
    public IBinder mToken;
    public int mUser;
    public Context mUserContext;
    public IWindowManager mWindowManager;

    public static String toSpec(ComponentName componentName) {
        return "custom(" + componentName.flattenToShortString() + ")";
    }

    public final void applyTileState(Tile tile, boolean z) {
        if (tile.getIcon() != null || z) {
            this.mTile.setIcon(tile.getIcon());
        }
        if (tile.getCustomLabel() != null || z) {
            this.mTile.setLabel(tile.getCustomLabel());
        }
        if (tile.getSubtitle() != null || z) {
            this.mTile.setSubtitle(tile.getSubtitle());
        }
        if (tile.getContentDescription() != null || z) {
            this.mTile.setContentDescription(tile.getContentDescription());
        }
        if (tile.getStateDescription() != null || z) {
            this.mTile.setStateDescription(tile.getStateDescription());
        }
        this.mTile.setActivityLaunchForClick(tile.getActivityLaunchForClick());
        this.mTile.setState(tile.getState());
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final ComponentName getComponent() {
        return this.mComponent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        Intent className;
        Intent intent = new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES");
        intent.setPackage(this.mComponent.getPackageName());
        ResolveInfo resolveInfoResolveActivityAsUser = this.mContext.getPackageManager().resolveActivityAsUser(intent, 0, this.mUser);
        if (resolveInfoResolveActivityAsUser != null) {
            Intent intent2 = new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES");
            ActivityInfo activityInfo = resolveInfoResolveActivityAsUser.activityInfo;
            className = intent2.setClassName(activityInfo.packageName, activityInfo.name);
        } else {
            className = null;
        }
        if (className == null) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", this.mComponent.getPackageName(), null));
        }
        className.putExtra("android.intent.extra.COMPONENT_NAME", this.mComponent);
        className.putExtra(WeatherData.STATE_KEY, this.mTile.getState());
        return className;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final String getMetricsSpec() {
        return this.mComponent.getPackageName();
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final Tile getQsTile() {
        updateDefaultTileAndIcon();
        return this.mTile;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final long getStaleTimeout() {
        return (((long) this.mHost.getSpecs().indexOf(this.mTileSpec)) * 60000) + 3600000;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mState.label;
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final int getUser() {
        return this.mUser;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        TileLifecycleManager tileLifecycleManager = this.mService;
        TileServiceManager tileServiceManager = this.mServiceManager;
        if (this.mTile.getState() == 0) {
            return;
        }
        this.mExpandableClicked = expandable;
        try {
            IWindowManager iWindowManager = this.mWindowManager;
            IBinder iBinder = this.mToken;
            this.mDisplayTracker.getClass();
            iWindowManager.addWindowToken(iBinder, 2035, 0, (Bundle) null);
            this.mIsTokenGranted = true;
        } catch (RemoteException unused) {
        }
        try {
            if (tileServiceManager.mStateManager.isActiveTile()) {
                tileServiceManager.setBindRequested(true);
                tileLifecycleManager.onStartListening();
            }
            if (this.mTile.getActivityLaunchForClick() != null) {
                startActivityAndCollapse(this.mTile.getActivityLaunchForClick());
            } else {
                tileLifecycleManager.onClick(this.mToken);
            }
        } catch (RemoteException unused2) {
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        int i = 0;
        if (this.mIsTokenGranted) {
            try {
                IWindowManager iWindowManager = this.mWindowManager;
                IBinder iBinder = this.mToken;
                this.mDisplayTracker.getClass();
                iWindowManager.removeWindowToken(iBinder, 0);
            } catch (RemoteException unused) {
            }
        }
        TileServices tileServices = this.mTileServices;
        TileServiceManager tileServiceManager = this.mServiceManager;
        synchronized (tileServices.mServices) {
            tileServiceManager.setBindAllowed(false);
            tileServiceManager.handleDestroy();
            tileServices.mServices.remove(this);
            tileServices.mTokenMap.remove(tileServiceManager.mStateManager.mToken);
            tileServices.mTiles.delete(getUser(), getComponent());
            String className = getComponent().getClassName();
            Handler handler = tileServices.mMainHandler;
            TileServices$$ExternalSyntheticLambda2 tileServices$$ExternalSyntheticLambda2 = new TileServices$$ExternalSyntheticLambda2(i);
            tileServices$$ExternalSyntheticLambda2.f$0 = tileServices;
            tileServices$$ExternalSyntheticLambda2.f$1 = className;
            VarHandle.storeStoreFence();
            handler.post(tileServices$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        Tile tileFromString;
        TileServiceManager tileServiceManager = this.mServiceManager;
        updateDefaultTileAndIcon();
        if (this.mInitialDefaultIconFetched.compareAndSet(false, true) && this.mDefaultIcon == null) {
            Log.w(this.TAG, "No default icon for " + this.mTileSpec + ", destroying tile");
            this.mHost.removeTile(this.mTileSpec);
        }
        if (tileServiceManager.isToggleableTile()) {
            this.mState = newTileState();
            QSTile.State stateNewTileState = newTileState();
            this.mTmpState = stateNewTileState;
            QSTile.State state = this.mState;
            String str = this.mTileSpec;
            state.spec = str;
            stateNewTileState.spec = str;
        }
        TileLifecycleManager tileLifecycleManager = tileServiceManager.mStateManager;
        tileLifecycleManager.mChangeListener = this;
        if (tileLifecycleManager.isActiveTile()) {
            String string = this.mCustomTileStatePersister.sharedPreferences.getString(this.mKey.string, null);
            if (string == null) {
                tileFromString = null;
            } else {
                try {
                    tileFromString = CustomTileStatePersisterKt.readTileFromString(string);
                } catch (JSONException e) {
                    Log.e("TileServicePersistence", "Bad saved state: ".concat(string), e);
                    tileFromString = null;
                }
            }
            if (tileFromString != null) {
                applyTileState(tileFromString, false);
                tileServiceManager.mPendingBind = false;
                refreshState(null);
            }
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        TileLifecycleManager tileLifecycleManager = this.mService;
        TileServiceManager tileServiceManager = this.mServiceManager;
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        try {
            if (z) {
                updateDefaultTileAndIcon();
                refreshState(null);
                if (tileServiceManager.mStateManager.isActiveTile() && isTileReady()) {
                    return;
                }
                tileServiceManager.setBindRequested(true);
                tileLifecycleManager.onStartListening();
                return;
            }
            this.mExpandableClicked = null;
            tileLifecycleManager.onStopListening();
            if (this.mIsTokenGranted && !this.mIsShowingDialog) {
                try {
                    IWindowManager iWindowManager = this.mWindowManager;
                    IBinder iBinder = this.mToken;
                    this.mDisplayTracker.getClass();
                    iWindowManager.removeWindowToken(iBinder, 0);
                } catch (RemoteException unused) {
                }
                this.mIsTokenGranted = false;
            }
            this.mIsShowingDialog = false;
            tileServiceManager.setBindRequested(false);
        } catch (RemoteException unused2) {
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        Drawable drawableLoadDrawable;
        int state2 = this.mTile.getState();
        if (this.mServiceManager.mPendingBind) {
            state2 = 0;
        }
        state.state = state2;
        try {
            drawableLoadDrawable = this.mTile.getIcon().loadDrawableCheckingUriGrant(this.mUserContext, this.mIUriGrantsManager, this.mServiceUid, this.mComponent.getPackageName());
        } catch (Exception unused) {
            Log.w(this.TAG, "Invalid icon, forcing into unavailable state");
            state.state = 0;
            drawableLoadDrawable = null;
        }
        if (drawableLoadDrawable == null) {
            Icon icon = this.mDefaultIcon;
            drawableLoadDrawable = icon != null ? icon.loadDrawable(this.mUserContext) : null;
        }
        CustomTile$$ExternalSyntheticLambda0 customTile$$ExternalSyntheticLambda0 = new CustomTile$$ExternalSyntheticLambda0();
        customTile$$ExternalSyntheticLambda0.f$0 = drawableLoadDrawable;
        VarHandle.storeStoreFence();
        state.iconSupplier = customTile$$ExternalSyntheticLambda0;
        state.label = this.mTile.getLabel();
        CharSequence subtitle = this.mTile.getSubtitle();
        if (subtitle == null || subtitle.length() <= 0) {
            state.secondaryLabel = null;
        } else {
            state.secondaryLabel = subtitle;
        }
        if (this.mTile.getContentDescription() != null) {
            state.contentDescription = this.mTile.getContentDescription();
        } else {
            state.contentDescription = state.label;
        }
        if (this.mTile.getStateDescription() != null) {
            state.stateDescription = this.mTile.getStateDescription();
        } else {
            state.stateDescription = null;
        }
        if (!(state instanceof QSTile.BooleanState)) {
            state.expandedAccessibilityClassName = Button.class.getName();
            return;
        }
        state.expandedAccessibilityClassName = Switch.class.getName();
        ((QSTile.BooleanState) state).value = state.state == 2;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return (this.mInitialDefaultIconFetched.get() && this.mDefaultIcon == null) ? false : true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        TileServiceManager tileServiceManager = this.mServiceManager;
        return (tileServiceManager == null || !tileServiceManager.isToggleableTile()) ? new QSTile.State() : new QSTile.BooleanState();
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void onDialogHidden() {
        this.mIsShowingDialog = false;
        try {
            IWindowManager iWindowManager = this.mWindowManager;
            IBinder iBinder = this.mToken;
            this.mDisplayTracker.getClass();
            iWindowManager.removeWindowToken(iBinder, 0);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void onDialogShown() {
        this.mIsShowingDialog = true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final LogMaker populate(LogMaker logMaker) {
        return super.populate(logMaker).setComponentName(this.mComponent);
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void startActivityAndCollapse(PendingIntent pendingIntent) {
        boolean zIsActivity = pendingIntent.isActivity();
        String str = this.TAG;
        if (!zIsActivity) {
            Log.i(str, "Intent not for activity.");
        } else {
            if (!this.mIsTokenGranted) {
                Log.i(str, "Launching activity before click");
                return;
            }
            Log.i(str, "The activity is starting");
            Expandable expandable = this.mExpandableClicked;
            this.mActivityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, null, expandable == null ? null : expandable.activityTransitionController(32, null, null, true));
        }
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void startUnlockAndRun() {
        CustomTile$$ExternalSyntheticLambda2 customTile$$ExternalSyntheticLambda2 = new CustomTile$$ExternalSyntheticLambda2(0);
        customTile$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mActivityStarter.postQSRunnableDismissingKeyguard(customTile$$ExternalSyntheticLambda2);
    }

    public final void updateDefaultTileAndIcon() {
        Icon icon;
        Icon icon2;
        try {
            PackageManager packageManager = this.mUserContext.getPackageManager();
            boolean z = false;
            ServiceInfo serviceInfo = packageManager.getServiceInfo(this.mComponent, packageManager.getApplicationInfo(this.mComponent.getPackageName(), 0).isSystemApp() ? 786944 : 786432);
            int i = serviceInfo.icon;
            if (i == 0) {
                i = serviceInfo.applicationInfo.icon;
            }
            if (this.mTile.getIcon() == null || (icon = this.mTile.getIcon()) == (icon2 = this.mDefaultIcon) || (icon != null && icon2 != null && icon.getType() == 2 && icon2.getType() == 2 && icon.getResId() == icon2.getResId() && Objects.equals(icon.getResPackage(), icon2.getResPackage()))) {
                z = true;
            }
            Icon iconCreateWithResource = i != 0 ? Icon.createWithResource(this.mComponent.getPackageName(), i) : null;
            this.mDefaultIcon = iconCreateWithResource;
            if (z) {
                this.mTile.setIcon(iconCreateWithResource);
            }
            this.mTile.setDefaultLabel(serviceInfo.loadLabel(packageManager));
        } catch (PackageManager.NameNotFoundException unused) {
            this.mDefaultIcon = null;
        }
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void updateTileState(Tile tile, int i) {
        this.mServiceUid = i;
        CustomTile$$ExternalSyntheticLambda1 customTile$$ExternalSyntheticLambda1 = new CustomTile$$ExternalSyntheticLambda1();
        customTile$$ExternalSyntheticLambda1.f$0 = this;
        customTile$$ExternalSyntheticLambda1.f$1 = tile;
        VarHandle.storeStoreFence();
        this.mHandler.post(customTile$$ExternalSyntheticLambda1);
    }
}
