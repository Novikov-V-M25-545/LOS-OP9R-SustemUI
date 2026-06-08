package com.android.systemui.qs.tiles;

import android.content.ContentResolver;
import android.content.Intent;
import android.content.SyncStatusObserver;
import android.os.Handler;
import android.os.Looper;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SyncTile extends QSTileImpl {
    public QSTileImpl.DrawableIconWithRes mIcon;
    public boolean mListening;
    public final AnonymousClass1 mSyncObserver;
    public Object mSyncObserverHandle;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.SyncTile$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SyncStatusObserver {
        public /* synthetic */ SyncTile this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.SyncTile$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC02851 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$1.this$0.refreshState(null);
            }
        }

        @Override // android.content.SyncStatusObserver
        public final void onStatusChanged(int i) {
            QSTileImpl.H h = this.this$0.mHandler;
            RunnableC02851 runnableC02851 = new RunnableC02851();
            runnableC02851.this$1 = this;
            VarHandle.storeStoreFence();
            h.post(runnableC02851);
        }
    }

    public SyncTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIcon = null;
        this.mSyncObserverHandle = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSyncObserver = anonymousClass1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        Intent intent = new Intent("android.settings.SYNC_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        return intent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_sync_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        ContentResolver.setMasterSyncAutomatically(!((QSTile.BooleanState) this.mState).value);
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        if (z) {
            this.mSyncObserverHandle = ContentResolver.addStatusChangeListener(1, this.mSyncObserver);
        } else {
            ContentResolver.removeStatusChangeListener(this.mSyncObserverHandle);
            this.mSyncObserverHandle = null;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        booleanState.value = ContentResolver.getMasterSyncAutomatically();
        booleanState.label = this.mContext.getString(R.string.quick_settings_sync_label);
        if (this.mIcon == null) {
            this.mIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_sync, this.mContext);
        }
        booleanState.icon = this.mIcon;
        if (booleanState.value) {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_sync_on);
            booleanState.state = 2;
        } else {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_sync_off);
            booleanState.state = 1;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }
}
