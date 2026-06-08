package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.keyguard.data.repository.LightRevealScrimRepositoryImpl;
import com.android.systemui.util.kotlin.FlowKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LightRevealScrimInteractor {
    public static final String TAG;
    public final SafeFlow lightRevealEffect;
    public final Flow maxAlpha;
    public final Lazy powerInteractor;
    public final LightRevealScrimRepositoryImpl repository;
    public final LightRevealScrimInteractor$special$$inlined$filter$1 revealAmount;
    public final ScrimLogger scrimLogger;
    public final KeyguardTransitionInteractor transitionInteractor;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(LightRevealScrimInteractor.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public LightRevealScrimInteractor(KeyguardTransitionInteractor keyguardTransitionInteractor, LightRevealScrimRepositoryImpl lightRevealScrimRepositoryImpl, CoroutineScope coroutineScope, ScrimLogger scrimLogger, Lazy lazy, CoroutineDispatcher coroutineDispatcher, Optional optional) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.repository = lightRevealScrimRepositoryImpl;
        this.scrimLogger = scrimLogger;
        this.powerInteractor = lazy;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new LightRevealScrimInteractor$listenForStartedKeyguardTransitionStep$1(this, null), 7);
        this.lightRevealEffect = FlowKt.sample(keyguardTransitionInteractor.startedKeyguardTransitionStep, lightRevealScrimRepositoryImpl.revealEffect);
        this.maxAlpha = kotlinx.coroutines.flow.FlowKt.flowOn(kotlinx.coroutines.flow.FlowKt.transformLatest(lightRevealScrimRepositoryImpl.wallpaperSupportsAmbientMode, new LightRevealScrimInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineDispatcher);
        CallbackFlowBuilder callbackFlowBuilder = lightRevealScrimRepositoryImpl.revealAmount;
        LightRevealScrimInteractor$special$$inlined$filter$1 lightRevealScrimInteractor$special$$inlined$filter$1 = new LightRevealScrimInteractor$special$$inlined$filter$1();
        lightRevealScrimInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = callbackFlowBuilder;
        lightRevealScrimInteractor$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.revealAmount = lightRevealScrimInteractor$special$$inlined$filter$1;
    }
}
