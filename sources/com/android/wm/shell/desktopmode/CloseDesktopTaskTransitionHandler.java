package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.util.TypedValue;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CloseDesktopTaskTransitionHandler implements Transitions.TransitionHandler {
    public ShellExecutor animExecutor;
    public Handler animHandler;
    public Context context;
    public InteractionJankMonitor interactionJankMonitor;
    public ShellExecutor mainExecutor;
    public Map runningAnimations;
    public Supplier transactionSupplier;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new SurfaceControl.Transaction();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler$startAnimation$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ List $animations;

        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = this.$animations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).start();
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        SurfaceControl leash;
        ActivityManager.RunningTaskInfo taskInfo;
        int i = 2;
        if (transitionInfo.getType() != 2) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        CloseDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 = new CloseDesktopTaskTransitionHandler$$ExternalSyntheticLambda0();
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$1 = arrayList;
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$2 = iBinder;
        closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0.f$3 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        List changes = transitionInfo.getChanges();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (change.getMode() == 2 && (taskInfo = change.getTaskInfo()) != null && taskInfo.getWindowingMode() == 5) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
            change2.getClass();
            transaction2.hide(change2.getLeash());
            AnimatorSet animatorSet = new AnimatorSet();
            Animator[] animatorArr = new Animator[i];
            Rect startAbsBounds = change2.getStartAbsBounds();
            Rect rect = new Rect(startAbsBounds);
            ArrayList arrayList4 = arrayList2;
            float f = i;
            rect.inset((int) ((startAbsBounds.width() * 0.050000012f) / f), (int) ((startAbsBounds.height() * 0.050000012f) / f));
            rect.offset(0, (int) TypedValue.applyDimension(1, 36.0f, this.context.getResources().getDisplayMetrics()));
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new RectEvaluator(), startAbsBounds, rect);
            int i3 = size;
            valueAnimatorOfObject.setDuration(200L);
            valueAnimatorOfObject.setInterpolator(Interpolators.STANDARD_ACCELERATE);
            CloseDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1 closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1 = new CloseDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1(1);
            closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1.this$0 = this;
            closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1.$change = change2;
            VarHandle.storeStoreFence();
            valueAnimatorOfObject.addUpdateListener(closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1);
            animatorArr[0] = valueAnimatorOfObject;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(100L);
            valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
            CloseDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1 closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$12 = new CloseDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$1(0);
            closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$12.this$0 = this;
            closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$12.$change = change2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(closeDesktopTaskTransitionHandler$createAlphaCloseAnimation$1$12);
            animatorArr[1] = valueAnimatorOfFloat;
            animatorSet.playTogether(animatorArr);
            CloseDesktopTaskTransitionHandler$createCloseAnimation$lambda$4$$inlined$addListener$default$1 closeDesktopTaskTransitionHandler$createCloseAnimation$lambda$4$$inlined$addListener$default$1 = new CloseDesktopTaskTransitionHandler$createCloseAnimation$lambda$4$$inlined$addListener$default$1();
            closeDesktopTaskTransitionHandler$createCloseAnimation$lambda$4$$inlined$addListener$default$1.$onEnd = closeDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            animatorSet.addListener(closeDesktopTaskTransitionHandler$createCloseAnimation$lambda$4$$inlined$addListener$default$1);
            arrayList3.add(animatorSet);
            arrayList2 = arrayList4;
            size = i3;
            i = 2;
        }
        ArrayList arrayList5 = arrayList2;
        CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList);
        if (arrayList.isEmpty()) {
            return false;
        }
        this.runningAnimations.put(iBinder, arrayList);
        TransitionInfo.Change change3 = (TransitionInfo.Change) CollectionsKt.lastOrNull(arrayList5);
        if (change3 != null && (leash = change3.getLeash()) != null) {
            this.interactionJankMonitor.begin(leash, this.context, this.animHandler, 122);
        }
        ShellExecutor shellExecutor = this.animExecutor;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$animations = arrayList;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(anonymousClass3);
        return true;
    }
}
