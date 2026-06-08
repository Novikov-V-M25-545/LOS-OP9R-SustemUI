package com.android.systemui.qs.tiles;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.service.dreams.IDreamManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DreamTile extends QSTileImpl {
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final IDreamManager mDreamManager;
    public final boolean mDreamOnlyEnabledForDockUser;
    final UserSettingObserver mDreamSettingObserver;
    public final boolean mDreamSupported;
    final UserSettingObserver mEnabledSettingObserver;
    public boolean mIsDocked;
    public final AnonymousClass1 mReceiver;
    public final UserTrackerImpl mUserTracker;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.qs.tiles.DreamTile$1] */
    public DreamTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, IDreamManager iDreamManager, SecureSettings secureSettings, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, boolean z, boolean z2) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIsDocked = false;
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.qs.tiles.DreamTile.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if ("android.intent.action.DOCK_EVENT".equals(intent.getAction())) {
                    DreamTile.this.mIsDocked = intent.getIntExtra("android.intent.extra.DOCK_STATE", -1) != 0;
                }
                DreamTile.this.refreshState(null);
            }
        };
        this.mDreamManager = iDreamManager;
        this.mBroadcastDispatcher = broadcastDispatcher;
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        this.mEnabledSettingObserver = new UserSettingObserver(this, secureSettings, this.mHandler, userTrackerImpl.getUserId(), 0) { // from class: com.android.systemui.qs.tiles.DreamTile.2
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ DreamTile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(secureSettings, handler, "screensaver_enabled", i, 0);
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super(secureSettings, handler, "screensaver_components", i, 0);
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.refreshState(null);
                        break;
                    default:
                        this.this$0.refreshState(null);
                        break;
                }
            }
        };
        this.mDreamSettingObserver = new UserSettingObserver(this, secureSettings, this.mHandler, userTrackerImpl.getUserId(), 1) { // from class: com.android.systemui.qs.tiles.DreamTile.2
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ DreamTile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(secureSettings, handler, "screensaver_enabled", i, 0);
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        this.this$0 = this;
                        super(secureSettings, handler, "screensaver_components", i, 0);
                        break;
                    default:
                        this.this$0 = this;
                        break;
                }
            }

            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.refreshState(null);
                        break;
                    default:
                        this.this$0.refreshState(null);
                        break;
                }
            }
        };
        this.mUserTracker = userTrackerImpl;
        this.mDreamSupported = z;
        this.mDreamOnlyEnabledForDockUser = z2;
    }

    public final ComponentName getActiveDream() {
        try {
            ComponentName[] dreamComponentsForUser = this.mDreamManager.getDreamComponentsForUser(this.mUserTracker.getUserId());
            if (dreamComponentsForUser == null || dreamComponentsForUser.length <= 0) {
                return null;
            }
            return dreamComponentsForUser[0];
        } catch (RemoteException e) {
            Log.w(this.TAG, "Failed to get active dream", e);
            return null;
        }
    }

    public CharSequence getContentDescription(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return getTileLabel();
        }
        return ((Object) getTileLabel()) + ", " + ((Object) charSequence);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("android.settings.DREAM_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_screensaver_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        try {
            if (this.mDreamManager.isDreaming()) {
                this.mDreamManager.awaken();
            } else {
                this.mDreamManager.dream();
            }
        } catch (RemoteException e) {
            Log.e("QSDream", "Can't dream", e);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        AnonymousClass1 anonymousClass1 = this.mReceiver;
        BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
        if (z) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.DREAMING_STARTED");
            intentFilter.addAction("android.intent.action.DREAMING_STOPPED");
            intentFilter.addAction("android.intent.action.DOCK_EVENT");
            broadcastDispatcher.registerReceiver(anonymousClass1, intentFilter);
        } else {
            broadcastDispatcher.unregisterReceiver(anonymousClass1);
        }
        this.mEnabledSettingObserver.setListening(z);
        this.mDreamSettingObserver.setListening(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleUpdateState(com.android.systemui.plugins.qs.QSTile.State r4, java.lang.Object r5) {
        /*
            r3 = this;
            com.android.systemui.plugins.qs.QSTile$BooleanState r4 = (com.android.systemui.plugins.qs.QSTile.BooleanState) r4
            java.lang.CharSequence r5 = r3.getTileLabel()
            r4.label = r5
            android.content.ComponentName r5 = r3.getActiveDream()
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L20
            android.content.Context r2 = r3.mContext
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            android.content.pm.ServiceInfo r5 = r2.getServiceInfo(r5, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L20
            if (r5 == 0) goto L20
            java.lang.CharSequence r1 = r5.loadLabel(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L20
        L20:
            r4.secondaryLabel = r1
            java.lang.CharSequence r5 = r3.getContentDescription(r1)
            r4.contentDescription = r5
            boolean r5 = r3.mIsDocked
            if (r5 == 0) goto L30
            r5 = 2131233046(0x7f080916, float:1.8082218E38)
            goto L33
        L30:
            r5 = 2131233047(0x7f080917, float:1.808222E38)
        L33:
            android.content.Context r1 = r3.mContext
            com.android.systemui.qs.tileimpl.QSTileImpl$DrawableIconWithRes r5 = com.android.systemui.qs.tileimpl.QSTileImpl.maybeLoadResourceIcon(r5, r1)
            r4.icon = r5
            android.content.ComponentName r5 = r3.getActiveDream()
            if (r5 == 0) goto L5f
            com.android.systemui.qs.UserSettingObserver r5 = r3.mEnabledSettingObserver
            int r5 = r5.getValue()
            r1 = 1
            if (r5 != r1) goto L5f
            android.service.dreams.IDreamManager r3 = r3.mDreamManager     // Catch: android.os.RemoteException -> L51
            boolean r0 = r3.isDreaming()     // Catch: android.os.RemoteException -> L51
            goto L59
        L51:
            r3 = move-exception
            java.lang.String r5 = "QSDream"
            java.lang.String r2 = "Can't check if dreaming"
            android.util.Log.e(r5, r2, r3)
        L59:
            if (r0 == 0) goto L5c
            r1 = 2
        L5c:
            r4.state = r1
            goto L61
        L5f:
            r4.state = r0
        L61:
            java.lang.Class<android.widget.Switch> r3 = android.widget.Switch.class
            java.lang.String r3 = r3.getName()
            r4.expandedAccessibilityClassName = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.DreamTile.handleUpdateState(com.android.systemui.plugins.qs.QSTile$State, java.lang.Object):void");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        handleRefreshState(null);
        this.mDreamSettingObserver.setUserId(i);
        this.mEnabledSettingObserver.setUserId(i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        if (this.mDreamSupported) {
            return !this.mDreamOnlyEnabledForDockUser || this.mUserTracker.getUserInfo().isMain();
        }
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }
}
