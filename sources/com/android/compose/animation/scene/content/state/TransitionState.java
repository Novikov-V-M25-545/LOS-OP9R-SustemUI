package com.android.compose.animation.scene.content.state;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl;
import com.android.compose.animation.scene.TransformationSpec;
import com.android.compose.animation.scene.TransformationSpecImpl;
import com.android.compose.animation.scene.TransitionKey;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface TransitionState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Idle implements TransitionState {
        public final Set currentOverlays;
        public final SceneKey currentScene;

        public Idle(SceneKey sceneKey, Set set) {
            this.currentScene = sceneKey;
            this.currentOverlays = set;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) obj;
            return Intrinsics.areEqual(this.currentScene, idle.currentScene) && Intrinsics.areEqual(this.currentOverlays, idle.currentOverlays);
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public final Set getCurrentOverlays() {
            return this.currentOverlays;
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public final SceneKey getCurrentScene() {
            return this.currentScene;
        }

        public final int hashCode() {
            return this.currentOverlays.hashCode() + (this.currentScene.identity.hashCode() * 31);
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public final boolean isIdle(ContentKey contentKey) {
            return contentKey == null || contentKey.equals(this.currentScene) || CollectionsKt.contains(this.currentOverlays, contentKey);
        }

        public final String toString() {
            return "Idle(currentScene=" + this.currentScene + ", currentOverlays=" + this.currentOverlays + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Transition implements TransitionState {
        public CoroutineScope _coroutineScope;
        public Integer _cuj;
        public Set currentOverlaysWhenTransitionStarted;
        public SceneKey currentSceneWhenTransitionStarted;
        public final ContentKey fromContent;
        public Animatable interruptionDecay;
        public final ParcelableSnapshotMutableState isProgressStable$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        public TransformationSpecImpl previewTransformationSpec;
        public final Transition replacedTransition;
        public final ContentKey toContent;
        public TransformationSpecImpl transformationSpec;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class ChangeScene extends Transition {
            public final SceneKey fromScene;
            public final SceneKey toScene;

            public ChangeScene(SceneKey sceneKey, SceneKey sceneKey2, Transition transition) {
                super(sceneKey, sceneKey2, transition);
                this.fromScene = sceneKey;
                this.toScene = sceneKey2;
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState
            public final Set getCurrentOverlays() {
                Set set = this.currentOverlaysWhenTransitionStarted;
                if (set != null) {
                    return set;
                }
                return null;
            }

            public final String toString() {
                return "ChangeScene(fromScene=" + this.fromScene + ", toScene=" + this.toScene + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class ShowOrHideOverlay extends Transition {
            public DerivedSnapshotState currentOverlays$delegate;
            public final SceneKey fromOrToScene;
            public final OverlayKey overlay;

            public ShowOrHideOverlay(OverlayKey overlayKey, SceneKey sceneKey, ContentKey contentKey, ContentKey contentKey2, ShowOrHideOverlay showOrHideOverlay) {
                super(contentKey, contentKey2, showOrHideOverlay);
                TransitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0 transitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0 = new TransitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0();
                transitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.currentOverlays$delegate = SnapshotStateKt.derivedStateOf(transitionState$Transition$OverlayTransition$$ExternalSyntheticLambda0);
                this.overlay = overlayKey;
                this.fromOrToScene = sceneKey;
                if (Intrinsics.areEqual(contentKey, sceneKey) && Intrinsics.areEqual(contentKey2, overlayKey)) {
                    return;
                }
                if (Intrinsics.areEqual(contentKey, overlayKey) && Intrinsics.areEqual(contentKey2, sceneKey)) {
                    return;
                }
                StringBuilder sb = new StringBuilder("invalid ShowOrHideOverlay transition:\n");
                sb.append("  fromContent: " + contentKey);
                sb.append('\n');
                sb.append("  toContent: " + contentKey2);
                sb.append('\n');
                sb.append("  fromOrToScene: " + sceneKey);
                sb.append('\n');
                sb.append("  overlay: " + overlayKey);
                sb.append('\n');
                throw new IllegalStateException(sb.toString().toString());
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState
            public final Set getCurrentOverlays() {
                return (Set) this.currentOverlays$delegate.getValue();
            }

            @Override // com.android.compose.animation.scene.content.state.TransitionState
            public final SceneKey getCurrentScene() {
                SceneKey sceneKey = this.currentSceneWhenTransitionStarted;
                if (sceneKey != null) {
                    return sceneKey;
                }
                return null;
            }

            public abstract boolean isEffectivelyShown();

            public final String toString() {
                ContentKey contentKey = this.toContent;
                OverlayKey overlayKey = this.overlay;
                boolean zAreEqual = Intrinsics.areEqual(overlayKey, contentKey);
                StringBuilder sb = new StringBuilder("ShowOrHideOverlay(overlay=");
                sb.append(overlayKey);
                sb.append(", fromOrToScene=");
                sb.append(this.fromOrToScene);
                sb.append(", isShowing=");
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, zAreEqual, ")");
            }
        }

        public Transition(ContentKey contentKey, ContentKey contentKey2, Transition transition) {
            this.fromContent = contentKey;
            this.toContent = contentKey2;
            this.replacedTransition = transition;
            TransformationSpec.Companion.getClass();
            this.transformationSpec = TransformationSpec.Companion.Empty;
            if (Intrinsics.areEqual(contentKey, contentKey2)) {
                throw new IllegalStateException(("fromContent (" + contentKey + ") and toContent (" + contentKey2 + ") cannot be the same").toString());
            }
            if (transition != null) {
                if (Intrinsics.areEqual(transition.fromContent, contentKey) && Intrinsics.areEqual(transition.toContent, contentKey2)) {
                    return;
                }
                StringBuilder sb = new StringBuilder("invalid replacedTransition:\n");
                sb.append("  fromContent: " + contentKey);
                sb.append('\n');
                sb.append("  toContent: " + contentKey2);
                sb.append('\n');
                sb.append("  replacedTransition.fromContent: " + transition.fromContent);
                sb.append('\n');
                sb.append("  replacedTransition.toContent: " + transition.toContent);
                sb.append('\n');
                throw new IllegalStateException(sb.toString().toString());
            }
        }

        public abstract void freezeAndAnimateToCurrentState();

        public final CoroutineScope getCoroutineScope$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            CoroutineScope coroutineScope = this._coroutineScope;
            if (coroutineScope != null) {
                return coroutineScope;
            }
            throw new IllegalStateException("Transition.coroutineScope can only be accessed once the transition was started ");
        }

        public TransitionKey getKey() {
            return null;
        }

        public float getPreviewProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            return 0.0f;
        }

        public abstract float getProgress();

        public abstract float getProgressVelocity();

        public final float interruptionProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneTransitionLayoutImpl sceneTransitionLayoutImpl) {
            Transition transition = this.replacedTransition;
            if (transition != null) {
                return transition.interruptionProgress$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(sceneTransitionLayoutImpl);
            }
            Animatable Animatable = this.interruptionDecay;
            if (Animatable == null) {
                Animatable = AnimatableKt.Animatable(1.0f, 0.001f);
                BuildersKt.launch$default(sceneTransitionLayoutImpl.animationScope, null, null, new TransitionState$Transition$interruptionProgress$create$1(Animatable, sceneTransitionLayoutImpl, null), 3);
                this.interruptionDecay = Animatable;
            }
            return ((Number) Animatable.internalState.value$delegate.getValue()).floatValue();
        }

        @Override // com.android.compose.animation.scene.content.state.TransitionState
        public final boolean isIdle(ContentKey contentKey) {
            return false;
        }

        public boolean isInPreviewStage$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
            return false;
        }

        public abstract boolean isInitiatedByUserInput();

        public final boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
            if (contentKey == null || Intrinsics.areEqual(this.fromContent, contentKey)) {
                return contentKey2 == null || Intrinsics.areEqual(this.toContent, contentKey2);
            }
            return false;
        }

        public abstract boolean isUserInputOngoing();

        public abstract Object run(Continuation continuation);

        public final Object runInternal$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(Continuation continuation) {
            if (this._coroutineScope != null) {
                throw new IllegalStateException("A Transition can be started only once.");
            }
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new TransitionState$Transition$runInternal$3(this, null));
            return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
        }
    }

    Set getCurrentOverlays();

    SceneKey getCurrentScene();

    boolean isIdle(ContentKey contentKey);
}
