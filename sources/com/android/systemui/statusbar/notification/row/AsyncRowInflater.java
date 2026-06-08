package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator;
import com.android.systemui.statusbar.notification.row.RowInflaterTask;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AsyncRowInflater {
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher inflationCoroutineDispatcher;
    public final CoroutineDispatcher mainCoroutineDispatcher;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnInflateFinishedListener {
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.AsyncRowInflater$inflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ BasicRowInflater $inflater;
        final /* synthetic */ OnInflateFinishedListener $listener;
        final /* synthetic */ ViewGroup $parent;
        final /* synthetic */ int $resId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.AsyncRowInflater$inflate$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03671 extends SuspendLambda implements Function2 {
            final /* synthetic */ BasicRowInflater $inflater;
            final /* synthetic */ OnInflateFinishedListener $listener;
            final /* synthetic */ ViewGroup $parent;
            final /* synthetic */ int $resId;
            final /* synthetic */ View $view;
            int label;
            final /* synthetic */ AsyncRowInflater this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03671(View view, BasicRowInflater basicRowInflater, int i, ViewGroup viewGroup, AsyncRowInflater asyncRowInflater, OnInflateFinishedListener onInflateFinishedListener, Continuation continuation) {
                super(2, continuation);
                this.$view = view;
                this.$inflater = basicRowInflater;
                this.$resId = i;
                this.$parent = viewGroup;
                this.this$0 = asyncRowInflater;
                this.$listener = onInflateFinishedListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03671(this.$view, this.$inflater, this.$resId, this.$parent, this.this$0, this.$listener, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C03671 c03671 = (C03671) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c03671.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                View viewInflate = this.$view;
                if (viewInflate == null) {
                    viewInflate = this.$inflater.inflate(this.$resId, this.$parent, false);
                }
                String str = BundleCoordinator.debugBundleAppName;
                this.this$0.getClass();
                OnInflateFinishedListener onInflateFinishedListener = this.$listener;
                viewInflate.getClass();
                RowInflaterTask rowInflaterTask = (RowInflaterTask) onInflateFinishedListener;
                rowInflaterTask.getClass();
                ((SystemClockImpl) rowInflaterTask.mSystemClock).getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - rowInflaterTask.mInflateStartTimeMs;
                NotificationEntry notificationEntry = rowInflaterTask.mEntry;
                if (notificationEntry != null) {
                    RowInflaterTaskLogger rowInflaterTaskLogger = rowInflaterTask.mLogger;
                    boolean z = rowInflaterTask.mCancelled;
                    LogBuffer logBuffer = rowInflaterTaskLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("RowInflaterTask", LogLevel.DEBUG, new RowInflaterTaskLogger$$ExternalSyntheticLambda0(2), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
                    logMessageImpl.long1 = jElapsedRealtime;
                    logMessageImpl.bool1 = z;
                    logBuffer.commit(logMessageObtain);
                    if (!rowInflaterTask.mCancelled) {
                        try {
                            rowInflaterTask.mEntry.mRunningTask = null;
                            rowInflaterTask.mListener.onInflationFinished((ExpandableNotificationRow) viewInflate);
                        } catch (Throwable th) {
                            if (rowInflaterTask.mInflateOrigin != null) {
                                Log.e("RowInflaterTask", "Error in inflation finished listener: " + th, rowInflaterTask.mInflateOrigin);
                                th.addSuppressed(rowInflaterTask.mInflateOrigin);
                            }
                            throw th;
                        }
                    }
                } else if (rowInflaterTask.mBundleEntry != null && !rowInflaterTask.mCancelled) {
                    rowInflaterTask.mListener.onInflationFinished((ExpandableNotificationRow) viewInflate);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BasicRowInflater basicRowInflater, int i, ViewGroup viewGroup, OnInflateFinishedListener onInflateFinishedListener, Continuation continuation) {
            super(2, continuation);
            this.$inflater = basicRowInflater;
            this.$resId = i;
            this.$parent = viewGroup;
            this.$listener = onInflateFinishedListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AsyncRowInflater.this.new AnonymousClass1(this.$inflater, this.$resId, this.$parent, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View viewInflate;
            TraceStorage traceStorage;
            TraceStorage traceStorage2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        String str = BundleCoordinator.debugBundleAppName;
                        AsyncRowInflater.this.getClass();
                        viewInflate = this.$inflater.inflate(this.$resId, this.$parent, false);
                    } catch (RuntimeException e) {
                        AsyncRowInflater.this.getClass();
                        Log.w("AsyncRowInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e);
                        viewInflate = null;
                    }
                    AsyncRowInflater asyncRowInflater = AsyncRowInflater.this;
                    CoroutineDispatcher coroutineDispatcher = asyncRowInflater.mainCoroutineDispatcher;
                    C03671 c03671 = new C03671(viewInflate, this.$inflater, this.$resId, this.$parent, asyncRowInflater, this.$listener, null);
                    if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                        traceStorage.beginCoroutineTrace("AsyncRowInflater-ui");
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineDispatcher, c03671, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (DebugSysProps.coroutineTracingEnabled && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                    traceStorage2.endCoroutineTrace();
                }
                return Unit.INSTANCE;
            } finally {
            }
        }
    }

    public AsyncRowInflater(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        this.applicationScope = coroutineScope;
        this.mainCoroutineDispatcher = coroutineDispatcher;
        this.inflationCoroutineDispatcher = coroutineDispatcher2;
    }

    public final void inflate(Context context, RowInflaterTask.RowAsyncLayoutFactory rowAsyncLayoutFactory, ViewGroup viewGroup, RowInflaterTask rowInflaterTask) {
        BasicRowInflater basicRowInflater = new BasicRowInflater(context);
        basicRowInflater.setFactory2(rowAsyncLayoutFactory);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "AsyncRowInflater-bg", this.inflationCoroutineDispatcher, null, new AnonymousClass1(basicRowInflater, R.layout.status_bar_notification_row, viewGroup, rowInflaterTask, null), 4);
    }
}
