package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SpecialEffectsController$FragmentStateManagerOperation {
    public final List _effects;
    public final List completionListeners;
    public final List effects;
    public SpecialEffectsController$Operation$State finalState;
    public final Fragment fragment;
    public final FragmentStateManager fragmentStateManager;
    public boolean isAwaitingContainerChanges;
    public boolean isCanceled;
    public boolean isComplete;
    public boolean isSeeking;
    public boolean isStarted;
    public SpecialEffectsController$Operation$LifecycleImpact lifecycleImpact;

    public SpecialEffectsController$FragmentStateManagerOperation(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.mFragment;
        this.finalState = specialEffectsController$Operation$State;
        this.lifecycleImpact = specialEffectsController$Operation$LifecycleImpact;
        this.fragment = fragment;
        this.completionListeners = new ArrayList();
        this.isAwaitingContainerChanges = true;
        ArrayList arrayList = new ArrayList();
        this._effects = arrayList;
        this.effects = arrayList;
        this.fragmentStateManager = fragmentStateManager;
    }

    public final void cancel(ViewGroup viewGroup) {
        this.isStarted = false;
        if (this.isCanceled) {
            return;
        }
        this.isCanceled = true;
        if (this._effects.isEmpty()) {
            complete$fragment_release();
            return;
        }
        for (SpecialEffectsController$Effect specialEffectsController$Effect : CollectionsKt.toList(this.effects)) {
            if (!specialEffectsController$Effect.isCancelled) {
                specialEffectsController$Effect.onCancel(viewGroup);
            }
            specialEffectsController$Effect.isCancelled = true;
        }
    }

    public final void complete$fragment_release() {
        this.isStarted = false;
        if (!this.isComplete) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                toString();
            }
            this.isComplete = true;
            Iterator it = this.completionListeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.fragment.mTransitioning = false;
        this.fragmentStateManager.moveToExpectedState();
    }

    public final void completeEffect(SpecialEffectsController$Effect specialEffectsController$Effect) {
        if (this._effects.remove(specialEffectsController$Effect) && this._effects.isEmpty()) {
            complete$fragment_release();
        }
    }

    public final void mergeWith(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact) {
        int iOrdinal = specialEffectsController$Operation$LifecycleImpact.ordinal();
        Fragment fragment = this.fragment;
        if (iOrdinal == 0) {
            if (this.finalState != SpecialEffectsController$Operation$State.REMOVED) {
                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                    Objects.toString(this.finalState);
                    Objects.toString(specialEffectsController$Operation$State);
                }
                this.finalState = specialEffectsController$Operation$State;
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            if (this.finalState == SpecialEffectsController$Operation$State.REMOVED) {
                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                    Objects.toString(fragment);
                    Objects.toString(this.lifecycleImpact);
                }
                this.finalState = SpecialEffectsController$Operation$State.VISIBLE;
                this.lifecycleImpact = SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                this.isAwaitingContainerChanges = true;
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Objects.toString(fragment);
            Objects.toString(this.finalState);
            Objects.toString(this.lifecycleImpact);
        }
        this.finalState = SpecialEffectsController$Operation$State.REMOVED;
        this.lifecycleImpact = SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
        this.isAwaitingContainerChanges = true;
    }

    public final String toString() {
        StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbM.append(this.finalState);
        sbM.append(" lifecycleImpact = ");
        sbM.append(this.lifecycleImpact);
        sbM.append(" fragment = ");
        sbM.append(this.fragment);
        sbM.append('}');
        return sbM.toString();
    }
}
