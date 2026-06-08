package com.android.systemui.shade.domain.interactor;

import android.os.Build;
import android.util.Log;
import android.window.WindowContext;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.shade.ShadeDisplayChangePerformanceTracker;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.NotificationStackRebindingHiderImpl;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDisplaysInteractorImpl implements CoreStartable {
    public static final long WAIT_TIMEOUT;
    public final ActiveNotificationsInteractor activeNotificationsInteractor;
    public final CoroutineScope bgScope;
    public final ConfigurationForwarder configForwarder;
    public final StateFlowImpl displayId;
    public final LogBuffer logBuffer;
    public final CoroutineContext mainThreadContext;
    public final NotificationStackRebindingHiderImpl notificationStackRebindingHider;
    public final ReadonlyStateFlow pendingDisplayId;
    public final WindowContext shadeContext;
    public final ShadeDisplayChangePerformanceTracker shadeDisplayChangePerformanceTracker;
    public final ShadeExpandedStateInteractorImpl shadeExpandedInteractor;
    public final StatusBarTouchShadeDisplayPolicy shadeExpansionIntent;
    public final ShadeDisplaysRepositoryImpl shadePositionRepository;
    public final ShadeDisplaysWaitInteractor waitInteractor;

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03381 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03381(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeDisplaysInteractorImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03381 c03381 = new C03381(this.this$0, continuation);
                c03381.I$0 = ((Number) obj).intValue();
                return c03381;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03381) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl = this.this$0;
                    this.I$0 = i;
                    this.label = 1;
                    if (ShadeDisplaysInteractorImpl.access$moveShadeWindowTo(shadeDisplaysInteractorImpl, i, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeDisplaysInteractorImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl = ShadeDisplaysInteractorImpl.this;
                ReadonlyStateFlow readonlyStateFlow = shadeDisplaysInteractorImpl.shadePositionRepository.pendingDisplayId;
                C03381 c03381 = new C03381(shadeDisplaysInteractorImpl, null);
                this.label = 1;
                if (FlowKt.collectLatest(readonlyStateFlow, c03381, this) == coroutineSingletons) {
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

    static {
        int i = Duration.$r8$clinit;
        WAIT_TIMEOUT = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public ShadeDisplaysInteractorImpl(ShadeDisplaysRepositoryImpl shadeDisplaysRepositoryImpl, WindowContext windowContext, CoroutineScope coroutineScope, CoroutineContext coroutineContext, ShadeDisplayChangePerformanceTracker shadeDisplayChangePerformanceTracker, ShadeExpandedStateInteractorImpl shadeExpandedStateInteractorImpl, StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy, ActiveNotificationsInteractor activeNotificationsInteractor, NotificationStackRebindingHiderImpl notificationStackRebindingHiderImpl, ConfigurationForwarder configurationForwarder, LogBuffer logBuffer, ShadeDisplaysWaitInteractor shadeDisplaysWaitInteractor) {
        this.shadePositionRepository = shadeDisplaysRepositoryImpl;
        this.shadeContext = windowContext;
        this.bgScope = coroutineScope;
        this.mainThreadContext = coroutineContext;
        this.shadeDisplayChangePerformanceTracker = shadeDisplayChangePerformanceTracker;
        this.shadeExpandedInteractor = shadeExpandedStateInteractorImpl;
        this.shadeExpansionIntent = statusBarTouchShadeDisplayPolicy;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        this.notificationStackRebindingHider = notificationStackRebindingHiderImpl;
        this.configForwarder = configurationForwarder;
        this.logBuffer = logBuffer;
        this.waitInteractor = shadeDisplaysWaitInteractor;
        this.displayId = shadeDisplaysRepositoryImpl.displayId;
        this.pendingDisplayId = shadeDisplaysRepositoryImpl.pendingDisplayId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01b4, code lost:
    
        if (r12 != r5) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0151 A[PHI: r6 r10 r13 r14
  0x0151: PHI (r6v15 int) = (r6v13 int), (r6v16 int) binds: [B:46:0x014d, B:15:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x0151: PHI (r10v14 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement) = 
  (r10v11 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement)
  (r10v16 com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor$ShadeElement)
 binds: [B:46:0x014d, B:15:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x0151: PHI (r13v10 int) = (r13v8 int), (r13v11 int) binds: [B:46:0x014d, B:15:0x0074] A[DONT_GENERATE, DONT_INLINE]
  0x0151: PHI (r14v16 int) = (r14v14 int), (r14v17 int) binds: [B:46:0x014d, B:15:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0168 A[PHI: r6 r13 r14
  0x0168: PHI (r6v17 int) = (r6v8 int), (r6v15 int), (r6v15 int), (r6v18 int) binds: [B:52:0x0165, B:48:0x0151, B:50:0x0162, B:14:0x005d] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r13v12 int) = (r13v3 int), (r13v10 int), (r13v10 int), (r13v13 int) binds: [B:52:0x0165, B:48:0x0151, B:50:0x0162, B:14:0x005d] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r14v18 int) = (r14v3 int), (r14v16 int), (r14v16 int), (r14v19 int) binds: [B:52:0x0165, B:48:0x0151, B:50:0x0162, B:14:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$collapseAndExpandShadeIfNeeded(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl r12, int r13, com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0 r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl.access$collapseAndExpandShadeIfNeeded(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl, int, com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$moveShadeWindowTo(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl.access$moveShadeWindowTo(com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (!ShadeWindowGoesAround.FLAG.isTrue()) {
            if (Log.isLoggable("RefactorFlagAssert", 7)) {
                Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.shade_window_goes_around to be enabled.") : null);
            } else if (Log.isLoggable("RefactorFlag", 5)) {
                Log.w("RefactorFlag", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.");
            }
        }
        WindowContext windowContext = this.shadeContext;
        ShadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1 shadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1 = new ShadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1();
        shadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1.this$0 = this;
        VarHandle.storeStoreFence();
        windowContext.registerComponentCallbacks(shadeDisplaysInteractorImpl$listenForWindowContextConfigChanges$1);
        CoroutineTracingKt.launchTraced$default(this.bgScope, "ShadeDisplaysInteractor", null, null, new AnonymousClass1(null), 6);
    }
}
