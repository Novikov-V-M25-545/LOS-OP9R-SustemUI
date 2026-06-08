package com.android.wm.shell.transition;

import android.animation.Animator;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import com.android.wm.shell.splitscreen.SplitScreenTransitions$$ExternalSyntheticLambda0;
import com.android.wm.shell.transition.DefaultMixedHandler;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultMixedTransition extends DefaultMixedHandler.MixedTransition {
    public ActivityEmbeddingController mActivityEmbeddingController;
    public BubbleTransitions mBubbleTransitions;
    public DesktopTasksController mDesktopTasksController;
    public UnfoldTransitionHandler mUnfoldHandler;

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        PipTransitionController pipTransitionController = this.mPipHandler;
        int i = this.mType;
        switch (i) {
            case 1:
                if (this.mAnimType == 1) {
                    SplitScreenTransitions splitScreenTransitions = this.mSplitHandler.mSplitTransitions;
                    if (splitScreenTransitions.mActiveRemoteHandler != null) {
                        return;
                    }
                    for (int size = splitScreenTransitions.mAnimations.size() - 1; size >= 0; size--) {
                        Animator animator = (Animator) splitScreenTransitions.mAnimations.get(size);
                        ShellExecutor shellExecutor = splitScreenTransitions.mTransitions.mAnimExecutor;
                        Objects.requireNonNull(animator);
                        SplitScreenTransitions$$ExternalSyntheticLambda0 splitScreenTransitions$$ExternalSyntheticLambda0 = new SplitScreenTransitions$$ExternalSyntheticLambda0(3);
                        splitScreenTransitions$$ExternalSyntheticLambda0.f$0 = animator;
                        VarHandle.storeStoreFence();
                        ((HandlerExecutor) shellExecutor).execute(splitScreenTransitions$$ExternalSyntheticLambda0);
                    }
                    pipTransitionController.end();
                    Transitions.TransitionHandler transitionHandler = this.mLeftoversHandler;
                    if (transitionHandler != null) {
                        transitionHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                        return;
                    }
                    return;
                }
                return;
            case 2:
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return;
            case 3:
                pipTransitionController.end();
                Transitions.TransitionHandler transitionHandler2 = this.mLeftoversHandler;
                if (transitionHandler2 != null) {
                    transitionHandler2.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                    return;
                }
                return;
            case 4:
            case 6:
            case 7:
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
            default:
                throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Playing a default mixed transition with unknown or illegal type: "));
            case 5:
                this.mKeyguardHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                return;
            case 8:
                this.mUnfoldHandler.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                return;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                pipTransitionController.end();
                this.mActivityEmbeddingController.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                return;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                this.mDesktopTasksController.getClass();
                return;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
            case 16:
                Transitions.TransitionHandler runningEnterTransition = this.mBubbleTransitions.getRunningEnterTransition(iBinder);
                if (runningEnterTransition != null) {
                    runningEnterTransition.mergeAnimation(iBinder, transitionInfo, transaction, transaction2, iBinder2, transitionFinishCallback);
                    return;
                }
                return;
        }
    }

    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        BubbleTransitions bubbleTransitions = this.mBubbleTransitions;
        PipTransitionController pipTransitionController = this.mPipHandler;
        int i = this.mType;
        if (i == 1) {
            pipTransitionController.onTransitionConsumed(iBinder, z, transaction);
        } else if (i == 3) {
            this.mLeftoversHandler.onTransitionConsumed(iBinder, z, transaction);
        } else if (i == 5) {
            this.mKeyguardHandler.onTransitionConsumed(iBinder, z, transaction);
        } else if (i == 8) {
            bubbleTransitions.getClass();
            this.mUnfoldHandler.getClass();
        } else if (i != 9) {
            switch (i) {
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    this.mDesktopTasksController.getClass();
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                case 16:
                    Transitions.TransitionHandler runningEnterTransition = bubbleTransitions.getRunningEnterTransition(iBinder);
                    if (runningEnterTransition != null) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7964970104831591562L, 3, Boolean.valueOf(z));
                        }
                        runningEnterTransition.onTransitionConsumed(iBinder, z, transaction);
                    }
                    break;
            }
        } else {
            pipTransitionController.onTransitionConsumed(iBinder, z, transaction);
            this.mActivityEmbeddingController.getClass();
        }
        if (this.mHasRequestToRemote) {
            this.mPlayer.mRemoteTransitionHandler.onTransitionConsumed(iBinder, z, transaction);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x05ee A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.wm.shell.transition.DefaultMixedHandler.MixedTransition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startAnimation(android.os.IBinder r21, android.window.TransitionInfo r22, android.view.SurfaceControl.Transaction r23, android.view.SurfaceControl.Transaction r24, com.android.wm.shell.transition.Transitions.TransitionFinishCallback r25) {
        /*
            Method dump skipped, instruction units count: 1868
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.DefaultMixedTransition.startAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
    }
}
