package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DefaultSpecialEffectsController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ViewGroup f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ DefaultSpecialEffectsController.AnimationEffect f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.f$0;
        View view = this.f$1;
        DefaultSpecialEffectsController.AnimationEffect animationEffect = this.f$2;
        viewGroup.endViewTransition(view);
        animationEffect.animationInfo.operation.completeEffect(animationEffect);
    }
}
