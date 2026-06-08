package com.android.systemui.activity.data.repository;

import android.app.ActivityManager;
import com.android.systemui.activity.data.model.AppVisibilityModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityManagerRepositoryImpl {
    public final ActivityManager activityManager;
    public final CoroutineContext backgroundContext;
    public final SystemClock systemClock;

    /* JADX INFO: renamed from: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createAppVisibilityFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $identifyingLogTag;
        final /* synthetic */ Logger $logger;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Logger logger, String str, Continuation continuation) {
            super(3, continuation);
            this.$logger = logger;
            this.$identifyingLogTag = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = ActivityManagerRepositoryImpl.this.new AnonymousClass1(this.$logger, this.$identifyingLogTag, (Continuation) obj3);
            anonymousClass1.L$0 = (AppVisibilityModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AppVisibilityModel appVisibilityModel = (AppVisibilityModel) this.L$0;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                Long l = appVisibilityModel.lastAppVisibleTime;
                appVisibilityModel.getClass();
                return new AppVisibilityModel(false, l);
            }
            ((SystemClockImpl) ActivityManagerRepositoryImpl.this.systemClock).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Logger logger = this.$logger;
            ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1(1);
            String str = this.$identifyingLogTag;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1, null);
            logMessageObtain.setStr1(str);
            logMessageObtain.setLong1(jCurrentTimeMillis);
            logger.getBuffer().commit(logMessageObtain);
            return new AppVisibilityModel(true, new Long(jCurrentTimeMillis));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05751 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $creationUid;
        final /* synthetic */ String $identifyingLogTag;
        final /* synthetic */ Logger $logger;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ActivityManagerRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05751(int i, ActivityManagerRepositoryImpl activityManagerRepositoryImpl, Logger logger, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = activityManagerRepositoryImpl;
            this.$logger = logger;
            this.$creationUid = i;
            this.$identifyingLogTag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C05751 c05751 = new C05751(this.$creationUid, this.this$0, this.$logger, this.$identifyingLogTag, continuation);
            c05751.L$0 = obj;
            return c05751;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05751) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = this.$creationUid;
                ActivityManagerRepositoryImpl activityManagerRepositoryImpl = this.this$0;
                Logger logger = this.$logger;
                String str = this.$identifyingLogTag;
                ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1();
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$creationUid = i2;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.this$0 = activityManagerRepositoryImpl;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$logger = logger;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$identifyingLogTag = str;
                VarHandle.storeStoreFence();
                try {
                    activityManagerRepositoryImpl.activityManager.addOnUidImportanceListener(activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1, 100);
                } catch (SecurityException e) {
                    Logger logger2 = this.$logger;
                    ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1(0);
                    String str2 = this.$identifyingLogTag;
                    LogMessage logMessageObtain = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.ERROR, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1, e);
                    ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain, str2, logger2, logMessageObtain);
                }
                ActivityManagerRepositoryImpl activityManagerRepositoryImpl2 = this.this$0;
                ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda2 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda2 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda2();
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda2.f$0 = activityManagerRepositoryImpl2;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda2.f$1 = activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $creationUid;
        final /* synthetic */ String $identifyingLogTag;
        final /* synthetic */ Logger $logger;
        private /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        final /* synthetic */ ActivityManagerRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, ActivityManagerRepositoryImpl activityManagerRepositoryImpl, Logger logger, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = activityManagerRepositoryImpl;
            this.$creationUid = i;
            this.$logger = logger;
            this.$identifyingLogTag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$creationUid, this.this$0, this.$logger, this.$identifyingLogTag, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
        
            if (r11 == r1) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
        
            if (r0.emit(r12, r11) != r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x009c, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v10 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r11.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L29
                if (r2 == r4) goto L22
                if (r2 != r3) goto L1a
                java.lang.Object r11 = r11.L$1
                java.lang.SecurityException r11 = (java.lang.SecurityException) r11
                kotlin.ResultKt.throwOnFailure(r12)
                goto L9d
            L1a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L22:
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.SecurityException -> L27
                goto L9d
            L27:
                r12 = move-exception
                goto L73
            L29:
                kotlin.ResultKt.throwOnFailure(r12)
                com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl r12 = r11.this$0     // Catch: java.lang.SecurityException -> L27
                android.app.ActivityManager r12 = r12.activityManager     // Catch: java.lang.SecurityException -> L27
                int r2 = r11.$creationUid     // Catch: java.lang.SecurityException -> L27
                int r12 = r12.getUidImportance(r2)     // Catch: java.lang.SecurityException -> L27
                r2 = 100
                if (r12 > r2) goto L3c
                r12 = r4
                goto L3d
            L3c:
                r12 = 0
            L3d:
                com.android.systemui.log.core.Logger r2 = r11.$logger     // Catch: java.lang.SecurityException -> L27
                com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 r6 = new com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1     // Catch: java.lang.SecurityException -> L27
                r7 = 3
                r6.<init>(r7)     // Catch: java.lang.SecurityException -> L27
                java.lang.String r7 = r11.$identifyingLogTag     // Catch: java.lang.SecurityException -> L27
                com.android.systemui.log.core.LogLevel r8 = com.android.systemui.log.core.LogLevel.DEBUG     // Catch: java.lang.SecurityException -> L27
                com.android.systemui.log.core.MessageBuffer r9 = r2.getBuffer()     // Catch: java.lang.SecurityException -> L27
                java.lang.String r10 = r2.getTag()     // Catch: java.lang.SecurityException -> L27
                com.android.systemui.log.core.LogMessage r6 = r9.obtain(r10, r8, r6, r5)     // Catch: java.lang.SecurityException -> L27
                r6.setStr1(r7)     // Catch: java.lang.SecurityException -> L27
                r6.setBool1(r12)     // Catch: java.lang.SecurityException -> L27
                com.android.systemui.log.core.MessageBuffer r2 = r2.getBuffer()     // Catch: java.lang.SecurityException -> L27
                r2.commit(r6)     // Catch: java.lang.SecurityException -> L27
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.SecurityException -> L27
                r11.L$0 = r0     // Catch: java.lang.SecurityException -> L27
                r11.Z$0 = r12     // Catch: java.lang.SecurityException -> L27
                r11.label = r4     // Catch: java.lang.SecurityException -> L27
                java.lang.Object r11 = r0.emit(r2, r11)     // Catch: java.lang.SecurityException -> L27
                if (r11 != r1) goto L9d
                goto L9c
            L73:
                com.android.systemui.log.core.Logger r2 = r11.$logger
                com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 r4 = new com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1
                r6 = 4
                r4.<init>(r6)
                java.lang.String r6 = r11.$identifyingLogTag
                com.android.systemui.log.core.LogLevel r7 = com.android.systemui.log.core.LogLevel.ERROR
                com.android.systemui.log.core.MessageBuffer r8 = r2.getBuffer()
                java.lang.String r9 = r2.getTag()
                com.android.systemui.log.core.LogMessage r12 = r8.obtain(r9, r7, r4, r12)
                com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(r12, r6, r2, r12)
                java.lang.Boolean r12 = java.lang.Boolean.FALSE
                r11.L$0 = r5
                r11.L$1 = r5
                r11.label = r3
                java.lang.Object r11 = r0.emit(r12, r11)
                if (r11 != r1) goto L9d
            L9c:
                return r1
            L9d:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ActivityManagerRepositoryImpl(CoroutineContext coroutineContext, SystemClock systemClock, ActivityManager activityManager) {
        this.backgroundContext = coroutineContext;
        this.systemClock = systemClock;
        this.activityManager = activityManager;
    }

    public final Flow createAppVisibilityFlow(int i, Logger logger, String str) {
        return FlowKt.distinctUntilChanged(FlowKt.runningFold(FlowKt.distinctUntilChanged(createIsAppVisibleFlow(i, logger, str)), new AppVisibilityModel(false, null), new AnonymousClass1(logger, str, null)));
    }

    public final Flow createIsAppVisibleFlow(int i, Logger logger, String str) {
        return FlowKt.flowOn(FlowKt.onStart(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new C05751(i, this, logger, str, null))), new AnonymousClass2(i, this, logger, str, null)), this.backgroundContext);
    }
}
