package com.android.systemui.controls.ui;

import android.content.Context;
import android.service.controls.Control;
import android.util.Log;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.controls.ControlsMetricsLoggerImpl;
import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlActionCoordinatorImpl {
    public final Set actionsInProgress = new LinkedHashSet();
    public Context activityContext;
    public final ActivityStarter activityStarter;
    public final DelayableExecutor bgExecutor;
    public final BroadcastSender broadcastSender;
    public final Context context;
    public final ControlsMetricsLoggerImpl controlsMetricsLogger;
    public final ControlsSettingsRepository controlsSettingsRepository;
    public DetailDialog dialog;
    public final KeyguardStateController keyguardStateController;
    public Action pendingAction;
    public final Optional taskViewFactory;
    public final DelayableExecutor uiExecutor;
    public final VibratorHelper vibrator;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Action {
        public boolean authIsRequired;
        public boolean blockable;
        public String controlId;
        public Function0 f;
        public /* synthetic */ ControlActionCoordinatorImpl this$0;

        public final void invoke() {
            if (this.blockable) {
                ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.this$0;
                String str = this.controlId;
                if (!controlActionCoordinatorImpl.actionsInProgress.add(str)) {
                    return;
                }
                DelayableExecutor delayableExecutor = controlActionCoordinatorImpl.uiExecutor;
                ControlActionCoordinatorImpl$shouldRunAction$1 controlActionCoordinatorImpl$shouldRunAction$1 = new ControlActionCoordinatorImpl$shouldRunAction$1();
                controlActionCoordinatorImpl$shouldRunAction$1.this$0 = controlActionCoordinatorImpl;
                controlActionCoordinatorImpl$shouldRunAction$1.$controlId = str;
                VarHandle.storeStoreFence();
                delayableExecutor.executeDelayed(controlActionCoordinatorImpl$shouldRunAction$1, 3000L);
            }
            this.f.invoke();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$bouncerOrRun$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ Action $action;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            Log.d("ControlsUiController", "Device unlocked, invoking controls action");
            this.$action.invoke();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$bouncerOrRun$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ControlActionCoordinatorImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.pendingAction = null;
        }
    }

    public ControlActionCoordinatorImpl(Context context, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, ActivityStarter activityStarter, BroadcastSender broadcastSender, KeyguardStateController keyguardStateController, Optional optional, ControlsMetricsLoggerImpl controlsMetricsLoggerImpl, VibratorHelper vibratorHelper, ControlsSettingsRepository controlsSettingsRepository) {
        this.context = context;
        this.bgExecutor = delayableExecutor;
        this.uiExecutor = delayableExecutor2;
        this.activityStarter = activityStarter;
        this.broadcastSender = broadcastSender;
        this.keyguardStateController = keyguardStateController;
        this.taskViewFactory = optional;
        this.controlsMetricsLogger = controlsMetricsLoggerImpl;
        this.vibrator = vibratorHelper;
        this.controlsSettingsRepository = controlsSettingsRepository;
    }

    public final void bouncerOrRun(Action action) {
        boolean z = action.authIsRequired || !((Boolean) ((ControlsSettingsRepositoryImpl) this.controlsSettingsRepository).allowActionOnTrivialControlsInLockscreen.$$delegate_0.getValue()).booleanValue();
        if (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || !z) {
            action.invoke();
            return;
        }
        if (isLocked()) {
            this.broadcastSender.closeSystemDialogs();
            this.pendingAction = action;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$action = action;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.activityStarter.dismissKeyguardThenExecute(anonymousClass1, anonymousClass2, true);
    }

    public final Action createAction(String str, Function0 function0, boolean z, boolean z2) {
        Action action = new Action();
        action.this$0 = this;
        action.controlId = str;
        action.f = function0;
        action.blockable = z;
        action.authIsRequired = z2;
        VarHandle.storeStoreFence();
        return action;
    }

    public final boolean isLocked() {
        return !this.keyguardStateController.isUnlocked();
    }

    public final void longPress(ControlViewHolder controlViewHolder) {
        this.controlsMetricsLogger.longPress(controlViewHolder, isLocked());
        ControlWithState controlWithState = controlViewHolder.cws;
        String str = (controlWithState != null ? controlWithState : null).ci.controlId;
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda1 controlActionCoordinatorImpl$$ExternalSyntheticLambda1 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda1();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda1.f$0 = controlViewHolder;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        if (controlWithState == null) {
            controlWithState = null;
        }
        Control control = controlWithState.control;
        bouncerOrRun(createAction(str, controlActionCoordinatorImpl$$ExternalSyntheticLambda1, false, control != null ? control.isAuthRequired() : true));
    }

    public final void toggle(ControlViewHolder controlViewHolder, String str, boolean z) {
        this.controlsMetricsLogger.touch(controlViewHolder, isLocked());
        ControlWithState controlWithState = controlViewHolder.cws;
        String str2 = (controlWithState != null ? controlWithState : null).ci.controlId;
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda0 controlActionCoordinatorImpl$$ExternalSyntheticLambda0 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda0();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda0.f$0 = controlViewHolder;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda0.f$1 = str;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        if (controlWithState == null) {
            controlWithState = null;
        }
        Control control = controlWithState.control;
        bouncerOrRun(createAction(str2, controlActionCoordinatorImpl$$ExternalSyntheticLambda0, true, control != null ? control.isAuthRequired() : true));
    }

    public final void touch(ControlViewHolder controlViewHolder, String str, Control control) {
        this.controlsMetricsLogger.touch(controlViewHolder, isLocked());
        boolean zUsePanel = controlViewHolder.usePanel();
        ControlWithState controlWithState = controlViewHolder.cws;
        String str2 = (controlWithState != null ? controlWithState : null).ci.controlId;
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda2 controlActionCoordinatorImpl$$ExternalSyntheticLambda2 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda2();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$0 = controlViewHolder;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$1 = this;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$2 = control;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda2.f$3 = str;
        VarHandle.storeStoreFence();
        if (controlWithState == null) {
            controlWithState = null;
        }
        Control control2 = controlWithState.control;
        bouncerOrRun(createAction(str2, controlActionCoordinatorImpl$$ExternalSyntheticLambda2, zUsePanel, control2 != null ? control2.isAuthRequired() : true));
    }
}
