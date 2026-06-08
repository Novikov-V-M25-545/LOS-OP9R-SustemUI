package com.android.systemui.communal.domain.interactor;

import android.app.DreamManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.common.usagestats.domain.UsageStatsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.util.kotlin.SuspendKt;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetTrampolineInteractor {
    public final ActivityStarter activityStarter;
    public final CoroutineScope bgScope;
    public final DreamManager dreamManager;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final Logger logger;
    public final SystemClock systemClock;
    public final TaskStackChangeListeners taskStackChangeListeners;
    public final UsageStatsInteractor usageStatsInteractor;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return WidgetTrampolineInteractor.this.waitForActivityStartAndDismissKeyguard(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ WidgetTrampolineInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = widgetTrampolineInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.dreamManager.stopDream();
                return Unit.INSTANCE;
            }
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
            CoroutineTracingKt.launchTraced$default(widgetTrampolineInteractor.bgScope, null, null, null, new AnonymousClass1(widgetTrampolineInteractor, null), 7);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06251 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C06251(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return WidgetTrampolineInteractor.this.waitForActivityStartWhileOnHub(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06262 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $startTime;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
                super(1, continuation);
                this.this$0 = widgetTrampolineInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
                    this.label = 1;
                    widgetTrampolineInteractor.getClass();
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1 = new WidgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1();
                    widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1.$cont = cancellableContinuationImpl;
                    VarHandle.storeStoreFence();
                    widgetTrampolineInteractor.taskStackChangeListeners.registerTaskStackListener(widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1);
                    WidgetTrampolineInteractor$waitForNewForegroundTask$2$1 widgetTrampolineInteractor$waitForNewForegroundTask$2$1 = new WidgetTrampolineInteractor$waitForNewForegroundTask$2$1();
                    widgetTrampolineInteractor$waitForNewForegroundTask$2$1.this$0 = widgetTrampolineInteractor;
                    widgetTrampolineInteractor$waitForNewForegroundTask$2$1.$listener = widgetTrampolineInteractor$waitForNewForegroundTask$2$listener$1;
                    VarHandle.storeStoreFence();
                    cancellableContinuationImpl.invokeOnCancellation(widgetTrampolineInteractor$waitForNewForegroundTask$2$1);
                    Object result = cancellableContinuationImpl.getResult();
                    if (result != coroutineSingletons) {
                        result = Unit.INSTANCE;
                    }
                    if (result == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01042 extends SuspendLambda implements Function1 {
            final /* synthetic */ long $startTime;
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01042(WidgetTrampolineInteractor widgetTrampolineInteractor, long j, Continuation continuation) {
                super(1, continuation);
                this.this$0 = widgetTrampolineInteractor;
                this.$startTime = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new C01042(this.this$0, this.$startTime, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((C01042) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
                long j = this.$startTime;
                this.label = 1;
                Object objAccess$waitForActivityStartByPolling = WidgetTrampolineInteractor.access$waitForActivityStartByPolling(widgetTrampolineInteractor, j, this);
                return objAccess$waitForActivityStartByPolling == coroutineSingletons ? coroutineSingletons : objAccess$waitForActivityStartByPolling;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function1 {
            int label;
            final /* synthetic */ WidgetTrampolineInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(WidgetTrampolineInteractor widgetTrampolineInteractor, Continuation continuation) {
                super(1, continuation);
                this.this$0 = widgetTrampolineInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((AnonymousClass3) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WidgetTrampolineInteractor widgetTrampolineInteractor = this.this$0;
                    this.label = 1;
                    KeyguardTransitionInteractor keyguardTransitionInteractor = widgetTrampolineInteractor.keyguardTransitionInteractor;
                    SceneKey sceneKey = Scenes.Communal;
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GLANCEABLE_HUB));
                    WidgetTrampolineInteractor$waitForTransitionAwayFromHub$2 widgetTrampolineInteractor$waitForTransitionAwayFromHub$2 = new WidgetTrampolineInteractor$waitForTransitionAwayFromHub$2(2, null);
                    FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1 = new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1();
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1.$this_takeWhile$inlined = flowDistinctUntilChanged;
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1.$predicate$inlined = widgetTrampolineInteractor$waitForTransitionAwayFromHub$2;
                    VarHandle.storeStoreFence();
                    Object objCollect = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1.collect(WidgetTrampolineInteractor$waitForTransitionAwayFromHub$3.INSTANCE, this);
                    if (objCollect != coroutineSingletons) {
                        objCollect = Unit.INSTANCE;
                    }
                    if (objCollect == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boolean.FALSE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06262(long j, Continuation continuation) {
            super(2, continuation);
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WidgetTrampolineInteractor.this.new C06262(this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06262) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1[] function1Arr = {new AnonymousClass1(WidgetTrampolineInteractor.this, null), new C01042(WidgetTrampolineInteractor.this, this.$startTime, null), new AnonymousClass3(WidgetTrampolineInteractor.this, null)};
            this.label = 1;
            Object objRace = SuspendKt.race(function1Arr, this);
            return objRace == coroutineSingletons ? coroutineSingletons : objRace;
        }
    }

    public WidgetTrampolineInteractor(ActivityStarter activityStarter, SystemClock systemClock, KeyguardTransitionInteractor keyguardTransitionInteractor, TaskStackChangeListeners taskStackChangeListeners, UsageStatsInteractor usageStatsInteractor, DreamManager dreamManager, CoroutineScope coroutineScope, LogBuffer logBuffer) {
        this.activityStarter = activityStarter;
        this.systemClock = systemClock;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.taskStackChangeListeners = taskStackChangeListeners;
        this.usageStatsInteractor = usageStatsInteractor;
        this.dreamManager = dreamManager;
        this.bgScope = coroutineScope;
        this.logger = new Logger(logBuffer, "WidgetTrampolineInteractor");
    }

    /* JADX WARN: Path cross not found for [B:25:0x0084, B:28:0x008b], limit reached: 39 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[PHI: r11
  0x0042: PHI (r11v2 long) = (r11v1 long), (r11v3 long) binds: [B:16:0x003f, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080 A[PHI: r11 r13
  0x0080: PHI (r11v3 long) = (r11v2 long), (r11v4 long) binds: [B:21:0x007d, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r13v5 java.lang.Object) = (r13v4 java.lang.Object), (r13v1 java.lang.Object) binds: [B:21:0x007d, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b8 -> B:17:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$waitForActivityStartByPolling(com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor r10, long r11, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r10.getClass()
            boolean r0 = r13 instanceof com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1
            if (r0 == 0) goto L16
            r0 = r13
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1 r0 = (com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1 r0 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartByPolling$1
            r0.<init>(r10, r13)
        L1b:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            long r11 = r0.J$0
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            goto L3f
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            long r11 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L80
        L3f:
            kotlin.ResultKt.throwOnFailure(r13)
        L42:
            com.android.systemui.common.usagestats.domain.UsageStatsInteractor r13 = r10.usageStatsInteractor
            r0.L$0 = r3
            r0.J$0 = r11
            r0.label = r5
            com.android.systemui.util.time.SystemClock r2 = r13.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r2 = (com.android.systemui.util.time.impl.SystemClockImpl) r2
            r2.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            android.os.UserHandle r2 = android.os.UserHandle.CURRENT
            kotlin.collections.EmptyList r8 = kotlin.collections.EmptyList.INSTANCE
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r2)
            if (r9 == 0) goto L67
            com.android.systemui.settings.UserTracker r2 = r13.userTracker
            com.android.systemui.settings.UserTrackerImpl r2 = (com.android.systemui.settings.UserTrackerImpl) r2
            android.os.UserHandle r2 = r2.getUserHandle()
        L67:
            com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl r13 = r13.repository
            com.android.systemui.common.usagestats.data.model.UsageStatsQuery r9 = new com.android.systemui.common.usagestats.data.model.UsageStatsQuery
            r9.<init>()
            r9.user = r2
            r9.startTime = r11
            r9.endTime = r6
            r9.packageNames = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r13 = r13.queryActivityEvents(r9, r0)
            if (r13 != r1) goto L80
            goto Lba
        L80:
            java.util.List r13 = (java.util.List) r13
            if (r13 == 0) goto L8b
            boolean r2 = r13.isEmpty()
            if (r2 == 0) goto L8b
            goto La4
        L8b:
            java.util.Iterator r13 = r13.iterator()
        L8f:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto La4
            java.lang.Object r2 = r13.next()
            com.android.systemui.common.usagestats.shared.model.ActivityEventModel r2 = (com.android.systemui.common.usagestats.shared.model.ActivityEventModel) r2
            com.android.systemui.common.usagestats.shared.model.ActivityEventModel$Lifecycle r2 = r2.lifecycle
            com.android.systemui.common.usagestats.shared.model.ActivityEventModel$Lifecycle r6 = com.android.systemui.common.usagestats.shared.model.ActivityEventModel.Lifecycle.RESUMED
            if (r2 != r6) goto L8f
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        La4:
            int r13 = kotlin.time.Duration.$r8$clinit
            r13 = 200(0xc8, float:2.8E-43)
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
            long r6 = kotlin.time.DurationKt.toDuration(r13, r2)
            r0.L$0 = r3
            r0.J$0 = r11
            r0.label = r4
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r6, r0)
            if (r13 != r1) goto L42
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.access$waitForActivityStartByPolling(com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitForActivityStartAndDismissKeyguard(kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1 r0 = (com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1 r0 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            java.lang.Object r5 = r4.waitForActivityStartWhileOnHub(r0)
            if (r5 != r1) goto L3b
            return r1
        L3b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L5c
            java.lang.String r5 = "Detected trampoline, requesting unlock"
            r0 = 2
            com.android.systemui.log.core.Logger r1 = r4.logger
            r2 = 0
            com.android.systemui.log.core.Logger.d$default(r1, r5, r2, r0, r2)
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2 r5 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartAndDismissKeyguard$2
            r5.<init>()
            r5.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 0
            com.android.systemui.plugins.ActivityStarter r4 = r4.activityStarter
            r4.dismissKeyguardThenExecute(r5, r2, r0)
        L5c:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.waitForActivityStartAndDismissKeyguard(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object waitForActivityStartWhileOnHub(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.C06251
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1 r0 = (com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.C06251) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1 r0 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            return r9
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.util.time.SystemClock r9 = r8.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r9 = (com.android.systemui.util.time.impl.SystemClockImpl) r9
            r9.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            int r9 = kotlin.time.Duration.$r8$clinit     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.SECONDS     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            long r6 = kotlin.time.DurationKt.toDuration(r3, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2 r9 = new com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor$waitForActivityStartWhileOnHub$2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            r2 = 0
            r9.<init>(r4, r2)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            r0.J$0 = r4     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            r0.label = r3     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            java.lang.Object r8 = kotlinx.coroutines.TimeoutKt.m2670withTimeoutKLykuaI(r6, r9, r0)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L57
            if (r8 != r1) goto L56
            return r1
        L56:
            return r8
        L57:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.WidgetTrampolineInteractor.waitForActivityStartWhileOnHub(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
