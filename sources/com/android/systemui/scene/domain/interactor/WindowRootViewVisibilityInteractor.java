package com.android.systemui.scene.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowRootViewVisibilityInteractor implements CoreStartable {
    public final ActiveNotificationsInteractor activeNotificationsInteractor;
    public final HeadsUpManager headsUpManager;
    public final ReadonlyStateFlow isLockscreenOrShadeVisible;
    public final ReadonlyStateFlow isLockscreenOrShadeVisibleAndInteractive;
    public final KeyguardRepositoryImpl keyguardRepository;
    public StatusBarNotificationPresenter notificationPresenter;
    public final CoroutineScope scope;
    public final WindowRootViewVisibilityRepository windowRootViewVisibilityRepository;

    /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C03041 implements FlowCollector {
            public /* synthetic */ WindowRootViewVisibilityInteractor this$0;

            /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                /*
                    r2 = this;
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r3 = r3.booleanValue()
                    com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor r2 = r2.this$0
                    if (r3 == 0) goto L70
                    com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository r3 = r2.windowRootViewVisibilityRepository
                    com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r4 = r2.keyguardRepository
                    kotlinx.coroutines.flow.ReadonlyStateFlow r4 = r4.statusBarState
                    kotlinx.coroutines.flow.StateFlow r4 = r4.$$delegate_0
                    java.lang.Object r4 = r4.getValue()
                    com.android.systemui.keyguard.shared.model.StatusBarState r4 = (com.android.systemui.keyguard.shared.model.StatusBarState) r4
                    com.android.systemui.statusbar.phone.StatusBarNotificationPresenter r0 = r2.notificationPresenter
                    r1 = 1
                    if (r0 == 0) goto L24
                    com.android.systemui.shade.domain.interactor.PanelExpansionInteractor r0 = r0.mPanelExpansionInteractor
                    boolean r0 = r0.isFullyCollapsed()
                    goto L25
                L24:
                    r0 = r1
                L25:
                    if (r0 != 0) goto L31
                    com.android.systemui.keyguard.shared.model.StatusBarState r0 = com.android.systemui.keyguard.shared.model.StatusBarState.SHADE
                    if (r4 == r0) goto L2f
                    com.android.systemui.keyguard.shared.model.StatusBarState r0 = com.android.systemui.keyguard.shared.model.StatusBarState.SHADE_LOCKED
                    if (r4 != r0) goto L31
                L2f:
                    r4 = r1
                    goto L32
                L31:
                    r4 = 0
                L32:
                    com.android.systemui.statusbar.notification.headsup.HeadsUpManager r0 = r2.headsUpManager
                    com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl r0 = (com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl) r0
                    boolean r0 = r0.mHasPinnedNotification
                    if (r0 == 0) goto L49
                    com.android.systemui.statusbar.phone.StatusBarNotificationPresenter r0 = r2.notificationPresenter
                    if (r0 == 0) goto L45
                    com.android.systemui.shade.domain.interactor.PanelExpansionInteractor r0 = r0.mPanelExpansionInteractor
                    boolean r0 = r0.isFullyCollapsed()
                    goto L46
                L45:
                    r0 = r1
                L46:
                    if (r0 == 0) goto L49
                    goto L4f
                L49:
                    com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor r2 = r2.activeNotificationsInteractor
                    int r1 = r2.getAllNotificationsCountValue()
                L4f:
                    r3.getClass()
                    com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$$ExternalSyntheticLambda0 r2 = new com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$$ExternalSyntheticLambda0
                    r2.<init>()
                    r2.f$0 = r3
                    r2.f$1 = r4
                    r2.f$2 = r1
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.util.concurrent.Executor r3 = r3.uiBgExecutor
                    com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$executeServiceCallOnUiBg$1 r4 = new com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$executeServiceCallOnUiBg$1
                    r4.<init>()
                    r4.$runnable = r2
                    java.lang.invoke.VarHandle.storeStoreFence()
                    r3.execute(r4)
                    goto L8e
                L70:
                    com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository r2 = r2.windowRootViewVisibilityRepository
                    r2.getClass()
                    com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$$ExternalSyntheticLambda1 r3 = new com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$$ExternalSyntheticLambda1
                    r3.<init>()
                    r3.f$0 = r2
                    java.lang.invoke.VarHandle.storeStoreFence()
                    java.util.concurrent.Executor r2 = r2.uiBgExecutor
                    com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$executeServiceCallOnUiBg$1 r4 = new com.android.systemui.scene.data.repository.WindowRootViewVisibilityRepository$executeServiceCallOnUiBg$1
                    r4.<init>()
                    r4.$runnable = r3
                    java.lang.invoke.VarHandle.storeStoreFence()
                    r2.execute(r4)
                L8e:
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor.AnonymousClass1.C03041.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WindowRootViewVisibilityInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor = WindowRootViewVisibilityInteractor.this;
                ReadonlyStateFlow readonlyStateFlow = windowRootViewVisibilityInteractor.isLockscreenOrShadeVisibleAndInteractive;
                C03041 c03041 = new C03041();
                c03041.this$0 = windowRootViewVisibilityInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c03041, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public WindowRootViewVisibilityInteractor(CoroutineScope coroutineScope, WindowRootViewVisibilityRepository windowRootViewVisibilityRepository, KeyguardRepositoryImpl keyguardRepositoryImpl, HeadsUpManager headsUpManager, PowerInteractor powerInteractor, ActiveNotificationsInteractor activeNotificationsInteractor) {
        this.scope = coroutineScope;
        this.windowRootViewVisibilityRepository = windowRootViewVisibilityRepository;
        this.keyguardRepository = keyguardRepositoryImpl;
        this.headsUpManager = headsUpManager;
        this.activeNotificationsInteractor = activeNotificationsInteractor;
        ReadonlyStateFlow readonlyStateFlow = windowRootViewVisibilityRepository.isLockscreenOrShadeVisible;
        this.isLockscreenOrShadeVisible = readonlyStateFlow;
        this.isLockscreenOrShadeVisibleAndInteractive = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow, powerInteractor.isAwake, new WindowRootViewVisibilityInteractor$isLockscreenOrShadeVisibleAndInteractive$1(3, null)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }
}
