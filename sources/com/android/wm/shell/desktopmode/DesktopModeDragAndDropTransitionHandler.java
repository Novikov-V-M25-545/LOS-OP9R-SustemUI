package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.dagger.WMShellModule$$ExternalSyntheticLambda1;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.animation.PhysicsAnimatorKt;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeDragAndDropTransitionHandler implements Transitions.TransitionHandler {
    public DesktopModeDragAndDropAnimatorHelper animatorHelper;
    public List pendingTransitionTokens;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopModeDragAndDropTransitionHandler$startAnimation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ IBinder $transition;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return Intrinsics.areEqual(((Pair) obj).getFirst(), this.$transition);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        DragEvent dragEvent;
        Iterator it = this.pendingTransitionTokens.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Pair) next).getFirst(), iBinder)) {
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null || (dragEvent = (DragEvent) pair.getSecond()) == null) {
            return false;
        }
        startAnimation(transitionInfo, dragEvent, transaction, transitionFinishCallback);
        List list = this.pendingTransitionTokens;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$transition = iBinder;
        VarHandle.storeStoreFence();
        ((ArrayList) list).removeIf(anonymousClass1);
        return true;
    }

    public final void startAnimation(TransitionInfo transitionInfo, DragEvent dragEvent, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback) {
        DesktopModeDragAndDropAnimator desktopModeDragAndDropAnimator;
        ActivityManager.RunningTaskInfo taskInfo;
        Rect rect = new Rect((int) dragEvent.getX(), (int) dragEvent.getY(), dragEvent.getDragSurface().getWidth() + ((int) dragEvent.getX()), dragEvent.getDragSurface().getHeight() + ((int) dragEvent.getY()));
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            change.getClass();
            if (change.getTaskInfo() != null && ((taskInfo = change.getTaskInfo()) == null || taskInfo.taskId != -1)) {
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                if (taskInfo2 != null && taskInfo2.getWindowingMode() == 5 && change.getMode() == 1) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.size() == 1) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) CollectionsKt.first((List) arrayList);
            SurfaceControl leash = change2.getLeash();
            Rect endAbsBounds = change2.getEndAbsBounds();
            transaction.hide(leash).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).apply();
            WMShellModule$$ExternalSyntheticLambda1 wMShellModule$$ExternalSyntheticLambda1 = this.animatorHelper.transactionSupplier;
            SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
            final DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 = new DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0();
            desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0.f$0 = transaction2;
            desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0.f$1 = change2;
            VarHandle.storeStoreFence();
            final DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1 desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1 = new DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1(0);
            desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1.f$0 = transitionFinishCallback;
            VarHandle.storeStoreFence();
            if (DesktopExperienceFlags.ENABLE_DESKTOP_TAB_TEARING_LAUNCH_ANIMATION.isTrue()) {
                SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
                float f = SpringDragToDesktopTransitionHandler.POSITION_SPRING_STIFFNESS;
                float f2 = SpringDragToDesktopTransitionHandler.POSITION_SPRING_DAMPING_RATIO;
                WeakHashMap weakHashMap = PhysicsAnimatorKt.animators;
                float f3 = SpringDragToDesktopTransitionHandler.SIZE_SPRING_STIFFNESS;
                float f4 = SpringDragToDesktopTransitionHandler.SIZE_SPRING_DAMPING_RATIO;
                Rect endAbsBounds2 = change2.getEndAbsBounds();
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(new Rect(rect));
                float f5 = endAbsBounds2.left;
                companion.getClass();
                companion.springConfigs.put(FloatProperties.RECT_X, new PhysicsAnimator.SpringConfig(f, f2, 0.0f, f5));
                companion.springConfigs.put(FloatProperties.RECT_Y, new PhysicsAnimator.SpringConfig(f, f2, 0.0f, endAbsBounds2.top));
                companion.springConfigs.put(FloatProperties.RECT_WIDTH, new PhysicsAnimator.SpringConfig(f3, f4, 0.0f, endAbsBounds2.width()));
                companion.springConfigs.put(FloatProperties.RECT_HEIGHT, new PhysicsAnimator.SpringConfig(f3, f4, 0.0f, endAbsBounds2.height()));
                DesktopModeDragAndDropAnimatorHelper$createSpringAnimator$1 desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1 = new DesktopModeDragAndDropAnimatorHelper$createSpringAnimator$1();
                desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1.$hasCalledStart = ref$BooleanRef;
                desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1.$onStart = desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0;
                desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1.$draggedTaskBounds = rect;
                desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1.$endBounds = endAbsBounds2;
                desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1.$transaction = transaction3;
                desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1.$change = change2;
                VarHandle.storeStoreFence();
                companion.updateListeners.add(desktopModeDragAndDropAnimatorHelper$createSpringAnimator$1);
                DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1 desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda12 = new DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1(1);
                desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda12.f$0 = desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1;
                VarHandle.storeStoreFence();
                companion.withEndActions(desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda12);
                DesktopModeDragAndDropSpringAnimator desktopModeDragAndDropSpringAnimator = new DesktopModeDragAndDropSpringAnimator();
                desktopModeDragAndDropSpringAnimator.animator = companion;
                VarHandle.storeStoreFence();
                desktopModeDragAndDropAnimator = desktopModeDragAndDropSpringAnimator;
            } else {
                SurfaceControl.Transaction transaction4 = new SurfaceControl.Transaction();
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.setDuration(300L);
                valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimatorHelper$createAlphaAnimator$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1.invoke();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0.invoke();
                    }
                });
                DesktopModeDragAndDropAnimatorHelper$createAlphaAnimator$2 desktopModeDragAndDropAnimatorHelper$createAlphaAnimator$2 = new DesktopModeDragAndDropAnimatorHelper$createAlphaAnimator$2();
                desktopModeDragAndDropAnimatorHelper$createAlphaAnimator$2.$transaction = transaction4;
                desktopModeDragAndDropAnimatorHelper$createAlphaAnimator$2.$change = change2;
                VarHandle.storeStoreFence();
                valueAnimator.addUpdateListener(desktopModeDragAndDropAnimatorHelper$createAlphaAnimator$2);
                DesktopModeDragAndDropAlphaAnimator desktopModeDragAndDropAlphaAnimator = new DesktopModeDragAndDropAlphaAnimator();
                desktopModeDragAndDropAlphaAnimator.animator = valueAnimator;
                VarHandle.storeStoreFence();
                desktopModeDragAndDropAnimator = desktopModeDragAndDropAlphaAnimator;
            }
            desktopModeDragAndDropAnimator.start();
            return;
        }
        throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(arrayList.size(), "Expected 1 relevant change but found: "));
    }
}
