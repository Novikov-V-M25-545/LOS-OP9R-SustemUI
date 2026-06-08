package com.android.wm.shell.compatui.letterbox.animations;

import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.view.animation.Interpolator;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.app.animation.Interpolators;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.compatui.letterbox.events.LetterboxState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxAnimationHandler implements Transitions.TransitionHandler {
    public static final Interpolator ANIMATION_INTERPOLATOR = Interpolators.EMPHASIZED;
    public final ShellExecutor animExecutor;
    public final LetterboxState letterboxState;
    public final Lazy mixedLetterboxController;
    public final RectEvaluator rectEvaluator = new RectEvaluator(new Rect());
    public final TransactionSupplier transactionSupplier;

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Transitions $transitions;
        public /* synthetic */ LetterboxAnimationHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.$transitions.addHandler(this.this$0);
        }
    }

    public LetterboxAnimationHandler(ShellInit shellInit, Transitions transitions, ShellExecutor shellExecutor, TransactionSupplier transactionSupplier, Lazy lazy, LetterboxState letterboxState) {
        this.animExecutor = shellExecutor;
        this.transactionSupplier = transactionSupplier;
        this.mixedLetterboxController = lazy;
        this.letterboxState = letterboxState;
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s: %s", new Object[]{"LetterboxAnimationHandler", "Initializing..."});
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$transitions = transitions;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (transitionInfo.getType() == 1023 && !transitionInfo.getChanges().isEmpty()) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(0);
            MixedLetterboxController mixedLetterboxController = (MixedLetterboxController) this.mixedLetterboxController.get();
            int i = this.letterboxState.lastInputSourceId;
            if (i >= 0) {
                LetterboxKey letterboxKey = new LetterboxKey(change.getEndDisplayId(), i);
                Rect endAbsBounds = change.getEndAbsBounds();
                Rect startAbsBounds = change.getStartAbsBounds();
                int i2 = change.getEndRelOffset().x;
                int i3 = change.getEndRelOffset().y;
                if (i2 != startAbsBounds.left || i3 != startAbsBounds.top) {
                    mixedLetterboxController.updateLetterboxSurfaceBounds(letterboxKey, transaction, endAbsBounds, startAbsBounds);
                    this.transactionSupplier.getClass();
                    SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
                    ShellExecutor shellExecutor = this.animExecutor;
                    RunnableC08521 runnableC08521 = new RunnableC08521();
                    runnableC08521.this$0 = this;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).execute(runnableC08521);
                    ValueAnimator duration = ValueAnimator.ofObject(this.rectEvaluator, startAbsBounds, new Rect(i2, i3, startAbsBounds.width() + i2, startAbsBounds.height() + i3)).setDuration(500L);
                    duration.setInterpolator(LetterboxAnimationHandler$startAnimation$2$1.INSTANCE);
                    LetterboxAnimationHandler$startAnimation$2$2 letterboxAnimationHandler$startAnimation$2$2 = new LetterboxAnimationHandler$startAnimation$2$2();
                    letterboxAnimationHandler$startAnimation$2$2.$finishTransaction = transaction2;
                    letterboxAnimationHandler$startAnimation$2$2.$finishCallback = transitionFinishCallback;
                    letterboxAnimationHandler$startAnimation$2$2.this$0 = this;
                    VarHandle.storeStoreFence();
                    duration.addListener(letterboxAnimationHandler$startAnimation$2$2);
                    LetterboxAnimationHandler$startAnimation$2$3 letterboxAnimationHandler$startAnimation$2$3 = new LetterboxAnimationHandler$startAnimation$2$3();
                    letterboxAnimationHandler$startAnimation$2$3.$info = transitionInfo;
                    letterboxAnimationHandler$startAnimation$2$3.$tx = transaction3;
                    letterboxAnimationHandler$startAnimation$2$3.$controller = mixedLetterboxController;
                    letterboxAnimationHandler$startAnimation$2$3.$key = letterboxKey;
                    letterboxAnimationHandler$startAnimation$2$3.$taskBounds = endAbsBounds;
                    VarHandle.storeStoreFence();
                    duration.addUpdateListener(letterboxAnimationHandler$startAnimation$2$3);
                    ShellExecutor shellExecutor2 = this.animExecutor;
                    LetterboxAnimationHandler$startAnimation$2$4 letterboxAnimationHandler$startAnimation$2$4 = new LetterboxAnimationHandler$startAnimation$2$4();
                    letterboxAnimationHandler$startAnimation$2$4.$info = transitionInfo;
                    letterboxAnimationHandler$startAnimation$2$4.$tx = transaction3;
                    letterboxAnimationHandler$startAnimation$2$4.$this_apply = duration;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor2).execute(letterboxAnimationHandler$startAnimation$2$4);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler$startAnimation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08521 implements Runnable {
        public /* synthetic */ LetterboxAnimationHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
        }
    }
}
