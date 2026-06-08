package com.android.compose.animation.scene;

import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ObservableTransitionState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Transition implements ObservableTransitionState {
        public final ContentKey fromContent;
        public final SafeFlow isInPreviewStage;
        public final boolean isInitiatedByUserInput;
        public final SafeFlow isUserInputOngoing;
        public final SafeFlow progress;
        public final ContentKey toContent;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ChangeScene extends Transition {
            public Set currentOverlays;
            public SafeFlow currentScene;
            public SceneKey fromScene;
            public SceneKey toScene;
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class OverlayTransition extends Transition {
            public SafeFlow currentOverlays;
            public SceneKey currentScene;
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class ReplaceOverlay extends OverlayTransition {
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ShowOrHideOverlay extends OverlayTransition {
        }

        public Transition(ContentKey contentKey, ContentKey contentKey2, SafeFlow safeFlow, boolean z, SafeFlow safeFlow2, SafeFlow safeFlow3) {
            this.fromContent = contentKey;
            this.toContent = contentKey2;
            this.progress = safeFlow;
            this.isInitiatedByUserInput = z;
            this.isUserInputOngoing = safeFlow2;
            this.isInPreviewStage = safeFlow3;
        }

        public final String toString() {
            return StringsKt__IndentKt.trimMargin$default("Transition\n                |(from=" + this.fromContent + ",\n                | to=" + this.toContent + ",\n                | isInitiatedByUserInput=" + this.isInitiatedByUserInput + ",\n                | isUserInputOngoing=" + this.isUserInputOngoing + "\n                |)");
        }
    }

    static boolean isIdle$default(ObservableTransitionState observableTransitionState, SceneKey sceneKey, OverlayKey overlayKey, int i) {
        if ((i & 1) != 0) {
            sceneKey = null;
        }
        if ((i & 2) != 0) {
            overlayKey = null;
        }
        observableTransitionState.getClass();
        if (!(observableTransitionState instanceof Idle)) {
            return false;
        }
        if (sceneKey == null || Intrinsics.areEqual(((Idle) observableTransitionState).currentScene, sceneKey)) {
            return overlayKey == null || ((Idle) observableTransitionState).currentOverlays.contains(overlayKey);
        }
        return false;
    }

    static /* synthetic */ boolean isTransitioning$default(ObservableTransitionState observableTransitionState, ContentKey contentKey, ContentKey contentKey2, int i) {
        if ((i & 1) != 0) {
            contentKey = null;
        }
        if ((i & 2) != 0) {
            contentKey2 = null;
        }
        return observableTransitionState.isTransitioning(contentKey, contentKey2);
    }

    default boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
        if (!(this instanceof Transition)) {
            return false;
        }
        if (contentKey == null || Intrinsics.areEqual(((Transition) this).fromContent, contentKey)) {
            return contentKey2 == null || Intrinsics.areEqual(((Transition) this).toContent, contentKey2);
        }
        return false;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Idle implements ObservableTransitionState {
        public final Set currentOverlays;
        public final SceneKey currentScene;

        public Idle(SceneKey sceneKey) {
            this(sceneKey, EmptySet.INSTANCE);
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

        public final int hashCode() {
            return this.currentOverlays.hashCode() + (this.currentScene.identity.hashCode() * 31);
        }

        public final String toString() {
            return "Idle(currentScene=" + this.currentScene + ", currentOverlays=" + this.currentOverlays + ")";
        }

        public Idle(SceneKey sceneKey, Set set) {
            this.currentScene = sceneKey;
            this.currentOverlays = set;
        }
    }
}
