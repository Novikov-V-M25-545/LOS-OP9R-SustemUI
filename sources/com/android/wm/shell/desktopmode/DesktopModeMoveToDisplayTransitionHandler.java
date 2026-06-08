package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeMoveToDisplayTransitionHandler implements Transitions.TransitionHandler {
    public static final long ANIM_DURATION;
    public SurfaceControl.Transaction animationTransaction;
    public DisplayController displayController;
    public InteractionJankMonitor interactionJankMonitor;
    public Handler shellMainHandler;

    static {
        int i = Duration.$r8$clinit;
        ANIM_DURATION = DurationKt.toDuration(100, DurationUnit.MILLISECONDS);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (change.getStartDisplayId() != change.getEndDisplayId()) {
                arrayList.add(obj);
            }
        }
        int i = 0;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
            Rect endAbsBounds = change2.getEndAbsBounds();
            Point endRelOffset = change2.getEndRelOffset();
            transaction.setPosition(change2.getLeash(), endRelOffset.x, endRelOffset.y).setWindowCrop(change2.getLeash(), endAbsBounds.width(), endAbsBounds.height());
        }
        transaction.apply();
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(Duration.m2659getInWholeMillisecondsimpl(ANIM_DURATION));
            valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
            DesktopModeMoveToDisplayTransitionHandler$startAnimation$1$1$1 desktopModeMoveToDisplayTransitionHandler$startAnimation$1$1$1 = new DesktopModeMoveToDisplayTransitionHandler$startAnimation$1$1$1();
            desktopModeMoveToDisplayTransitionHandler$startAnimation$1$1$1.this$0 = this;
            desktopModeMoveToDisplayTransitionHandler$startAnimation$1$1$1.$it = (TransitionInfo.Change) obj3;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(desktopModeMoveToDisplayTransitionHandler$startAnimation$1$1$1);
            arrayList2.add(valueAnimatorOfFloat);
        }
        animatorSet.playTogether(arrayList2);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$changes = arrayList;
        anonymousClass2.$finishTransaction = transaction2;
        anonymousClass2.$finishCallback = transitionFinishCallback;
        VarHandle.storeStoreFence();
        animatorSet.addListener(anonymousClass2);
        animatorSet.start();
        return true;
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopModeMoveToDisplayTransitionHandler$startAnimation$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Animator.AnimatorListener {
        public /* synthetic */ List $changes;
        public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback;
        public /* synthetic */ SurfaceControl.Transaction $finishTransaction;
        public /* synthetic */ DesktopModeMoveToDisplayTransitionHandler this$0;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.$finishTransaction.apply();
            this.$finishCallback.onTransitionFinished(null);
            this.this$0.interactionJankMonitor.cancel(129);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.$finishTransaction.apply();
            this.$finishCallback.onTransitionFinished(null);
            this.this$0.interactionJankMonitor.end(129);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Context displayContext = this.this$0.displayController.getDisplayContext(((TransitionInfo.Change) this.$changes.get(0)).getEndDisplayId());
            if (displayContext == null) {
                return;
            }
            this.this$0.interactionJankMonitor.begin(((TransitionInfo.Change) this.$changes.get(0)).getLeash(), displayContext, this.this$0.shellMainHandler, 129);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
