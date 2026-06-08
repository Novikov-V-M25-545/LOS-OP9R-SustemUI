package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.row.AsyncRowInflater;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RowInflaterTask implements InflationTask, AsyncRowInflater.OnInflateFinishedListener {
    public final AsyncRowInflater mAsyncRowInflater;
    public BundleEntry mBundleEntry;
    public boolean mCancelled;
    public NotificationEntry mEntry;
    public Throwable mInflateOrigin;
    public long mInflateStartTimeMs;
    public RowInflationFinishedListener mListener;
    public final RowInflaterTaskLogger mLogger;
    public final SystemClock mSystemClock;
    public UserTracker mUserTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class RowAsyncLayoutFactory implements LayoutInflater.Factory2 {
        public NotificationEntry mEntry = null;
        public RowInflaterTaskLogger mLogger;
        public SystemClock mSystemClock;
        public UserHandle mTargetUser;

        public RowAsyncLayoutFactory(SystemClock systemClock, RowInflaterTaskLogger rowInflaterTaskLogger, UserHandle userHandle) {
            this.mSystemClock = systemClock;
            this.mLogger = rowInflaterTaskLogger;
            this.mTargetUser = userHandle;
        }

        @Override // android.view.LayoutInflater.Factory
        public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return null;
        }

        @Override // android.view.LayoutInflater.Factory2
        public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            if (!str.equals(ExpandableNotificationRow.class.getName())) {
                return null;
            }
            ((SystemClockImpl) this.mSystemClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            ExpandableNotificationRow expandableNotificationRow = new ExpandableNotificationRow(context, attributeSet, this.mTargetUser);
            ((SystemClockImpl) this.mSystemClock).getClass();
            long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime() - jElapsedRealtime;
            NotificationEntry notificationEntry = this.mEntry;
            if (notificationEntry != null) {
                LogBuffer logBuffer = this.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("RowInflaterTask", LogLevel.DEBUG, new RowInflaterTaskLogger$$ExternalSyntheticLambda0(0), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
                logMessageImpl.long1 = jElapsedRealtime2;
                logBuffer.commit(logMessageObtain);
            }
            return expandableNotificationRow;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface RowInflationFinishedListener {
        void onInflationFinished(ExpandableNotificationRow expandableNotificationRow);
    }

    public RowInflaterTask(SystemClock systemClock, RowInflaterTaskLogger rowInflaterTaskLogger, UserTracker userTracker, AsyncRowInflater asyncRowInflater) {
        this.mSystemClock = systemClock;
        this.mLogger = rowInflaterTaskLogger;
        this.mUserTracker = userTracker;
        this.mAsyncRowInflater = asyncRowInflater;
    }

    @Override // com.android.systemui.statusbar.InflationTask
    public final void abort() {
        this.mCancelled = true;
    }

    public void inflate(Context context, ViewGroup viewGroup, NotificationEntry notificationEntry, Executor executor, RowInflationFinishedListener rowInflationFinishedListener) {
        this.mInflateOrigin = new Throwable("inflate requested here");
        this.mListener = rowInflationFinishedListener;
        RowAsyncLayoutFactory rowAsyncLayoutFactoryMakeRowFactory = makeRowFactory(notificationEntry);
        this.mEntry = notificationEntry;
        InflationTask inflationTask = notificationEntry.mRunningTask;
        if (inflationTask != null) {
            inflationTask.abort();
            notificationEntry.mRunningTask = null;
        }
        notificationEntry.mRunningTask = this;
        LogBuffer logBuffer = this.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("RowInflaterTask", LogLevel.DEBUG, new RowInflaterTaskLogger$$ExternalSyntheticLambda0(1), null);
        ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
        ((SystemClockImpl) this.mSystemClock).getClass();
        this.mInflateStartTimeMs = android.os.SystemClock.elapsedRealtime();
        this.mAsyncRowInflater.inflate(context, rowAsyncLayoutFactoryMakeRowFactory, viewGroup, this);
    }

    public ExpandableNotificationRow inflateSynchronously(Context context, ViewGroup viewGroup, PipelineEntry pipelineEntry) {
        BasicRowInflater basicRowInflater = new BasicRowInflater(context);
        basicRowInflater.setFactory2(makeRowFactory(pipelineEntry));
        return (ExpandableNotificationRow) basicRowInflater.inflate(R.layout.status_bar_notification_row, viewGroup, false);
    }

    public final RowAsyncLayoutFactory makeRowFactory(PipelineEntry pipelineEntry) {
        UserTracker userTracker = this.mUserTracker;
        boolean z = pipelineEntry instanceof NotificationEntry;
        RowInflaterTaskLogger rowInflaterTaskLogger = this.mLogger;
        SystemClock systemClock = this.mSystemClock;
        if (!z) {
            if (pipelineEntry instanceof BundleEntry) {
                return new RowAsyncLayoutFactory(systemClock, rowInflaterTaskLogger, ((UserTrackerImpl) userTracker).getUserHandle());
            }
            throw new IllegalArgumentException("Entry must be either NotificationEntry or BundleEntry");
        }
        UserHandle userHandle = ((UserTrackerImpl) userTracker).getUserHandle();
        RowAsyncLayoutFactory rowAsyncLayoutFactory = new RowAsyncLayoutFactory();
        rowAsyncLayoutFactory.mEntry = (NotificationEntry) pipelineEntry;
        rowAsyncLayoutFactory.mSystemClock = systemClock;
        rowAsyncLayoutFactory.mLogger = rowInflaterTaskLogger;
        rowAsyncLayoutFactory.mTargetUser = userHandle;
        VarHandle.storeStoreFence();
        return rowAsyncLayoutFactory;
    }
}
