package com.android.systemui.keyguard.ui.viewmodel;

import android.transition.Transition;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBlueprintViewModel$transitionListener$1 implements Transition.TransitionListener {
    public /* synthetic */ KeyguardBlueprintViewModel this$0;

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(6);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        StateFlowImpl stateFlowImpl = keyguardBlueprintViewModel._currentTransition;
        keyguardBlueprintViewModel.runningTransitions.remove(transition);
        if (keyguardBlueprintViewModel.runningTransitions.size() <= 0) {
            stateFlowImpl.setValue(null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(3);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        StateFlowImpl stateFlowImpl = keyguardBlueprintViewModel._currentTransition;
        keyguardBlueprintViewModel.runningTransitions.remove(transition);
        if (keyguardBlueprintViewModel.runningTransitions.size() <= 0) {
            stateFlowImpl.setValue(null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(2);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        StateFlowImpl stateFlowImpl = keyguardBlueprintViewModel._currentTransition;
        keyguardBlueprintViewModel.runningTransitions.remove(transition);
        if (keyguardBlueprintViewModel.runningTransitions.size() <= 0) {
            stateFlowImpl.setValue(null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(4);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        StateFlowImpl stateFlowImpl = keyguardBlueprintViewModel._currentTransition;
        keyguardBlueprintViewModel.runningTransitions.add(transition);
        if (keyguardBlueprintViewModel.runningTransitions.size() <= 0) {
            stateFlowImpl.setValue(null);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        Logger logger = this.this$0.logger;
        KeyguardBlueprintViewModel$$ExternalSyntheticLambda0 keyguardBlueprintViewModel$$ExternalSyntheticLambda0 = new KeyguardBlueprintViewModel$$ExternalSyntheticLambda0(5);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, keyguardBlueprintViewModel$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(Reflection.getOrCreateKotlinClass(transition.getClass()).getSimpleName());
        logger.getBuffer().commit(logMessageObtain);
        KeyguardBlueprintViewModel keyguardBlueprintViewModel = this.this$0;
        StateFlowImpl stateFlowImpl = keyguardBlueprintViewModel._currentTransition;
        keyguardBlueprintViewModel.runningTransitions.add(transition);
        if (keyguardBlueprintViewModel.runningTransitions.size() <= 0) {
            stateFlowImpl.setValue(null);
        }
    }
}
