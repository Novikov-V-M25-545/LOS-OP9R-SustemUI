package com.android.systemui.qs.tileimpl;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.metrics.LogMaker;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.ArraySet;
import android.util.Log;
import android.util.SparseArray;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.Expandable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.SideLabelTileLayout;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.logging.QSLogger$$ExternalSyntheticLambda0;
import com.android.systemui.qs.tiles.ModesDndTile;
import com.android.systemui.statusbar.StatusBarState;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QSTileImpl implements QSTile, LifecycleOwner, Dumpable {
    public final ActivityStarter mActivityStarter;
    public final Context mContext;
    public final AtomicInteger mCurrentTileUser;
    protected RestrictedLockUtils.EnforcedAdmin mEnforcedAdmin;
    public final FalsingManager mFalsingManager;
    public final H mHandler;
    public final QSHostAdapter mHost;
    public final InstanceId mInstanceId;
    public int mIsFullQs;
    public final MetricsLogger mMetricsLogger;
    public final QSLogger mQSLogger;
    public volatile int mReadyState;
    public QSTile.State mState;
    public final StatusBarStateController mStatusBarStateController;
    public String mTileSpec;
    public QSTile.State mTmpState;
    public final QsEventLoggerImpl mUiEventLogger;
    public final Handler mUiHandler;
    public static final Object ARG_SHOW_TRANSIENT_ENABLING = new Object();
    public static final Object ARG_SHOW_TRANSIENT_DISABLING = new Object();
    public final String TAG = "Tile.".concat(getClass().getSimpleName());
    public final boolean DEBUG = Log.isLoggable("Tile", 3);
    public final ArraySet mListeners = new ArraySet();
    public int mClickEventId = 0;
    public final ArraySet mCallbacks = new ArraySet();
    public final Object mStaleListener = new Object();
    public final LifecycleRegistry mLifecycle = new LifecycleRegistry(this, true);
    public final AtomicBoolean mIsDestroyed = new AtomicBoolean(false);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class DrawableIcon extends QSTile.Icon {
        public final Drawable mDrawable;
        public final Drawable mInvisibleDrawable;

        public DrawableIcon(Drawable drawable) {
            this.mDrawable = drawable;
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                this.mInvisibleDrawable = constantState.newDrawable();
                return;
            }
            if (!(drawable instanceof SignalDrawable)) {
                Log.w("QSTileImpl", "DrawableIcon: drawable has null ConstantState and is not a SignalDrawable");
            }
            this.mInvisibleDrawable = drawable;
        }

        public boolean equals(Object obj) {
            return (obj instanceof DrawableIcon) && ((DrawableIcon) obj).mDrawable == this.mDrawable;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getDrawable(Context context) {
            return this.mDrawable;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getInvisibleDrawable(Context context) {
            return this.mInvisibleDrawable;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final int hashCode() {
            return Objects.hash(this.mDrawable);
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public String toString() {
            return "DrawableIcon";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DrawableIconWithRes extends DrawableIcon {
        public final int mId;

        public DrawableIconWithRes(int i, Drawable drawable) {
            super(drawable);
            this.mId = i;
        }

        @Override // com.android.systemui.qs.tileimpl.QSTileImpl.DrawableIcon
        public final boolean equals(Object obj) {
            return (obj instanceof DrawableIconWithRes) && ((DrawableIconWithRes) obj).mId == this.mId;
        }

        @Override // com.android.systemui.qs.tileimpl.QSTileImpl.DrawableIcon, com.android.systemui.plugins.qs.QSTile.Icon
        public final String toString() {
            return String.format("DrawableIconWithRes[resId=0x%08x]", Integer.valueOf(this.mId));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {
        protected static final int STALE = 11;

        public H(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            QSTileImpl qSTileImpl = QSTileImpl.this;
            String str = null;
            try {
                int i = message.what;
                boolean z = true;
                if (i == 1) {
                    QSTile.Callback callback = (QSTile.Callback) message.obj;
                    qSTileImpl.mCallbacks.add(callback);
                    callback.onStateChanged(qSTileImpl.mState);
                    return;
                }
                if (i == 8) {
                    qSTileImpl.mCallbacks.clear();
                    return;
                }
                if (i == 9) {
                    qSTileImpl.mCallbacks.remove((QSTile.Callback) message.obj);
                    return;
                }
                try {
                    if (i == 2) {
                        if (qSTileImpl.mState.disabledByPolicy) {
                            qSTileImpl.mActivityStarter.postStartActivityDismissingKeyguard(RestrictedLockUtils.getShowAdminSupportDetailsIntent(qSTileImpl.mEnforcedAdmin), 0);
                            return;
                        }
                        QSLogger qSLogger = qSTileImpl.mQSLogger;
                        String str2 = qSTileImpl.mTileSpec;
                        int i2 = message.arg1;
                        LogBuffer logBuffer = qSLogger.buffer;
                        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(6), null);
                        ((LogMessageImpl) logMessageObtain).str1 = str2;
                        ((LogMessageImpl) logMessageObtain).int1 = i2;
                        logBuffer.commit(logMessageObtain);
                        qSTileImpl.handleClick((Expandable) message.obj);
                        return;
                    }
                    if (i == 3) {
                        QSLogger qSLogger2 = qSTileImpl.mQSLogger;
                        String str3 = qSTileImpl.mTileSpec;
                        int i3 = message.arg1;
                        LogBuffer logBuffer2 = qSLogger2.buffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(4), null);
                        ((LogMessageImpl) logMessageObtain2).str1 = str3;
                        ((LogMessageImpl) logMessageObtain2).int1 = i3;
                        logBuffer2.commit(logMessageObtain2);
                        qSTileImpl.handleSecondaryClick((Expandable) message.obj);
                        return;
                    }
                    if (i == 4) {
                        QSLogger qSLogger3 = qSTileImpl.mQSLogger;
                        String str4 = qSTileImpl.mTileSpec;
                        int i4 = message.arg1;
                        LogBuffer logBuffer3 = qSLogger3.buffer;
                        LogMessage logMessageObtain3 = logBuffer3.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(5), null);
                        ((LogMessageImpl) logMessageObtain3).str1 = str4;
                        ((LogMessageImpl) logMessageObtain3).int1 = i4;
                        logBuffer3.commit(logMessageObtain3);
                        qSTileImpl.handleLongClick((Expandable) message.obj);
                        return;
                    }
                    if (i == 5) {
                        qSTileImpl.handleRefreshState(message.obj);
                        return;
                    }
                    if (i == 6) {
                        qSTileImpl.handleUserSwitch(message.arg1);
                        return;
                    }
                    if (i == 7) {
                        qSTileImpl.handleDestroy();
                        return;
                    }
                    if (i == 10) {
                        Object obj = message.obj;
                        if (message.arg1 == 0) {
                            z = false;
                        }
                        QSTileImpl.m2534$$Nest$mhandleSetListeningInternal(qSTileImpl, obj, z);
                        return;
                    }
                    if (i == 11) {
                        qSTileImpl.handleStale();
                    } else if (i == 12) {
                        qSTileImpl.handleInitialize();
                    } else {
                        throw new IllegalArgumentException("Unknown msg: " + message.what);
                    }
                } catch (Throwable th) {
                    th = th;
                    str = "Unknown msg: ";
                    Log.w(qSTileImpl.TAG, AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Error in ", str), th);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResourceIcon extends QSTile.Icon {
        public static final SparseArray ICONS = new SparseArray();
        public int mResId;

        public static synchronized QSTile.Icon get(int i) {
            QSTile.Icon icon;
            SparseArray sparseArray = ICONS;
            QSTile.Icon icon2 = (QSTile.Icon) sparseArray.get(i);
            icon = icon2;
            if (icon2 == null) {
                ResourceIcon resourceIcon = new ResourceIcon();
                resourceIcon.mResId = i;
                VarHandle.storeStoreFence();
                sparseArray.put(i, resourceIcon);
                icon = resourceIcon;
            }
            return icon;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ResourceIcon) && ((ResourceIcon) obj).mResId == this.mResId;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getDrawable(Context context) {
            return context.getDrawable(this.mResId);
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getInvisibleDrawable(Context context) {
            return context.getDrawable(this.mResId);
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final String toString() {
            return String.format("ResourceIcon[resId=0x%08x]", Integer.valueOf(this.mResId));
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleSetListeningInternal, reason: not valid java name */
    public static void m2534$$Nest$mhandleSetListeningInternal(QSTileImpl qSTileImpl, Object obj, boolean z) {
        Handler handler = qSTileImpl.mUiHandler;
        String str = qSTileImpl.TAG;
        boolean z2 = qSTileImpl.DEBUG;
        if (z) {
            if (qSTileImpl.mListeners.add(obj) && qSTileImpl.mListeners.size() == 1) {
                if (z2) {
                    Log.d(str, "handleSetListening true");
                }
                qSTileImpl.handleSetListening(z);
                QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda0 = new QSTileImpl$$ExternalSyntheticLambda0(2);
                qSTileImpl$$ExternalSyntheticLambda0.f$0 = qSTileImpl;
                VarHandle.storeStoreFence();
                handler.post(qSTileImpl$$ExternalSyntheticLambda0);
            }
        } else if (qSTileImpl.mListeners.remove(obj) && qSTileImpl.mListeners.size() == 0) {
            if (z2) {
                Log.d(str, "handleSetListening false");
            }
            qSTileImpl.handleSetListening(z);
            QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda02 = new QSTileImpl$$ExternalSyntheticLambda0(3);
            qSTileImpl$$ExternalSyntheticLambda02.f$0 = qSTileImpl;
            VarHandle.storeStoreFence();
            handler.post(qSTileImpl$$ExternalSyntheticLambda02);
        }
        Iterator it = qSTileImpl.mListeners.iterator();
        while (it.hasNext()) {
            if (SideLabelTileLayout.class.equals(it.next().getClass())) {
                qSTileImpl.mIsFullQs = 1;
                return;
            }
        }
        qSTileImpl.mIsFullQs = 0;
    }

    public QSTileImpl(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.mCurrentTileUser = atomicInteger;
        this.mHost = qSHostAdapter;
        this.mContext = qSHostAdapter.context;
        this.mInstanceId = qsEventLoggerImpl.sequence.newInstanceId();
        this.mUiEventLogger = qsEventLoggerImpl;
        this.mUiHandler = handler;
        this.mHandler = new H(looper);
        this.mFalsingManager = falsingManager;
        this.mQSLogger = qSLogger;
        this.mMetricsLogger = metricsLogger;
        this.mStatusBarStateController = statusBarStateController;
        this.mActivityStarter = activityStarter;
        atomicInteger.set(qSHostAdapter.getUserId());
        this.mState = newTileState();
        QSTile.State stateNewTileState = newTileState();
        this.mTmpState = stateNewTileState;
        QSTile.State state = this.mState;
        String str = this.mTileSpec;
        state.spec = str;
        stateNewTileState.spec = str;
        QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda0 = new QSTileImpl$$ExternalSyntheticLambda0(0);
        qSTileImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(qSTileImpl$$ExternalSyntheticLambda0);
    }

    public static DrawableIconWithRes maybeLoadResourceIcon(int i, Context context) {
        return new DrawableIconWithRes(i, context.getDrawable(i));
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void addCallback(QSTile.Callback callback) {
        this.mHandler.obtainMessage(1, callback).sendToTarget();
    }

    public final void checkIfRestrictionEnforcedByAdminOnly(QSTile.State state, String str) {
        Context context = this.mContext;
        QSHostAdapter qSHostAdapter = this.mHost;
        RestrictedLockUtils.EnforcedAdmin enforcedAdminCheckIfRestrictionEnforced = RestrictedLockUtilsInternal.checkIfRestrictionEnforced(context, str, qSHostAdapter.getUserId());
        if (enforcedAdminCheckIfRestrictionEnforced == null || RestrictedLockUtilsInternal.hasBaseUserRestriction(this.mContext, str, qSHostAdapter.getUserId())) {
            state.disabledByPolicy = false;
            this.mEnforcedAdmin = null;
        } else {
            state.disabledByPolicy = true;
            this.mEnforcedAdmin = enforcedAdminCheckIfRestrictionEnforced;
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void click(Expandable expandable) {
        MetricsLogger metricsLogger = this.mMetricsLogger;
        LogMaker type = new LogMaker(925).setType(4);
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        metricsLogger.write(populate(type.addTaggedData(1592, Integer.valueOf(statusBarStateController.getState()))));
        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_ACTION_CLICK, 0, getMetricsSpec(), this.mInstanceId);
        int i = this.mClickEventId;
        this.mClickEventId = i + 1;
        String str = this.mTileSpec;
        int state = statusBarStateController.getState();
        int i2 = this.mState.state;
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(11), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = i;
        logMessageImpl.str2 = StatusBarState.toString(state);
        logMessageImpl.str3 = QSLogger.toStateString(i2);
        logBuffer.commit(logMessageObtain);
        if (this.mFalsingManager.isFalseTap(1)) {
            return;
        }
        this.mHandler.obtainMessage(2, i, 0, expandable).sendToTarget();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void destroy() {
        this.mIsDestroyed.set(true);
        this.mHandler.sendEmptyMessage(7);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print(getClass().getSimpleName().concat(":"));
        printWriter.print("    ");
        printWriter.println(this.mState.toString());
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final int getCurrentTileUser() {
        return this.mCurrentTileUser.get();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final InstanceId getInstanceId() {
        return this.mInstanceId;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    public abstract Intent getLongClickIntent();

    @Override // com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public String getMetricsSpec() {
        return this.mTileSpec;
    }

    public long getStaleTimeout() {
        return 600000L;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final QSTile.State getState() {
        return this.mState;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public abstract CharSequence getTileLabel();

    @Override // com.android.systemui.plugins.qs.QSTile
    public final String getTileSpec() {
        return this.mTileSpec;
    }

    public abstract void handleClick(Expandable expandable);

    public void handleDestroy() {
        String str = this.mTileSpec;
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = "Handle destroy";
        logBuffer.commit(logMessageObtain);
        if (this.mListeners.size() != 0) {
            handleSetListening(false);
            this.mListeners.clear();
        }
        this.mCallbacks.clear();
        this.mHandler.removeCallbacksAndMessages(null);
        QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda0 = new QSTileImpl$$ExternalSyntheticLambda0(1);
        qSTileImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(qSTileImpl$$ExternalSyntheticLambda0);
    }

    public void handleLongClick(Expandable expandable) {
        this.mActivityStarter.postStartActivityDismissingKeyguard(getLongClickIntent(), 0, expandable != null ? expandable.activityTransitionController(32, null, null, true) : null);
    }

    public final void handleRefreshState(Object obj) {
        handleUpdateState(this.mTmpState, obj);
        boolean zCopyTo = this.mTmpState.copyTo(this.mState);
        if (this.mReadyState == 1) {
            this.mReadyState = 2;
            zCopyTo = true;
        }
        if (zCopyTo) {
            QSLogger qSLogger = this.mQSLogger;
            String str = this.mTileSpec;
            QSTile.State state = this.mState;
            LogBuffer logBuffer = qSLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.VERBOSE, new QSLogger$$ExternalSyntheticLambda0(17), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            CharSequence charSequence = state.label;
            logMessageImpl.str2 = charSequence != null ? charSequence.toString() : null;
            QSTile.Icon icon = state.icon;
            logMessageImpl.str3 = icon != null ? icon.toString() : null;
            logMessageImpl.int1 = state.state;
            logBuffer.commit(logMessageObtain);
            if (!this.mCallbacks.isEmpty()) {
                for (int i = 0; i < this.mCallbacks.size(); i++) {
                    ((QSTile.Callback) this.mCallbacks.valueAt(i)).onStateChanged(this.mState);
                }
            }
        }
        this.mHandler.removeMessages(11);
        this.mHandler.sendEmptyMessageDelayed(11, getStaleTimeout());
        setListening(this.mStaleListener, false);
    }

    public void handleSecondaryClick(Expandable expandable) {
        handleClick(expandable);
    }

    public void handleSetListening(boolean z) {
        String str = this.mTileSpec;
        if (str != null) {
            LogBuffer logBuffer = this.mQSLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.VERBOSE, new QSLogger$$ExternalSyntheticLambda0(7), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = z;
            logMessageImpl.str1 = str;
            logBuffer.commit(logMessageObtain);
        }
    }

    public void handleStale() {
        if (this.mListeners.isEmpty()) {
            setListening(this.mStaleListener, true);
        } else {
            refreshState();
        }
    }

    public abstract void handleUpdateState(QSTile.State state, Object obj);

    public void handleUserSwitch(int i) {
        handleRefreshState(null);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public boolean isAvailable() {
        return !(this instanceof ModesDndTile);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isDestroyed() {
        return this.mIsDestroyed.get();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isListening() {
        return this.mLifecycle.state.isAtLeast(Lifecycle.State.RESUMED);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isTileReady() {
        return this.mReadyState == 2;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void longClick(Expandable expandable) {
        MetricsLogger metricsLogger = this.mMetricsLogger;
        LogMaker type = new LogMaker(366).setType(4);
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        metricsLogger.write(populate(type.addTaggedData(1592, Integer.valueOf(statusBarStateController.getState()))));
        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_ACTION_LONG_PRESS, 0, getMetricsSpec(), this.mInstanceId);
        int i = this.mClickEventId;
        this.mClickEventId = i + 1;
        String str = this.mTileSpec;
        int state = statusBarStateController.getState();
        int i2 = this.mState.state;
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(18), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = i;
        logMessageImpl.str2 = StatusBarState.toString(state);
        logMessageImpl.str3 = QSLogger.toStateString(i2);
        logBuffer.commit(logMessageObtain);
        if (this.mFalsingManager.isFalseLongTap(1)) {
            return;
        }
        this.mHandler.obtainMessage(4, i, 0, expandable).sendToTarget();
    }

    public abstract QSTile.State newTileState();

    public void onPowerSaveChanged(boolean z) {
        refreshState();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public LogMaker populate(LogMaker logMaker) {
        QSTile.State state = this.mState;
        if (state instanceof QSTile.BooleanState) {
            logMaker.addTaggedData(928, Integer.valueOf(((QSTile.BooleanState) state).value ? 1 : 0));
        }
        return logMaker.setSubtype(getMetricsCategory()).addTaggedData(1593, Integer.valueOf(this.mIsFullQs)).addTaggedData(927, Integer.valueOf(this.mHost.getSpecs().indexOf(this.mTileSpec)));
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void refreshState() {
        refreshState(null);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallback(QSTile.Callback callback) {
        this.mHandler.obtainMessage(9, callback).sendToTarget();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallbacks() {
        this.mHandler.sendEmptyMessage(8);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void secondaryClick(Expandable expandable) {
        MetricsLogger metricsLogger = this.mMetricsLogger;
        LogMaker type = new LogMaker(926).setType(4);
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        metricsLogger.write(populate(type.addTaggedData(1592, Integer.valueOf(statusBarStateController.getState()))));
        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_ACTION_SECONDARY_CLICK, 0, getMetricsSpec(), this.mInstanceId);
        int i = this.mClickEventId;
        this.mClickEventId = i + 1;
        String str = this.mTileSpec;
        int state = statusBarStateController.getState();
        int i2 = this.mState.state;
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = i;
        logMessageImpl.str2 = StatusBarState.toString(state);
        logMessageImpl.str3 = QSLogger.toStateString(i2);
        logBuffer.commit(logMessageObtain);
        if (this.mFalsingManager.isFalseTap(1)) {
            return;
        }
        this.mHandler.obtainMessage(3, i, 0, expandable).sendToTarget();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void setListening(Object obj, boolean z) {
        this.mHandler.obtainMessage(10, z ? 1 : 0, 0, obj).sendToTarget();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void setTileSpec(String str) {
        this.mTileSpec = str;
        this.mState.spec = str;
        this.mTmpState.spec = str;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void userSwitch(int i) {
        this.mCurrentTileUser.set(i);
        H h = this.mHandler;
        h.obtainMessage(6, i, 0).sendToTarget();
        h.sendEmptyMessage(11);
    }

    public final void refreshState(Object obj) {
        this.mHandler.obtainMessage(5, obj).sendToTarget();
    }

    public void handleInitialize() {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void setDetailListening(boolean z) {
    }
}
