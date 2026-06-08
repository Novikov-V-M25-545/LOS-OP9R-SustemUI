package androidx.compose.animation.core;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VectorizedAnimationSpecKt$createSpringAnimations$1 implements Animations {
    public final /* synthetic */ int $r8$classId;
    public Object anims;

    public /* synthetic */ VectorizedAnimationSpecKt$createSpringAnimations$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.animation.core.Animations
    public final FloatAnimationSpec get(int i) {
        switch (this.$r8$classId) {
            case 0:
                return ((FloatSpringSpec[]) this.anims)[i];
            default:
                return (FloatSpringSpec) this.anims;
        }
    }
}
