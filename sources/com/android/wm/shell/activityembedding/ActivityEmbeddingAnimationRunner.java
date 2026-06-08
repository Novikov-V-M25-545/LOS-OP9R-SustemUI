package com.android.wm.shell.activityembedding;

import android.animation.Animator;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationAdapter;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityEmbeddingAnimationRunner {
    public Animator mActiveAnimator;
    ActivityEmbeddingAnimationSpec mAnimationSpec;
    public ActivityEmbeddingController mController;

    public static void calculateParentBounds(TransitionInfo.Change change, Rect rect) {
        Point endParentSize = change.getEndParentSize();
        if (endParentSize.equals(0, 0)) {
            return;
        }
        Point endRelOffset = change.getEndRelOffset();
        Point point = new Point(change.getEndAbsBounds().left, change.getEndAbsBounds().top);
        Point point2 = new Point(point.x - endRelOffset.x, point.y - endRelOffset.y);
        int i = point2.x;
        int i2 = point2.y;
        rect.set(i, i2, endParentSize.x + i, endParentSize.y + i2);
    }

    public static List createOpenCloseAnimationAdapters(TransitionInfo transitionInfo, boolean z, ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda1 activityEmbeddingAnimationRunner$$ExternalSyntheticLambda1, SurfaceControl.Transaction transaction) {
        SurfaceControl orCreateScreenshot;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (TransitionUtil.isOpeningType(change.getMode())) {
                arrayList.add(change);
                rect.union(change.getEndAbsBounds());
            } else {
                arrayList2.add(change);
                rect2.union(change.getStartAbsBounds());
                rect2.union(change.getEndAbsBounds());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 1000;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            TransitionInfo.Change change2 = (TransitionInfo.Change) arrayList.get(i2);
            Animation animation = activityEmbeddingAnimationRunner$$ExternalSyntheticLambda1.get(transitionInfo, change2, rect);
            if (shouldUseJumpCutForAnimation(animation)) {
                return new ArrayList();
            }
            ActivityEmbeddingAnimationAdapter activityEmbeddingAnimationAdapter = new ActivityEmbeddingAnimationAdapter(animation, change2, change2.getLeash(), rect, transitionInfo.getRoot(TransitionUtil.rootIndexFor(change2, transitionInfo)));
            if (z) {
                activityEmbeddingAnimationAdapter.mOverrideLayer = i;
                i++;
            }
            arrayList3.add(activityEmbeddingAnimationAdapter);
            i2 = i3;
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            TransitionInfo.Change change3 = (TransitionInfo.Change) obj;
            if ((!TransitionUtil.isClosingType(change3.getMode()) ? false : !change3.getStartAbsBounds().equals(change3.getEndAbsBounds())) && (orCreateScreenshot = getOrCreateScreenshot(change3, change3, transaction)) != null) {
                ActivityEmbeddingAnimationAdapter.SnapshotAdapter snapshotAdapter = new ActivityEmbeddingAnimationAdapter.SnapshotAdapter(new AlphaAnimation(1.0f, 1.0f), change3, orCreateScreenshot, change3.getEndAbsBounds(), transitionInfo.getRoot(TransitionUtil.rootIndexFor(change3, transitionInfo)));
                if (!z) {
                    snapshotAdapter.mOverrideLayer = i;
                    i++;
                }
                arrayList3.add(snapshotAdapter);
            }
            int i5 = i;
            Animation animation2 = activityEmbeddingAnimationRunner$$ExternalSyntheticLambda1.get(transitionInfo, change3, rect2);
            if (shouldUseJumpCutForAnimation(animation2)) {
                return new ArrayList();
            }
            ActivityEmbeddingAnimationAdapter activityEmbeddingAnimationAdapter2 = new ActivityEmbeddingAnimationAdapter(animation2, change3, change3.getLeash(), rect2, transitionInfo.getRoot(TransitionUtil.rootIndexFor(change3, transitionInfo)));
            if (z) {
                i = i5;
            } else {
                activityEmbeddingAnimationAdapter2.mOverrideLayer = i5;
                i = i5 + 1;
            }
            arrayList3.add(activityEmbeddingAnimationAdapter2);
        }
        return arrayList3;
    }

    public static SurfaceControl getOrCreateScreenshot(TransitionInfo.Change change, TransitionInfo.Change change2, SurfaceControl.Transaction transaction) {
        SurfaceControl snapshot = change.getSnapshot();
        if (snapshot != null) {
            transaction.reparent(snapshot, change2.getLeash());
            return snapshot;
        }
        Rect rect = new Rect(change.getStartAbsBounds());
        rect.offsetTo(0, 0);
        return ScreenshotUtils.takeScreenshot(transaction, change.getLeash(), change2.getLeash(), rect, Integer.MAX_VALUE);
    }

    public static boolean shouldUseJumpCutForAnimation(Animation animation) {
        return animation.getDuration() == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x014d, code lost:
    
        if (r3.getEndAbsBounds().equals(r10.getStartAbsBounds()) != false) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:214:0x05cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator createAnimator(android.window.TransitionInfo r30, android.view.SurfaceControl.Transaction r31, android.view.SurfaceControl.Transaction r32, java.lang.Runnable r33, java.util.List r34) {
        /*
            Method dump skipped, instruction units count: 1710
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationRunner.createAnimator(android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, java.lang.Runnable, java.util.List):android.animation.Animator");
    }

    /* JADX INFO: renamed from: com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationRunner$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public /* synthetic */ ActivityEmbeddingAnimationRunner this$0;
        public /* synthetic */ List val$adapters;
        public /* synthetic */ Runnable val$animationFinishCallback;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Iterator it = this.val$adapters.iterator();
            while (it.hasNext()) {
                ((ActivityEmbeddingAnimationAdapter) it.next()).onAnimationEnd(transaction);
            }
            transaction.apply();
            this.this$0.mActiveAnimator = null;
            this.val$animationFinishCallback.run();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
