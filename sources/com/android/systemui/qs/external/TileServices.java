package com.android.systemui.qs.external;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Icon;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.UserHandle;
import android.service.quicksettings.IQSService;
import android.service.quicksettings.Tile;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArrayMap;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileServices extends IQSService.Stub {
    public static final TileServices$$ExternalSyntheticLambda1 SERVICE_SORT = new TileServices$$ExternalSyntheticLambda1();
    public final Context mContext;
    public final CustomTileAddedRepository mCustomTileAddedRepository;
    public final Provider mHandlerProvider;
    public final QSHostAdapter mHost;
    public final KeyguardStateController mKeyguardStateController;
    public final Handler mMainHandler;
    public final PanelInteractor mPanelInteractor;
    public final AnonymousClass2 mRequestListeningCallback;
    public final StatusBarIconController mStatusBarIconController;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass56 mTileLifecycleManagerFactory;
    public final UserTracker mUserTracker;
    public final ArrayMap mServices = new ArrayMap();
    public final SparseArrayMap mTiles = new SparseArrayMap();
    public final ArrayMap mTokenMap = new ArrayMap();
    public final int mMaxBound = 3;

    /* JADX INFO: renamed from: com.android.systemui.qs.external.TileServices$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TileServices this$0;
        public /* synthetic */ String val$slot;
        public /* synthetic */ StatusBarIcon val$statusIcon;

        @Override // java.lang.Runnable
        public final void run() {
            StatusBarIconController statusBarIconController = this.this$0.mStatusBarIconController;
            String strConcat = this.val$slot;
            StatusBarIcon statusBarIcon = this.val$statusIcon;
            StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) statusBarIconController;
            statusBarIconControllerImpl.getClass();
            if (statusBarIcon == null) {
                if (!strConcat.endsWith("__external")) {
                    strConcat = strConcat.concat("__external");
                }
                statusBarIconControllerImpl.removeAllIconsForSlot(strConcat, false);
            } else {
                if (!strConcat.endsWith("__external")) {
                    strConcat = strConcat.concat("__external");
                }
                StatusBarIconHolder statusBarIconHolder = new StatusBarIconHolder();
                statusBarIconHolder.icon = statusBarIcon;
                statusBarIconControllerImpl.setIcon(strConcat, statusBarIconHolder);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.external.TileServices$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements CommandQueue.Callbacks {
        public /* synthetic */ TileServices this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void requestTileServiceListeningState(ComponentName componentName) {
            Handler handler = this.this$0.mMainHandler;
            TileServices$$ExternalSyntheticLambda2 tileServices$$ExternalSyntheticLambda2 = new TileServices$$ExternalSyntheticLambda2(1);
            tileServices$$ExternalSyntheticLambda2.f$0 = this;
            tileServices$$ExternalSyntheticLambda2.f$1 = componentName;
            VarHandle.storeStoreFence();
            handler.post(tileServices$$ExternalSyntheticLambda2);
        }
    }

    public TileServices(QSHostAdapter qSHostAdapter, dagger.internal.Provider provider, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, KeyguardStateController keyguardStateController, CommandQueue commandQueue, StatusBarIconController statusBarIconController, PanelInteractor panelInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass56 anonymousClass56, CustomTileAddedRepository customTileAddedRepository) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRequestListeningCallback = anonymousClass2;
        this.mHost = qSHostAdapter;
        this.mKeyguardStateController = keyguardStateController;
        this.mContext = qSHostAdapter.context;
        this.mHandlerProvider = provider;
        this.mMainHandler = (Handler) provider.get();
        this.mUserTracker = userTracker;
        this.mStatusBarIconController = statusBarIconController;
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass2);
        this.mPanelInteractor = panelInteractor;
        this.mTileLifecycleManagerFactory = anonymousClass56;
        this.mCustomTileAddedRepository = customTileAddedRepository;
    }

    public final Tile getTile(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            return tileForToken.getQsTile();
        }
        StringBuilder sb = new StringBuilder("Tile for token ");
        sb.append(iBinder);
        sb.append("not found. Tiles in map: ");
        StringBuilder sb2 = new StringBuilder("[");
        synchronized (this.mServices) {
            ArrayMap arrayMap = this.mTokenMap;
            TileServices$$ExternalSyntheticLambda0 tileServices$$ExternalSyntheticLambda0 = new TileServices$$ExternalSyntheticLambda0();
            tileServices$$ExternalSyntheticLambda0.f$0 = sb2;
            VarHandle.storeStoreFence();
            arrayMap.forEach(tileServices$$ExternalSyntheticLambda0);
        }
        sb2.append("]");
        sb.append(sb2.toString());
        Log.e("TileServices", sb.toString());
        return null;
    }

    public final CustomTileInterface getTileForToken(IBinder iBinder) {
        CustomTileInterface customTileInterface;
        synchronized (this.mServices) {
            customTileInterface = (CustomTileInterface) this.mTokenMap.get(iBinder);
        }
        return customTileInterface;
    }

    public final boolean isLocked() {
        return ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
    }

    public final boolean isSecure() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        return keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing;
    }

    public final void onDialogHidden(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            TileServiceManager tileServiceManager = (TileServiceManager) this.mServices.get(tileForToken);
            Objects.requireNonNull(tileServiceManager);
            tileServiceManager.mShowingDialog = false;
            tileForToken.onDialogHidden();
        }
    }

    public final void onShowDialog(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            tileForToken.onDialogShown();
            ((PanelInteractorImpl) this.mPanelInteractor).shadeController.postAnimateForceCollapseShade();
            TileServiceManager tileServiceManager = (TileServiceManager) this.mServices.get(tileForToken);
            Objects.requireNonNull(tileServiceManager);
            tileServiceManager.mShowingDialog = true;
        }
    }

    public final void onStartActivity(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            ((PanelInteractorImpl) this.mPanelInteractor).shadeController.postAnimateForceCollapseShade();
        }
    }

    public final void onStartSuccessful(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            synchronized (this.mServices) {
                TileServiceManager tileServiceManager = (TileServiceManager) this.mServices.get(tileForToken);
                if (tileServiceManager != null && tileServiceManager.mStarted) {
                    tileServiceManager.mPendingBind = false;
                    tileForToken.refreshState();
                    return;
                }
                Log.e("TileServices", "TileServiceManager not started for " + tileForToken.getComponent(), new IllegalStateException());
            }
        }
    }

    public final void recalculateBindAllowance() {
        ArrayList arrayList;
        synchronized (this.mServices) {
            arrayList = new ArrayList(this.mServices.values());
        }
        int size = arrayList.size();
        if (size > this.mMaxBound) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i = 0; i < size; i++) {
                TileServiceManager tileServiceManager = (TileServiceManager) arrayList.get(i);
                if (tileServiceManager.mStateManager.hasPendingClick()) {
                    tileServiceManager.mPriority = Integer.MAX_VALUE;
                } else if (tileServiceManager.mShowingDialog) {
                    tileServiceManager.mPriority = 2147483646;
                } else if (tileServiceManager.mJustBound) {
                    tileServiceManager.mPriority = 2147483645;
                } else if (tileServiceManager.mBindRequested) {
                    long j = jCurrentTimeMillis - tileServiceManager.mLastUpdate;
                    if (j > 2147483644) {
                        tileServiceManager.mPriority = 2147483644;
                    } else {
                        tileServiceManager.mPriority = (int) j;
                    }
                } else {
                    tileServiceManager.mPriority = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                }
            }
            Collections.sort(arrayList, SERVICE_SORT);
        }
        int i2 = 0;
        while (i2 < this.mMaxBound && i2 < size) {
            ((TileServiceManager) arrayList.get(i2)).setBindAllowed(true);
            i2++;
        }
        while (i2 < size) {
            ((TileServiceManager) arrayList.get(i2)).setBindAllowed(false);
            i2++;
        }
    }

    public final void startActivity(IBinder iBinder, PendingIntent pendingIntent) {
        startActivity(getTileForToken(iBinder), pendingIntent);
    }

    public final void startUnlockAndRun(IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            tileForToken.startUnlockAndRun();
        }
    }

    public final void updateQsTile(Tile tile, IBinder iBinder) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            int iVerifyCaller = verifyCaller(tileForToken);
            synchronized (this.mServices) {
                TileServiceManager tileServiceManager = (TileServiceManager) this.mServices.get(tileForToken);
                if (tileServiceManager != null && tileServiceManager.mStarted) {
                    tileServiceManager.mPendingBind = false;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    TileLifecycleManager tileLifecycleManager = tileServiceManager.mStateManager;
                    tileServiceManager.mLastUpdate = jCurrentTimeMillis;
                    if (tileServiceManager.mBound && tileLifecycleManager.isActiveTile() && tileServiceManager.mListeningFromRequest.compareAndSet(true, false)) {
                        tileLifecycleManager.onStopListening();
                        tileServiceManager.setBindRequested(false);
                    }
                    tileServiceManager.mServices.recalculateBindAllowance();
                    tileForToken.updateTileState(tile, iVerifyCaller);
                    tileForToken.refreshState();
                    return;
                }
                Log.e("TileServices", "TileServiceManager not started for " + tileForToken.getComponent(), new IllegalStateException());
            }
        }
    }

    public final void updateStatusIcon(IBinder iBinder, Icon icon, String str) {
        CustomTileInterface tileForToken = getTileForToken(iBinder);
        if (tileForToken != null) {
            verifyCaller(tileForToken);
            try {
                ComponentName component = tileForToken.getComponent();
                String packageName = component.getPackageName();
                UserHandle callingUserHandle = IQSService.Stub.getCallingUserHandle();
                if (this.mContext.getPackageManager().getPackageInfoAsUser(packageName, 0, callingUserHandle.getIdentifier()).applicationInfo.isSystemApp()) {
                    StatusBarIcon statusBarIcon = icon != null ? new StatusBarIcon(callingUserHandle, packageName, icon, 0, 0, str, StatusBarIcon.Type.SystemIcon) : null;
                    String className = component.getClassName();
                    Handler handler = this.mMainHandler;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = this;
                    anonymousClass1.val$slot = className;
                    anonymousClass1.val$statusIcon = statusBarIcon;
                    VarHandle.storeStoreFence();
                    handler.post(anonymousClass1);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    public final int verifyCaller(CustomTileInterface customTileInterface) {
        try {
            int packageUidAsUser = this.mContext.getPackageManager().getPackageUidAsUser(customTileInterface.getComponent().getPackageName(), Binder.getCallingUserHandle().getIdentifier());
            if (Binder.getCallingUid() == packageUidAsUser) {
                return packageUidAsUser;
            }
            throw new SecurityException("Component outside caller's uid");
        } catch (PackageManager.NameNotFoundException e) {
            throw new SecurityException(e);
        }
    }

    public void startActivity(CustomTileInterface customTileInterface, PendingIntent pendingIntent) {
        if (customTileInterface != null) {
            verifyCaller(customTileInterface);
            customTileInterface.startActivityAndCollapse(pendingIntent);
        }
    }
}
