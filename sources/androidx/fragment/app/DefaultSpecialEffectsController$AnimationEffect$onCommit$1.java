package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.DefaultSpecialEffectsController;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultSpecialEffectsController$AnimationEffect$onCommit$1 implements Animation.AnimationListener {
    public /* synthetic */ ViewGroup $container;
    public /* synthetic */ SpecialEffectsController$FragmentStateManagerOperation $operation;
    public /* synthetic */ View $viewToAnimate;
    public /* synthetic */ DefaultSpecialEffectsController.AnimationEffect this$0;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ViewGroup viewGroup = this.$container;
        View view = this.$viewToAnimate;
        DefaultSpecialEffectsController.AnimationEffect animationEffect = this.this$0;
        DefaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0 defaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0 = new DefaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0();
        defaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0.f$0 = viewGroup;
        defaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0.f$1 = view;
        defaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0.f$2 = animationEffect;
        VarHandle.storeStoreFence();
        viewGroup.post(defaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0);
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Objects.toString(this.$operation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Objects.toString(this.$operation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }
}
