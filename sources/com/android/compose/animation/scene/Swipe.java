package com.android.compose.animation.scene;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.SwipeDirection;
import com.android.compose.animation.scene.SwipeSource;
import com.android.compose.animation.scene.UserAction;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Swipe extends UserAction {
    public static final Companion Companion = null;
    public final SwipeDirection direction;
    public final SwipeSource fromSource;
    public final int pointerCount;
    public static final Swipe Up = new Swipe(SwipeDirection.Up);
    public static final Swipe Down = new Swipe(SwipeDirection.Down);
    public static final Swipe Start = new Swipe(SwipeDirection.Start);
    public static final Swipe End = new Swipe(SwipeDirection.End);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        /* JADX INFO: renamed from: Down-loWS4t8$default, reason: not valid java name */
        public static Swipe m839DownloWS4t8$default(int i, SwipeSource swipeSource, int i2) {
            Companion companion = Swipe.Companion;
            if ((i2 & 1) != 0) {
                i = 1;
            }
            if ((i2 & 4) != 0) {
                swipeSource = null;
            }
            return new Swipe(SwipeDirection.Down, i, swipeSource);
        }

        /* JADX INFO: renamed from: Up-loWS4t8$default, reason: not valid java name */
        public static Swipe m840UploWS4t8$default(SwipeSource swipeSource) {
            Companion companion = Swipe.Companion;
            return new Swipe(SwipeDirection.Up, 1, swipeSource);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Resolved extends UserAction.Resolved {
        public final SwipeDirection.Resolved direction;
        public final SwipeSource.Resolved fromSource;
        public final int pointerCount;
        public final PointerType pointerType;

        public Resolved(SwipeDirection.Resolved resolved, int i, SwipeSource.Resolved resolved2, PointerType pointerType) {
            this.direction = resolved;
            this.pointerCount = i;
            this.fromSource = resolved2;
            this.pointerType = pointerType;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Resolved)) {
                return false;
            }
            Resolved resolved = (Resolved) obj;
            return this.direction == resolved.direction && this.pointerCount == resolved.pointerCount && Intrinsics.areEqual(this.fromSource, resolved.fromSource) && Intrinsics.areEqual(this.pointerType, resolved.pointerType);
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.pointerCount, this.direction.hashCode() * 31, 31);
            SwipeSource.Resolved resolved = this.fromSource;
            int iHashCode = (iM + (resolved == null ? 0 : resolved.hashCode())) * 31;
            PointerType pointerType = this.pointerType;
            return iHashCode + (pointerType != null ? Integer.hashCode(pointerType.value) : 0);
        }

        public final String toString() {
            return "Resolved(direction=" + this.direction + ", pointerCount=" + this.pointerCount + ", fromSource=" + this.fromSource + ", pointerType=" + this.pointerType + ")";
        }
    }

    public Swipe(SwipeDirection swipeDirection, int i, SwipeSource swipeSource) {
        this.direction = swipeDirection;
        this.pointerCount = i;
        this.fromSource = swipeSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Swipe)) {
            return false;
        }
        Swipe swipe = (Swipe) obj;
        return this.direction == swipe.direction && this.pointerCount == swipe.pointerCount && Intrinsics.areEqual(this.fromSource, swipe.fromSource);
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.pointerCount, this.direction.hashCode() * 31, 961);
        SwipeSource swipeSource = this.fromSource;
        return iM + (swipeSource == null ? 0 : swipeSource.hashCode());
    }

    @Override // com.android.compose.animation.scene.UserAction
    public final UserAction.Resolved resolve$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(LayoutDirection layoutDirection) {
        SwipeDirection.Resolved resolved = (SwipeDirection.Resolved) this.direction.getResolve$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().invoke(layoutDirection);
        SwipeSource swipeSource = this.fromSource;
        return new Resolved(resolved, this.pointerCount, swipeSource != null ? swipeSource.resolve(layoutDirection) : null, null);
    }

    public final String toString() {
        return "Swipe(direction=" + this.direction + ", pointerCount=" + this.pointerCount + ", pointerType=null, fromSource=" + this.fromSource + ")";
    }

    public /* synthetic */ Swipe(SwipeDirection swipeDirection) {
        this(swipeDirection, 1, null);
    }
}
