package com.android.systemui.back.domain.interactor;

import android.view.ViewRootImpl;
import android.window.WindowOnBackInvokedDispatcher;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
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
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BackActionInteractor implements CoreStartable {
    public final BackActionInteractor$callback$2 callback;
    public boolean isCallbackRegistered;
    public final NotificationShadeWindowController notificationShadeWindowController;
    public final QuickSettingsController qsController;
    public final CoroutineScope scope;
    public final ShadeBackActionInteractor shadeBackActionInteractor;
    public final ShadeController shadeController;
    public final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public final StatusBarStateController statusBarStateController;
    public final WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor;

    /* JADX INFO: renamed from: com.android.systemui.back.domain.interactor.BackActionInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.back.domain.interactor.BackActionInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00441 implements FlowCollector {
            public /* synthetic */ BackActionInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ViewRootImpl viewRootImpl;
                ViewRootImpl viewRootImpl2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                BackActionInteractor backActionInteractor = this.this$0;
                WindowOnBackInvokedDispatcher onBackInvokedDispatcher = null;
                if (zBooleanValue) {
                    if (!backActionInteractor.isCallbackRegistered) {
                        WindowRootView windowRootView = ((NotificationShadeWindowControllerImpl) backActionInteractor.notificationShadeWindowController).mWindowRootView;
                        if (windowRootView != null && (viewRootImpl2 = windowRootView.getViewRootImpl()) != null) {
                            onBackInvokedDispatcher = viewRootImpl2.getOnBackInvokedDispatcher();
                        }
                        if (onBackInvokedDispatcher != null) {
                            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, backActionInteractor.callback);
                            backActionInteractor.isCallbackRegistered = true;
                        }
                    }
                } else if (backActionInteractor.isCallbackRegistered) {
                    WindowRootView windowRootView2 = ((NotificationShadeWindowControllerImpl) backActionInteractor.notificationShadeWindowController).mWindowRootView;
                    if (windowRootView2 != null && (viewRootImpl = windowRootView2.getViewRootImpl()) != null) {
                        onBackInvokedDispatcher = viewRootImpl.getOnBackInvokedDispatcher();
                    }
                    if (onBackInvokedDispatcher != null) {
                        onBackInvokedDispatcher.unregisterOnBackInvokedCallback(backActionInteractor.callback);
                        backActionInteractor.isCallbackRegistered = false;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BackActionInteractor.this.new AnonymousClass1(continuation);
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
                BackActionInteractor backActionInteractor = BackActionInteractor.this;
                ReadonlyStateFlow readonlyStateFlow = backActionInteractor.windowRootViewVisibilityInteractor.isLockscreenOrShadeVisibleAndInteractive;
                C00441 c00441 = new C00441();
                c00441.this$0 = backActionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c00441, this) == coroutineSingletons) {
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

    public BackActionInteractor(CoroutineScope coroutineScope, StatusBarStateController statusBarStateController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ShadeController shadeController, NotificationShadeWindowController notificationShadeWindowController, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, ShadeBackActionInteractor shadeBackActionInteractor, QuickSettingsController quickSettingsController) {
        this.scope = coroutineScope;
        this.statusBarStateController = statusBarStateController;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.shadeController = shadeController;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.windowRootViewVisibilityInteractor = windowRootViewVisibilityInteractor;
        this.shadeBackActionInteractor = shadeBackActionInteractor;
        this.qsController = quickSettingsController;
        BackActionInteractor$callback$2 backActionInteractor$callback$2 = new BackActionInteractor$callback$2();
        backActionInteractor$callback$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = backActionInteractor$callback$2;
    }

    public final boolean onBackRequested() {
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.statusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager.mPrimaryBouncerInteractor.isFullyShowing()) {
            statusBarKeyguardViewManager.onBackPressed();
            return true;
        }
        QuickSettingsController quickSettingsController = this.qsController;
        if (quickSettingsController.isCustomizing()) {
            quickSettingsController.closeQsCustomizer();
            return true;
        }
        boolean expanded = quickSettingsController.getExpanded();
        ShadeBackActionInteractor shadeBackActionInteractor = this.shadeBackActionInteractor;
        if (expanded) {
            shadeBackActionInteractor.animateCollapseQs(false);
            return true;
        }
        StatusBarStateController statusBarStateController = this.statusBarStateController;
        if (statusBarStateController.getState() == 1 || statusBarStateController.getState() == 2 || statusBarKeyguardViewManager.mBouncerShowingOverDream) {
            return false;
        }
        if (shadeBackActionInteractor.canBeCollapsed()) {
            shadeBackActionInteractor.onBackPressed();
            this.shadeController.animateCollapseShade(0);
        }
        return true;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }
}
