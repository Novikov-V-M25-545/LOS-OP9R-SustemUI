package com.android.systemui.common.usagestats.data.repository;

import android.app.usage.UsageEvents;
import android.app.usage.UsageEventsQuery;
import android.app.usage.UsageStatsManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.common.usagestats.data.model.UsageStatsQuery;
import com.android.systemui.common.usagestats.shared.model.ActivityEventModel;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UsageStatsRepositoryImpl {
    public final CoroutineContext bgContext;
    public final UsageStatsManager usageStatsManager;

    /* JADX INFO: renamed from: com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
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
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UsageStatsRepositoryImpl.this.queryActivityEvents(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UsageStatsQuery $query;
        int label;
        final /* synthetic */ UsageStatsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UsageStatsQuery usageStatsQuery, UsageStatsRepositoryImpl usageStatsRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$query = usageStatsQuery;
            this.this$0 = usageStatsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$query, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UsageStatsQuery usageStatsQuery = this.$query;
            UsageEventsQuery.Builder builder = new UsageEventsQuery.Builder(usageStatsQuery.startTime, usageStatsQuery.endTime);
            UsageStatsQuery usageStatsQuery2 = this.$query;
            builder.setUserId(usageStatsQuery2.user.getIdentifier());
            builder.setEventTypes(new int[]{1, 2, 23, 24});
            if (!usageStatsQuery2.packageNames.isEmpty()) {
                String[] strArr = (String[]) usageStatsQuery2.packageNames.toArray(new String[0]);
                builder.setPackageNames((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            UsageEvents usageEventsQueryEvents = this.this$0.usageStatsManager.queryEvents(builder.build());
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (usageEventsQueryEvents != null) {
                UsageEvents.Event event = new UsageEvents.Event();
                while (usageEventsQueryEvents.getNextEvent(event)) {
                    int eventType = event.getEventType();
                    ActivityEventModel.Lifecycle lifecycle = eventType != 1 ? eventType != 2 ? eventType != 23 ? eventType != 24 ? ActivityEventModel.Lifecycle.UNKNOWN : ActivityEventModel.Lifecycle.DESTROYED : ActivityEventModel.Lifecycle.STOPPED : ActivityEventModel.Lifecycle.PAUSED : ActivityEventModel.Lifecycle.RESUMED;
                    int instanceId = event.getInstanceId();
                    String packageName = event.getPackageName();
                    long timeStamp = event.getTimeStamp();
                    ActivityEventModel activityEventModel = new ActivityEventModel();
                    activityEventModel.instanceId = instanceId;
                    activityEventModel.packageName = packageName;
                    activityEventModel.lifecycle = lifecycle;
                    activityEventModel.timestamp = timeStamp;
                    VarHandle.storeStoreFence();
                    listBuilderCreateListBuilder.add(activityEventModel);
                }
            }
            return listBuilderCreateListBuilder.build();
        }
    }

    public UsageStatsRepositoryImpl(CoroutineContext coroutineContext, UsageStatsManager usageStatsManager) {
        this.bgContext = coroutineContext;
        this.usageStatsManager = usageStatsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryActivityEvents(com.android.systemui.common.usagestats.data.model.UsageStatsQuery r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1 r0 = (com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1 r0 = new com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L47
            if (r2 != r3) goto L3f
            java.lang.Object r6 = r0.L$5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$4
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$3
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$2
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.common.usagestats.data.model.UsageStatsQuery r6 = (com.android.systemui.common.usagestats.data.model.UsageStatsQuery) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L95
            goto L83
        L3f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r8 = "UsageStatsRepository#queryActivityEvents"
            kotlin.coroutines.CoroutineContext r2 = r6.bgContext
            com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$2 r4 = new com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$2
            r5 = 0
            r4.<init>(r7, r6, r5)
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto L65
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> L95
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> L95
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto L65
            r6.beginCoroutineTrace(r8)     // Catch: java.lang.Throwable -> L95
        L65:
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L95
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L95
            r0.L$2 = r5     // Catch: java.lang.Throwable -> L95
            r0.L$3 = r5     // Catch: java.lang.Throwable -> L95
            r0.L$4 = r5     // Catch: java.lang.Throwable -> L95
            r0.L$5 = r5     // Catch: java.lang.Throwable -> L95
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L95
            r0.I$1 = r6     // Catch: java.lang.Throwable -> L95
            r0.I$2 = r6     // Catch: java.lang.Throwable -> L95
            r0.I$3 = r6     // Catch: java.lang.Throwable -> L95
            r0.label = r3     // Catch: java.lang.Throwable -> L95
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)     // Catch: java.lang.Throwable -> L95
            if (r8 != r1) goto L83
            return r1
        L83:
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r6 == 0) goto L94
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r6 = r6.get()
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6
            if (r6 == 0) goto L94
            r6.endCoroutineTrace()
        L94:
            return r8
        L95:
            r6 = move-exception
            boolean r7 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r7 == 0) goto La7
            com.android.app.tracing.coroutines.TraceDataThreadLocal r7 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r7 = r7.get()
            com.android.app.tracing.coroutines.TraceStorage r7 = (com.android.app.tracing.coroutines.TraceStorage) r7
            if (r7 == 0) goto La7
            r7.endCoroutineTrace()
        La7:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl.queryActivityEvents(com.android.systemui.common.usagestats.data.model.UsageStatsQuery, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
