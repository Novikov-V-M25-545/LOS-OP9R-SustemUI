package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.wm.shell.compatui.letterbox.LetterboxControllerStrategy;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleControllerImpl;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEvent;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DelegateLetterboxTransitionObserver implements Transitions.TransitionObserver {
    public LetterboxLifecycleControllerImpl letterboxLifecycleController;
    public LetterboxLifecycleEventFactory letterboxLifecycleEventFactory;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.letterbox.DelegateLetterboxTransitionObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DelegateLetterboxTransitionObserver this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DelegateLetterboxTransitionObserver delegateLetterboxTransitionObserver = this.this$0;
            delegateLetterboxTransitionObserver.transitions.registerObserver(delegateLetterboxTransitionObserver);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        LetterboxLifecycleEvent letterboxLifecycleEventCreateLifecycleEvent;
        Rect rect;
        SurfaceControl surfaceControl;
        if (transitionInfo.getType() == 1023) {
            return;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            change.getClass();
            if (this.letterboxLifecycleEventFactory.canHandle(change) && (letterboxLifecycleEventCreateLifecycleEvent = this.letterboxLifecycleEventFactory.createLifecycleEvent(change)) != null) {
                LetterboxLifecycleControllerImpl letterboxLifecycleControllerImpl = this.letterboxLifecycleController;
                letterboxLifecycleControllerImpl.getClass();
                LetterboxKey letterboxKey = new LetterboxKey(letterboxLifecycleEventCreateLifecycleEvent.displayId, letterboxLifecycleEventCreateLifecycleEvent.taskId);
                Rect rect2 = letterboxLifecycleEventCreateLifecycleEvent.letterboxBounds;
                boolean z = (rect2 == null || rect2.isEmpty()) ? false : true;
                MixedLetterboxController mixedLetterboxController = letterboxLifecycleControllerImpl.letterboxController;
                if (z && (surfaceControl = letterboxLifecycleEventCreateLifecycleEvent.taskLeash) != null) {
                    LetterboxControllerStrategy letterboxControllerStrategy = letterboxLifecycleControllerImpl.letterboxModeStrategy;
                    letterboxControllerStrategy.getClass();
                    letterboxControllerStrategy.currentMode = letterboxLifecycleEventCreateLifecycleEvent.isBubble ? LetterboxControllerStrategy.LetterboxMode.SINGLE_SURFACE : letterboxLifecycleEventCreateLifecycleEvent.isTranslucent ? LetterboxControllerStrategy.LetterboxMode.MULTIPLE_SURFACES : Math.max(letterboxControllerStrategy.letterboxConfiguration.letterboxActivityCornersRadius, 0) > 0 ? LetterboxControllerStrategy.LetterboxMode.SINGLE_SURFACE : LetterboxControllerStrategy.LetterboxMode.SINGLE_SURFACE;
                    letterboxControllerStrategy.supportsInputSurface = letterboxLifecycleEventCreateLifecycleEvent.supportsInput;
                    WindowContainerToken windowContainerToken = letterboxLifecycleEventCreateLifecycleEvent.containerToken;
                    int iOrdinal = mixedLetterboxController.controllerStrategy.currentMode.ordinal();
                    if (iOrdinal == 0) {
                        mixedLetterboxController.multipleSurfaceController.destroyLetterboxSurface(letterboxKey, transaction);
                        SingleSurfaceLetterboxController singleSurfaceLetterboxController = mixedLetterboxController.singleSurfaceController;
                        Map map = singleSurfaceLetterboxController.letterboxMap;
                        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
                        SingleSurfaceLetterboxController$$ExternalSyntheticLambda1 singleSurfaceLetterboxController$$ExternalSyntheticLambda1 = new SingleSurfaceLetterboxController$$ExternalSyntheticLambda1();
                        singleSurfaceLetterboxController$$ExternalSyntheticLambda1.f$0 = singleSurfaceLetterboxController;
                        singleSurfaceLetterboxController$$ExternalSyntheticLambda1.f$1 = transaction;
                        singleSurfaceLetterboxController$$ExternalSyntheticLambda1.f$2 = surfaceControl;
                        singleSurfaceLetterboxController$$ExternalSyntheticLambda1.f$3 = letterboxKey;
                        VarHandle.storeStoreFence();
                        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, null, singleSurfaceLetterboxController$$ExternalSyntheticLambda1, 2);
                    } else {
                        if (iOrdinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        mixedLetterboxController.singleSurfaceController.destroyLetterboxSurface(letterboxKey, transaction);
                        MultiSurfaceLetterboxController multiSurfaceLetterboxController = mixedLetterboxController.multipleSurfaceController;
                        multiSurfaceLetterboxController.getClass();
                        MultiSurfaceLetterboxController$$ExternalSyntheticLambda2 multiSurfaceLetterboxController$$ExternalSyntheticLambda2 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda2(0);
                        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$0 = multiSurfaceLetterboxController;
                        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$1 = transaction;
                        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$2 = surfaceControl;
                        multiSurfaceLetterboxController$$ExternalSyntheticLambda2.f$3 = letterboxKey;
                        VarHandle.storeStoreFence();
                        Map map2 = multiSurfaceLetterboxController.letterboxMap;
                        Integer numValueOf2 = Integer.valueOf(letterboxKey.taskId);
                        MultiSurfaceLetterboxController$$ExternalSyntheticLambda3 multiSurfaceLetterboxController$$ExternalSyntheticLambda3 = new MultiSurfaceLetterboxController$$ExternalSyntheticLambda3();
                        multiSurfaceLetterboxController$$ExternalSyntheticLambda3.f$0 = multiSurfaceLetterboxController$$ExternalSyntheticLambda2;
                        VarHandle.storeStoreFence();
                        LetterboxUtils$Maps.runOnItem$default(map2, numValueOf2, null, multiSurfaceLetterboxController$$ExternalSyntheticLambda3, 2);
                    }
                    if (mixedLetterboxController.controllerStrategy.supportsInputSurface) {
                        LetterboxInputController letterboxInputController = mixedLetterboxController.inputController;
                        Map map3 = letterboxInputController.inputDetectorMap;
                        Integer numValueOf3 = Integer.valueOf(letterboxKey.taskId);
                        LetterboxInputController$$ExternalSyntheticLambda2 letterboxInputController$$ExternalSyntheticLambda2 = new LetterboxInputController$$ExternalSyntheticLambda2();
                        letterboxInputController$$ExternalSyntheticLambda2.f$0 = letterboxInputController;
                        letterboxInputController$$ExternalSyntheticLambda2.f$1 = letterboxKey;
                        letterboxInputController$$ExternalSyntheticLambda2.f$2 = windowContainerToken;
                        letterboxInputController$$ExternalSyntheticLambda2.f$3 = transaction;
                        letterboxInputController$$ExternalSyntheticLambda2.f$4 = surfaceControl;
                        VarHandle.storeStoreFence();
                        LetterboxUtils$Maps.runOnItem$default(map3, numValueOf3, null, letterboxInputController$$ExternalSyntheticLambda2, 2);
                    } else {
                        mixedLetterboxController.inputController.destroyLetterboxSurface(letterboxKey, transaction);
                    }
                }
                mixedLetterboxController.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
                if (z && (rect = letterboxLifecycleEventCreateLifecycleEvent.letterboxBounds) != null) {
                    mixedLetterboxController.updateLetterboxSurfaceBounds(letterboxKey, transaction, letterboxLifecycleEventCreateLifecycleEvent.taskBounds, rect);
                }
            }
        }
    }
}
