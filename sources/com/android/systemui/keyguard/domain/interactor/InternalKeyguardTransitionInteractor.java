package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionState;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InternalKeyguardTransitionInteractor {
    public final KeyguardTransitionRepositoryImpl repository;

    public InternalKeyguardTransitionInteractor(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl) {
        this.repository = keyguardTransitionRepositoryImpl;
    }

    public final TransitionInfo currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        return this.repository.currentTransitionInfo;
    }

    public final Object updateTransition(UUID uuid, float f, TransitionState transitionState, Continuation continuation) {
        Object objUpdateTransition = this.repository.updateTransition(uuid, f, transitionState, continuation);
        return objUpdateTransition == CoroutineSingletons.COROUTINE_SUSPENDED ? objUpdateTransition : Unit.INSTANCE;
    }
}
