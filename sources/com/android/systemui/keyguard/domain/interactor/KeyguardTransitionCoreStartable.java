package com.android.systemui.keyguard.domain.interactor;

import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionCoreStartable implements CoreStartable {
    public KeyguardTransitionAuditLogger auditLogger;
    public Set interactors;
    public KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor;
    public KeyguardStateCallbackInteractor keyguardStateCallbackInteractor;
    public StatusBarDisableFlagsInteractor statusBarDisableFlagsInteractor;

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        for (TransitionInteractor transitionInteractor : this.interactors) {
            if (transitionInteractor instanceof FromPrimaryBouncerTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromAodTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromGoneTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromLockscreenTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromDreamingTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromGlanceableHubTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromOccludedTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else if (transitionInteractor instanceof FromDozingTransitionInteractor) {
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            } else {
                if (!(transitionInteractor instanceof FromAlternateBouncerTransitionInteractor)) {
                    throw new NoWhenBranchMatchedException();
                }
                Log.d("KeyguardTransitionCoreStartable", "Started " + transitionInteractor);
            }
            transitionInteractor.start();
        }
        KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = this.auditLogger;
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$1(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$2(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$3(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$4(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$5(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$6(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$7(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$8(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$9(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$10(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$11(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$12(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$13(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$14(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$15(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$16(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$17(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$18(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$19(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$20(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$21(keyguardTransitionAuditLogger, null), 7);
        CoroutineTracingKt.launchTraced$default(keyguardTransitionAuditLogger.scope, null, null, null, new KeyguardTransitionAuditLogger$start$22(keyguardTransitionAuditLogger, null), 7);
        this.statusBarDisableFlagsInteractor.getClass();
        this.keyguardStateCallbackInteractor.getClass();
        this.keyguardServiceShowLockscreenInteractor.start();
    }
}
