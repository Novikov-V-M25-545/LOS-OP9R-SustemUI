package com.android.systemui.keyguard.ui.viewmodel;

import android.os.Handler;
import android.transition.Transition;
import android.transition.TransitionManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBlueprintViewModel {
    public StateFlowImpl _currentTransition;
    public StateFlowImpl blueprint;
    public LogBuffer blueprintLog;
    public ReadonlyStateFlow currentTransition;
    public Handler handler;
    public KeyguardBlueprintInteractor keyguardBlueprintInteractor;
    public KeyguardTransitionInteractor keyguardTransitionInteractor;
    public Logger logger;
    public SharedFlowImpl refreshTransition;
    public Set runningTransitions;
    public KeyguardBlueprintViewModel$transitionListener$1 transitionListener;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel$runTransition$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements Runnable {
        public /* synthetic */ Function0 $apply;
        public /* synthetic */ ConstraintLayout $constraintLayout;
        public /* synthetic */ IntraBlueprintTransition.Config $newConfig;
        public /* synthetic */ IntraBlueprintTransition $transition;
        public /* synthetic */ KeyguardBlueprintViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardBlueprintViewModel$runTransition$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ IntraBlueprintTransition $transition;
            public /* synthetic */ KeyguardBlueprintViewModel this$0;

            @Override // java.lang.Runnable
            public final void run() {
                KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
                IntraBlueprintTransition intraBlueprintTransition = this.$transition;
                StateFlowImpl stateFlowImpl = keyguardBlueprintViewModel._currentTransition;
                keyguardBlueprintViewModel.runningTransitions.remove(intraBlueprintTransition);
                if (keyguardBlueprintViewModel.runningTransitions.size() <= 0) {
                    stateFlowImpl.setValue(null);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$newConfig.terminatePrevious) {
                TransitionManager.endTransitions(this.$constraintLayout);
            }
            TransitionManager.beginDelayedTransition(this.$constraintLayout, this.$transition);
            this.$apply.invoke();
            KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
            Handler handler = keyguardBlueprintViewModel.handler;
            IntraBlueprintTransition intraBlueprintTransition = this.$transition;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = keyguardBlueprintViewModel;
            anonymousClass1.$transition = intraBlueprintTransition;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }

    public final void runTransition(ConstraintLayout constraintLayout, IntraBlueprintTransition intraBlueprintTransition, IntraBlueprintTransition.Config config, Function0 function0) {
        Logger logger = this.logger;
        TransitionData transitionData = (TransitionData) this.currentTransition.$$delegate_0.getValue();
        int priority = transitionData != null ? transitionData.config.type.getPriority() : -1;
        if (config.checkPriority && config.type.getPriority() < priority) {
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(0), null);
            logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(IntraBlueprintTransition.class).getSimpleName());
            logMessageObtain.setInt1(priority);
            logMessageObtain.setStr2(String.valueOf(config));
            logger.getBuffer().commit(logMessageObtain);
            function0.invoke();
            return;
        }
        if (this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.OFF) {
            IntraBlueprintTransition.Type type = IntraBlueprintTransition.Type.ClockSize;
            config = IntraBlueprintTransition.Config.copy$default(config);
        }
        LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(1), null);
        logMessageObtain2.setStr1(Reflection.getOrCreateKotlinClass(IntraBlueprintTransition.class).getSimpleName());
        logMessageObtain2.setInt1(priority);
        logMessageObtain2.setStr2(String.valueOf(config));
        logger.getBuffer().commit(logMessageObtain2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TransitionData transitionData2 = new TransitionData();
        transitionData2.config = config;
        transitionData2.start = jCurrentTimeMillis;
        VarHandle.storeStoreFence();
        StateFlowImpl stateFlowImpl = this._currentTransition;
        this.runningTransitions.add(intraBlueprintTransition);
        if (this.runningTransitions.size() <= 0) {
            stateFlowImpl.setValue(null);
        } else {
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, transitionData2);
        }
        intraBlueprintTransition.addListener((Transition.TransitionListener) this.transitionListener);
        Handler handler = this.handler;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.$newConfig = config;
        anonymousClass6.$constraintLayout = constraintLayout;
        anonymousClass6.$transition = intraBlueprintTransition;
        anonymousClass6.$apply = function0;
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass6);
    }
}
