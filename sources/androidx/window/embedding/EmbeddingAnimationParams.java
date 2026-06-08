package androidx.window.embedding;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmbeddingAnimationParams {
    public EmbeddingAnimationBackground animationBackground;
    public AnimationSpec changeAnimation;
    public AnimationSpec closeAnimation;
    public AnimationSpec openAnimation;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationSpec {
        public static final AnimationSpec DEFAULT = new AnimationSpec(0);
        public static final AnimationSpec JUMP_CUT = new AnimationSpec(1);
        public final int value;

        public AnimationSpec(int i) {
            this.value = i;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof AnimationSpec) {
                return this.value == ((AnimationSpec) obj).value;
            }
            return false;
        }

        public final int hashCode() {
            return this.value * 31;
        }

        public final String toString() {
            int i = this.value;
            return i != 0 ? i != 1 ? SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown value: ") : "JUMP_CUT" : "DEFAULT";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingAnimationParams)) {
            return false;
        }
        EmbeddingAnimationParams embeddingAnimationParams = (EmbeddingAnimationParams) obj;
        return Intrinsics.areEqual(this.animationBackground, embeddingAnimationParams.animationBackground) && Intrinsics.areEqual(this.openAnimation, embeddingAnimationParams.openAnimation) && Intrinsics.areEqual(this.closeAnimation, embeddingAnimationParams.closeAnimation) && Intrinsics.areEqual(this.changeAnimation, embeddingAnimationParams.changeAnimation);
    }

    public final int hashCode() {
        return this.changeAnimation.hashCode() + ((this.closeAnimation.hashCode() + ((this.openAnimation.hashCode() + (this.animationBackground.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EmbeddingAnimationParams:{animationBackground=" + this.animationBackground + ", openAnimation=" + this.openAnimation + ", closeAnimation=" + this.closeAnimation + ", changeAnimation=" + this.changeAnimation + " }";
    }
}
