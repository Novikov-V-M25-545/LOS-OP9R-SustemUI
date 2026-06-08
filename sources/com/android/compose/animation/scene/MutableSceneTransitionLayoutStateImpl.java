package com.android.compose.animation.scene;

import android.util.Log;
import androidx.compose.material3.MotionScheme;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MutableSceneTransitionLayoutStateImpl implements MutableSceneTransitionLayoutState {
    public Function1 canChangeScene;
    public Function1 canHideOverlay;
    public Function1 canShowOverlay;
    public Thread creationThread;
    public boolean deferTransitionProgress;
    public Set finishedTransitions;
    public MotionScheme motionScheme;
    public Function1 onTransitionEnd;
    public Function1 onTransitionStart;
    public DerivedSnapshotState transformationFactoriesWithElevation$delegate;
    public ParcelableSnapshotMutableState transitionStates$delegate;
    public SceneTransitions transitions;

    /* JADX INFO: renamed from: com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$startTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return MutableSceneTransitionLayoutStateImpl.this.startTransition(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl$startTransitionImmediately$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05551 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $chain;
        final /* synthetic */ TransitionState.Transition $transition;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05551(TransitionState.Transition transition, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$transition = transition;
            this.$chain = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MutableSceneTransitionLayoutStateImpl.this.new C05551(this.$transition, this.$chain, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05551) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = MutableSceneTransitionLayoutStateImpl.this;
                TransitionState.Transition transition = this.$transition;
                boolean z = this.$chain;
                this.label = 1;
                if (mutableSceneTransitionLayoutStateImpl.startTransition(transition, z, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void checkThread$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.creationThread;
        if (threadCurrentThread == thread) {
            return;
        }
        throw new IllegalStateException(StringsKt__IndentKt.trimIndent("\n                    Only the original thread that created a SceneTransitionLayoutState can mutate it\n                      Expected: " + thread.getName() + "\n                      Current: " + threadCurrentThread.getName() + "\n                ").toString());
    }

    public final void finishTransition(TransitionState.Transition transition) {
        checkThread$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if (this.finishedTransitions.contains(transition)) {
            return;
        }
        CoroutineScopeKt.cancel(transition.getCoroutineScope$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null);
        List transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if (transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.contains(transition)) {
            Log.i("SceneTransitionLayoutState", "finishTransition(transition=" + transition + ")");
            int size = transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
            for (int i = 0; i < size; i++) {
                if (!(((TransitionState) transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i)) instanceof TransitionState.Transition)) {
                    throw new IllegalStateException("Check failed.");
                }
            }
            this.finishedTransitions.add(transition);
            if (this.finishedTransitions.size() != transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size()) {
                return;
            }
            TransitionState transitionState = (TransitionState) CollectionsKt.last(transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout);
            int size2 = transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!CollectionsKt.contains(this.finishedTransitions, (TransitionState) transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i2))) {
                    return;
                }
            }
            TransitionState.Idle idle = new TransitionState.Idle(transitionState.getCurrentScene(), transitionState.getCurrentOverlays());
            Log.i("SceneTransitionLayoutState", "all transitions finished. idle=" + idle);
            this.finishedTransitions.clear();
            this.transitionStates$delegate.setValue(Collections.singletonList(idle));
        }
    }

    public final Set getCurrentOverlays() {
        return getTransitionState().getCurrentOverlays();
    }

    public final SceneKey getCurrentScene() {
        return getTransitionState().getCurrentScene();
    }

    public final List getCurrentTransitions() {
        if (!(CollectionsKt.last(getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) instanceof TransitionState.Idle)) {
            return getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }
        if (getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() == 1) {
            return EmptyList.INSTANCE;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public final TransitionState getTransitionState() {
        return (TransitionState) getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(CollectionsKt__CollectionsKt.getLastIndex(getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout()));
    }

    public final List getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return (List) this.transitionStates$delegate.getValue();
    }

    public final void hideOverlay(OverlayKey overlayKey, CoroutineScope coroutineScope, TransitionKey transitionKey) {
        checkThread$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        TransitionState transitionState = getTransitionState();
        if (transitionState.getCurrentOverlays().contains(overlayKey)) {
            SceneKey currentScene = transitionState.getCurrentScene();
            if (transitionState instanceof TransitionState.Transition.ShowOrHideOverlay) {
                TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay = (TransitionState.Transition.ShowOrHideOverlay) transitionState;
                if (Intrinsics.areEqual(showOrHideOverlay.overlay, overlayKey) && Intrinsics.areEqual(showOrHideOverlay.fromOrToScene, currentScene)) {
                    AnimateOverlayKt.showOrHideOverlay(coroutineScope, this, overlayKey, currentScene, false, transitionKey, showOrHideOverlay, Intrinsics.areEqual(overlayKey, showOrHideOverlay.toContent));
                    return;
                }
            }
            AnimateOverlayKt.showOrHideOverlay(coroutineScope, this, overlayKey, currentScene, false, transitionKey, null, false);
        }
    }

    public final boolean isElevationPossible$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(ElementKey elementKey, ContentKey contentKey) {
        DerivedSnapshotState derivedSnapshotState = this.transformationFactoriesWithElevation$delegate;
        if (!((List) derivedSnapshotState.getValue()).isEmpty()) {
            List list = (List) derivedSnapshotState.getValue();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                SharedElementTransformation.Factory factory = (SharedElementTransformation.Factory) list.get(i);
                if (Intrinsics.areEqual(factory.elevateInContent, contentKey) && (elementKey == null || factory.matcher.matches(elementKey, contentKey))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public final boolean isIdle(ContentKey contentKey) {
        return getTransitionState().isIdle(contentKey);
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public final boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
        TransitionState.Transition currentTransition = getCurrentTransition();
        if (currentTransition == null) {
            return false;
        }
        return currentTransition.isTransitioning(contentKey, contentKey2);
    }

    public final void snapTo(SceneKey sceneKey, Set set) {
        Log.i("SceneTransitionLayoutState", "snapTo(scene=" + sceneKey + ", overlays=" + set + ")");
        checkThread$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        List currentTransitions = getCurrentTransitions();
        int size = currentTransitions.size();
        for (int i = 0; i < size; i++) {
            finishTransition((TransitionState.Transition) currentTransitions.get(i));
        }
        if (getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() != 1) {
            throw new IllegalStateException("Check failed.");
        }
        if (!getCurrentTransitions().isEmpty()) {
            throw new IllegalStateException("Check failed.");
        }
        this.transitionStates$delegate.setValue(Collections.singletonList(new TransitionState.Idle(sceneKey, set)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object startTransition(com.android.compose.animation.scene.content.state.TransitionState.Transition r9, boolean r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.startTransition(com.android.compose.animation.scene.content.state.TransitionState$Transition, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Job startTransitionImmediately(CoroutineScope coroutineScope, TransitionState.Transition transition, boolean z) {
        return BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new C05551(transition, z, null), 1);
    }

    public final void startTransitionInternal(TransitionState.Transition transition, boolean z) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.transitionStates$delegate;
        TransitionState transitionState = (TransitionState) CollectionsKt.last(getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        if (transitionState instanceof TransitionState.Idle) {
            if (getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() != 1) {
                throw new IllegalStateException("Check failed.");
            }
            parcelableSnapshotMutableState.setValue(Collections.singletonList(transition));
            return;
        }
        if (!(transitionState instanceof TransitionState.Transition)) {
            throw new NoWhenBranchMatchedException();
        }
        ((TransitionState.Transition) transitionState).freezeAndAnimateToCurrentState();
        boolean z2 = getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() >= 100;
        if (z && !z2) {
            parcelableSnapshotMutableState.setValue(CollectionsKt.plus(getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), transition));
            return;
        }
        if (z2) {
            StringBuilder sb = new StringBuilder("Potential leak detected in SceneTransitionLayoutState!\n  Some transition(s) never called STLState.finishTransition().\n");
            sb.append("  Transitions (size=" + getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() + "):");
            sb.append('\n');
            List transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout = getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
            int size = transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
            for (int i = 0; i < size; i++) {
                TransitionState.Transition transition2 = (TransitionState.Transition) ((TransitionState) transitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i));
                ContentKey contentKey = transition2.fromContent;
                ContentKey contentKey2 = transition2.toContent;
                sb.append("  [" + (this.finishedTransitions.contains(transition2) ? "x" : " ") + "] " + contentKey + " => " + contentKey2 + " (" + transition2 + ")");
                sb.append('\n');
            }
            Log.wtf("SceneTransitionLayoutState", sb.toString());
        }
        List currentTransitions = getCurrentTransitions();
        int size2 = currentTransitions.size();
        for (int i2 = 0; i2 < size2; i2++) {
            finishTransition((TransitionState.Transition) currentTransitions.get(i2));
        }
        if (getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().size() != 1) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(getTransitionStates$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(0) instanceof TransitionState.Idle)) {
            throw new IllegalStateException("Check failed.");
        }
        parcelableSnapshotMutableState.setValue(Collections.singletonList(transition));
    }

    public static /* synthetic */ void getFinishedTransitions$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout$annotations() {
    }
}
