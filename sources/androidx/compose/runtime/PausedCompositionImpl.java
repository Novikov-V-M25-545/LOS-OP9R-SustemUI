package androidx.compose.runtime;

import androidx.collection.MutableIntList;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PausedCompositionImpl {
    public final AbstractApplier applier;
    public final ComposerImpl composer;
    public final CompositionImpl composition;
    public final Function2 content;
    public final CompositionContext context;
    public final Object lock;
    public final RecordingApplier pausableApplier;
    public final RememberEventDispatcher rememberManager;
    public final boolean reusable;
    public final AtomicReference state = new AtomicReference(PausedCompositionState.InitialPending);
    public MutableScatterSet invalidScopes = ScatterSetKt.EmptyScatterSet;

    public PausedCompositionImpl(CompositionImpl compositionImpl, CompositionContext compositionContext, ComposerImpl composerImpl, Set set, Function2 function2, boolean z, AbstractApplier abstractApplier, Object obj) {
        this.composition = compositionImpl;
        this.context = compositionContext;
        this.composer = composerImpl;
        this.content = function2;
        this.reusable = z;
        this.applier = abstractApplier;
        this.lock = obj;
        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher();
        rememberEventDispatcher.prepare(set, composerImpl.getErrorContext$runtime());
        this.rememberManager = rememberEventDispatcher;
        Object obj2 = abstractApplier.current;
        RecordingApplier recordingApplier = new RecordingApplier();
        recordingApplier.operations = new MutableIntList();
        recordingApplier.instances = new MutableObjectList();
        recordingApplier.current = obj2;
        VarHandle.storeStoreFence();
        this.pausableApplier = recordingApplier;
    }

    public final void apply() throws Exception {
        try {
            switch (((PausedCompositionState) this.state.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    applyChanges();
                    PausedCompositionState pausedCompositionState = PausedCompositionState.ApplyPending;
                    PausedCompositionState pausedCompositionState2 = PausedCompositionState.Applied;
                    if (this.state.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
                        return;
                    }
                    PreconditionsKt.throwIllegalStateException("Unexpected state change from: " + pausedCompositionState + " to: " + pausedCompositionState2 + '.');
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            this.state.set(PausedCompositionState.Invalid);
            throw e;
        }
    }

    public final void applyChanges() {
        synchronized (this.lock) {
            try {
                this.pausableApplier.playTo(this.applier, this.rememberManager);
                this.rememberManager.dispatchRememberObservers();
                this.rememberManager.dispatchSideEffects();
            } finally {
                this.rememberManager.dispatchAbandons();
                this.composition.pendingPausedComposition = null;
            }
        }
    }

    public final boolean isComplete() {
        return ((PausedCompositionState) this.state.get()).compareTo(PausedCompositionState.ApplyPending) >= 0;
    }

    public final void markComplete() {
        PausedCompositionState pausedCompositionState = PausedCompositionState.RecomposePending;
        PausedCompositionState pausedCompositionState2 = PausedCompositionState.ApplyPending;
        if (this.state.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
            return;
        }
        PreconditionsKt.throwIllegalStateException("Unexpected state change from: " + pausedCompositionState + " to: " + pausedCompositionState2 + '.');
    }

    public final void markIncomplete$runtime() {
        Object obj = this.state.get();
        PausedCompositionState pausedCompositionState = PausedCompositionState.RecomposePending;
        if (obj == pausedCompositionState) {
            return;
        }
        PausedCompositionState pausedCompositionState2 = PausedCompositionState.ApplyPending;
        if (this.state.compareAndSet(pausedCompositionState2, pausedCompositionState)) {
            return;
        }
        PreconditionsKt.throwIllegalStateException("Unexpected state change from: " + pausedCompositionState2 + " to: " + pausedCompositionState + '.');
    }

    public final boolean resume(LayoutNodeSubcompositionsState$$ExternalSyntheticLambda0 layoutNodeSubcompositionsState$$ExternalSyntheticLambda0) throws Exception {
        CompositionImpl compositionImpl = this.composition;
        try {
            int iOrdinal = ((PausedCompositionState) this.state.get()).ordinal();
            CompositionContext compositionContext = this.context;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    ComposerImpl composerImpl = this.composer;
                    boolean z = this.reusable;
                    if (z) {
                        composerImpl.reusingGroup = 100;
                        composerImpl.reusing = true;
                    }
                    try {
                        this.invalidScopes = compositionContext.composeInitialPaused$runtime(compositionImpl, layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, this.content);
                        PausedCompositionState pausedCompositionState = PausedCompositionState.InitialPending;
                        PausedCompositionState pausedCompositionState2 = PausedCompositionState.RecomposePending;
                        if (!this.state.compareAndSet(pausedCompositionState, pausedCompositionState2)) {
                            PreconditionsKt.throwIllegalStateException("Unexpected state change from: " + pausedCompositionState + " to: " + pausedCompositionState2 + '.');
                        }
                        if (this.invalidScopes.isEmpty()) {
                            markComplete();
                        }
                        return isComplete();
                    } finally {
                        if (z) {
                            composerImpl.endReuseFromRoot();
                        }
                    }
                case 3:
                    PausedCompositionState pausedCompositionState3 = PausedCompositionState.RecomposePending;
                    PausedCompositionState pausedCompositionState4 = PausedCompositionState.Recomposing;
                    if (!this.state.compareAndSet(pausedCompositionState3, pausedCompositionState4)) {
                        PreconditionsKt.throwIllegalStateException("Unexpected state change from: " + pausedCompositionState3 + " to: " + pausedCompositionState4 + '.');
                    }
                    try {
                        this.invalidScopes = compositionContext.recomposePaused$runtime(compositionImpl, layoutNodeSubcompositionsState$$ExternalSyntheticLambda0, this.invalidScopes);
                        if (!this.state.compareAndSet(pausedCompositionState4, pausedCompositionState3)) {
                            PreconditionsKt.throwIllegalStateException("Unexpected state change from: " + pausedCompositionState4 + " to: " + pausedCompositionState3 + '.');
                        }
                        if (this.invalidScopes.isEmpty()) {
                            markComplete();
                        }
                        return isComplete();
                    } catch (Throwable th) {
                        PausedCompositionState pausedCompositionState5 = PausedCompositionState.Recomposing;
                        PausedCompositionState pausedCompositionState6 = PausedCompositionState.RecomposePending;
                        if (!this.state.compareAndSet(pausedCompositionState5, pausedCompositionState6)) {
                            PreconditionsKt.throwIllegalStateException("Unexpected state change from: " + pausedCompositionState5 + " to: " + pausedCompositionState6 + '.');
                        }
                        throw th;
                    }
                case 4:
                    ComposerKt.composeRuntimeError("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            this.state.set(PausedCompositionState.Invalid);
            throw e;
        }
    }
}
