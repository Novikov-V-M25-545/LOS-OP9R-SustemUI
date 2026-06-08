package com.android.compose.animation.scene;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class UserActionResult {
    public static final Companion Companion = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ChangeScene extends UserActionResult {
        public final boolean requiresFullDistanceSwipe;
        public final SceneKey toScene;
        public final TransitionKey transitionKey;

        public ChangeScene(SceneKey sceneKey, TransitionKey transitionKey, boolean z) {
            this.toScene = sceneKey;
            this.transitionKey = transitionKey;
            this.requiresFullDistanceSwipe = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChangeScene)) {
                return false;
            }
            ChangeScene changeScene = (ChangeScene) obj;
            return Intrinsics.areEqual(this.toScene, changeScene.toScene) && Intrinsics.areEqual(this.transitionKey, changeScene.transitionKey) && this.requiresFullDistanceSwipe == changeScene.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public final boolean getRequiresFullDistanceSwipe() {
            return this.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public final TransitionKey getTransitionKey() {
            return this.transitionKey;
        }

        public final int hashCode() {
            int iHashCode = this.toScene.identity.hashCode() * 31;
            TransitionKey transitionKey = this.transitionKey;
            return Boolean.hashCode(this.requiresFullDistanceSwipe) + ((iHashCode + (transitionKey == null ? 0 : transitionKey.identity.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeScene(toScene=");
            sb.append(this.toScene);
            sb.append(", transitionKey=");
            sb.append(this.transitionKey);
            sb.append(", requiresFullDistanceSwipe=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.requiresFullDistanceSwipe, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static ChangeScene invoke$default(SceneKey sceneKey, TransitionKey transitionKey, int i) {
            if ((i & 2) != 0) {
                transitionKey = null;
            }
            return new ChangeScene(sceneKey, transitionKey, false);
        }
    }

    public abstract boolean getRequiresFullDistanceSwipe();

    public abstract TransitionKey getTransitionKey();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HideOverlay extends UserActionResult {
        public final OverlayKey overlay;
        public final boolean requiresFullDistanceSwipe;
        public final TransitionKey transitionKey;

        public HideOverlay(OverlayKey overlayKey, TransitionKey transitionKey, boolean z) {
            this.overlay = overlayKey;
            this.transitionKey = transitionKey;
            this.requiresFullDistanceSwipe = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HideOverlay)) {
                return false;
            }
            HideOverlay hideOverlay = (HideOverlay) obj;
            return Intrinsics.areEqual(this.overlay, hideOverlay.overlay) && Intrinsics.areEqual(this.transitionKey, hideOverlay.transitionKey) && this.requiresFullDistanceSwipe == hideOverlay.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public final boolean getRequiresFullDistanceSwipe() {
            return this.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public final TransitionKey getTransitionKey() {
            return this.transitionKey;
        }

        public final int hashCode() {
            int iHashCode = this.overlay.identity.hashCode() * 31;
            TransitionKey transitionKey = this.transitionKey;
            return Boolean.hashCode(this.requiresFullDistanceSwipe) + ((iHashCode + (transitionKey == null ? 0 : transitionKey.identity.hashCode())) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("HideOverlay(overlay=");
            sb.append(this.overlay);
            sb.append(", transitionKey=");
            sb.append(this.transitionKey);
            sb.append(", requiresFullDistanceSwipe=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.requiresFullDistanceSwipe, ")");
        }

        public /* synthetic */ HideOverlay(OverlayKey overlayKey) {
            this(overlayKey, null, false);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShowOverlay extends UserActionResult {
        public final HideCurrentOverlays hideCurrentOverlays;
        public final OverlayKey overlay;
        public final boolean requiresFullDistanceSwipe;
        public final TransitionKey transitionKey;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class HideCurrentOverlays {

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class All extends HideCurrentOverlays {
                public static final All INSTANCE = new All();
                public static final All INSTANCE$1 = new All();
            }

            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class Some extends HideCurrentOverlays {
                public Set overlays;
            }
        }

        public ShowOverlay(OverlayKey overlayKey, TransitionKey transitionKey, boolean z, HideCurrentOverlays hideCurrentOverlays) {
            this.overlay = overlayKey;
            this.transitionKey = transitionKey;
            this.requiresFullDistanceSwipe = z;
            this.hideCurrentOverlays = hideCurrentOverlays;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowOverlay)) {
                return false;
            }
            ShowOverlay showOverlay = (ShowOverlay) obj;
            return Intrinsics.areEqual(this.overlay, showOverlay.overlay) && Intrinsics.areEqual(this.transitionKey, showOverlay.transitionKey) && this.requiresFullDistanceSwipe == showOverlay.requiresFullDistanceSwipe && Intrinsics.areEqual(this.hideCurrentOverlays, showOverlay.hideCurrentOverlays);
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public final boolean getRequiresFullDistanceSwipe() {
            return this.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public final TransitionKey getTransitionKey() {
            return this.transitionKey;
        }

        public final int hashCode() {
            int iHashCode = this.overlay.identity.hashCode() * 31;
            TransitionKey transitionKey = this.transitionKey;
            return this.hideCurrentOverlays.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (transitionKey == null ? 0 : transitionKey.identity.hashCode())) * 31, 31, this.requiresFullDistanceSwipe);
        }

        public final String toString() {
            return "ShowOverlay(overlay=" + this.overlay + ", transitionKey=" + this.transitionKey + ", requiresFullDistanceSwipe=" + this.requiresFullDistanceSwipe + ", hideCurrentOverlays=" + this.hideCurrentOverlays + ")";
        }

        public /* synthetic */ ShowOverlay(OverlayKey overlayKey, HideCurrentOverlays.Some some, int i) {
            this(overlayKey, null, false, (i & 8) != 0 ? HideCurrentOverlays.All.INSTANCE$1 : some);
        }
    }
}
