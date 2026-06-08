package com.android.systemui.communal.widgets;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.IWindowManager;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleRegistry;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.communal.shared.log.CommunalUiEvent;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EditWidgetsActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ActivityControllerImpl activityController;
    public final CommunalEditModeViewModel communalViewModel;
    public final KeyguardInteractor keyguardInteractor;
    public final CompletableDeferredImpl lockscreenReadyDeferred;
    public final Logger logger;
    public final CompletableDeferredImpl readyDeferred;
    public boolean shouldOpenWidgetPickerOnStart;
    public final UiEventLogger uiEventLogger;
    public final UserTracker userTracker;
    public final Lazy widgetConfigurator$delegate;
    public final WidgetConfigurationController.Factory widgetConfiguratorFactory;
    public final CommunalAppWidgetSection widgetSection;
    public final IWindowManager windowManagerService;

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.EditWidgetsActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return EditWidgetsActivity.this.new AnonymousClass1(continuation);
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
                int i2 = Duration.$r8$clinit;
                long duration = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
                this.label = 1;
                if (DelayKt.m2668delayVtjQ1oo(duration, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CompletableDeferredImpl completableDeferredImpl = EditWidgetsActivity.this.lockscreenReadyDeferred;
            Unit unit = Unit.INSTANCE;
            completableDeferredImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
            return unit;
        }
    }

    public /* synthetic */ EditWidgetsActivity(CommunalEditModeViewModel communalEditModeViewModel, KeyguardInteractor keyguardInteractor, IWindowManager iWindowManager, UiEventLogger uiEventLogger, WidgetConfigurationController.Factory factory, CommunalAppWidgetSection communalAppWidgetSection, UserTracker userTracker, LogBuffer logBuffer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(communalEditModeViewModel, keyguardInteractor, (i & 4) != 0 ? null : iWindowManager, uiEventLogger, factory, communalAppWidgetSection, userTracker, logBuffer);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.activityController.waitingForResult = false;
        super.onActivityResult(i, i2, intent);
        Lazy lazy = this.widgetConfigurator$delegate;
        if (i == 100) {
            ((WidgetConfigurationController) lazy.getValue()).setConfigurationResult(i2);
            return;
        }
        if (i != 200) {
            return;
        }
        if (i2 != -1) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i2, "Failed to receive result from widget picker, code=", "EditWidgetsActivity");
            return;
        }
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_WIDGET_PICKER_SHOWN);
        if (intent == null) {
            Log.w("EditWidgetsActivity", "No data in result.");
            return;
        }
        if (intent.getBooleanExtra("is_pending_widget_drag", false)) {
            return;
        }
        ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.COMPONENT_NAME", ComponentName.class);
        UserHandle userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER", UserHandle.class);
        if (componentName == null || userHandle == null) {
            Log.w("EditWidgetsActivity", "No AppWidgetProviderInfo found in result.");
        } else {
            this.communalViewModel.onAddWidget(componentName, userHandle, null, (WidgetConfigurationController) lazy.getValue());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        CommunalEditModeViewModel communalEditModeViewModel = this.communalViewModel;
        int i = 1;
        if (!((KeyguardStateControllerImpl) communalEditModeViewModel.keyguardStateController).isKeyguardScreenRotationAllowed()) {
            setRequestedOrientation(1);
        }
        communalEditModeViewModel.communalSceneInteractor._editModeState.setValue(EditModeState.CREATED);
        LifecycleRegistry lifecycleRegistry = this.lifecycleRegistry;
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(lifecycleRegistry), null, null, null, new AnonymousClass1(null), 7);
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(lifecycleRegistry), null, null, null, new EditWidgetsActivity$listenForTransitionAndChangeScene$1(this, null), 7);
        this.activityController.activityFullyVisible = false;
        StateFlowImpl stateFlowImpl = communalEditModeViewModel.communalInteractor._editModeOpen;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        WindowInsetsController windowInsetsController = getWindow().getDecorView().getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.hide(WindowInsets.Type.systemBars());
        }
        getWindow().setDecorFitsSystemWindows(false);
        this.shouldOpenWidgetPickerOnStart = getIntent().getBooleanExtra("open_widget_picker_on_start", false);
        EditWidgetsActivity$$ExternalSyntheticLambda2 editWidgetsActivity$$ExternalSyntheticLambda2 = new EditWidgetsActivity$$ExternalSyntheticLambda2(i);
        editWidgetsActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent$default(this, ComposableLambdaKt.composableLambdaInstance(-664677188, true, editWidgetsActivity$$ExternalSyntheticLambda2));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CommunalEditModeViewModel communalEditModeViewModel = this.communalViewModel;
        communalEditModeViewModel.communalSceneInteractor._editModeState.setValue(null);
        StateFlowImpl stateFlowImpl = communalEditModeViewModel.communalInteractor._editModeOpen;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        this.readyDeferred.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        StateFlowImpl stateFlowImpl = this.communalViewModel.communalInteractor._editActivityShowing;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        Logger.i$default(this.logger, "Starting the communal widget editor activity", null, 2, null);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_EDIT_MODE_SHOWN);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        StateFlowImpl stateFlowImpl = this.communalViewModel.communalInteractor._editActivityShowing;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        Logger.i$default(this.logger, "Stopping the communal widget editor activity", null, 2, null);
        this.uiEventLogger.log(CommunalUiEvent.COMMUNAL_HUB_EDIT_MODE_GONE);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        this.activityController.waitingForResult = true;
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        this.activityController.waitingForResult = true;
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public EditWidgetsActivity(CommunalEditModeViewModel communalEditModeViewModel, KeyguardInteractor keyguardInteractor, IWindowManager iWindowManager, UiEventLogger uiEventLogger, WidgetConfigurationController.Factory factory, CommunalAppWidgetSection communalAppWidgetSection, UserTracker userTracker, LogBuffer logBuffer) {
        this.communalViewModel = communalEditModeViewModel;
        this.keyguardInteractor = keyguardInteractor;
        this.windowManagerService = iWindowManager;
        this.uiEventLogger = uiEventLogger;
        this.widgetConfiguratorFactory = factory;
        this.widgetSection = communalAppWidgetSection;
        this.userTracker = userTracker;
        this.logger = new Logger(logBuffer, "EditWidgetsActivity");
        EditWidgetsActivity$$ExternalSyntheticLambda1 editWidgetsActivity$$ExternalSyntheticLambda1 = new EditWidgetsActivity$$ExternalSyntheticLambda1();
        editWidgetsActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.widgetConfigurator$delegate = LazyKt__LazyJVMKt.lazy(editWidgetsActivity$$ExternalSyntheticLambda1);
        ActivityControllerImpl activityControllerImpl = new ActivityControllerImpl();
        ActivityControllerImpl.AnonymousClass1 anonymousClass1 = new ActivityControllerImpl.AnonymousClass1();
        anonymousClass1.this$0 = activityControllerImpl;
        VarHandle.storeStoreFence();
        registerActivityLifecycleCallbacks(anonymousClass1);
        this.activityController = activityControllerImpl;
        this.readyDeferred = CompletableDeferredKt.CompletableDeferred$default();
        this.lockscreenReadyDeferred = CompletableDeferredKt.CompletableDeferred$default();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActivityControllerImpl {
        public boolean activityFullyVisible;
        public boolean waitingForResult;

        /* JADX INFO: renamed from: com.android.systemui.communal.widgets.EditWidgetsActivity$ActivityControllerImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
            public /* synthetic */ ActivityControllerImpl this$0;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                this.this$0.waitingForResult = bundle != null ? bundle.getBoolean("extra_is_waiting_for_result") : false;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                bundle.putBoolean("extra_is_waiting_for_result", this.this$0.waitingForResult);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                ActivityControllerImpl activityControllerImpl = this.this$0;
                if (activityControllerImpl.waitingForResult || !activityControllerImpl.activityFullyVisible || activity.isChangingConfigurations()) {
                    return;
                }
                activity.finish();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }
        }
    }
}
