package com.android.wm.shell.transition;

import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedHandler$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ DefaultMixedHandler f$0;
    public /* synthetic */ PipTransitionController f$1;
    public /* synthetic */ Optional f$2;
    public /* synthetic */ Optional f$3;
    public /* synthetic */ Optional f$4;
    public /* synthetic */ Optional f$5;
    public /* synthetic */ Optional f$6;
    public /* synthetic */ BubbleTransitions f$7;

    @Override // java.lang.Runnable
    public final void run() {
        DefaultMixedHandler defaultMixedHandler = this.f$0;
        PipTransitionController pipTransitionController = this.f$1;
        Optional optional = this.f$2;
        Optional optional2 = this.f$3;
        Optional optional3 = this.f$4;
        Optional optional4 = this.f$5;
        Optional optional5 = this.f$6;
        BubbleTransitions bubbleTransitions = this.f$7;
        defaultMixedHandler.mPipHandler = pipTransitionController;
        pipTransitionController.mMixedHandler = defaultMixedHandler;
        defaultMixedHandler.mSplitHandler = ((SplitScreenController) optional.get()).getTransitionHandler();
        defaultMixedHandler.mPlayer.addHandler(defaultMixedHandler);
        StageCoordinator stageCoordinator = defaultMixedHandler.mSplitHandler;
        if (stageCoordinator != null) {
            stageCoordinator.mMixedHandler = defaultMixedHandler;
        }
        RecentsTransitionHandler recentsTransitionHandler = (RecentsTransitionHandler) optional2.orElse(null);
        defaultMixedHandler.mRecentsHandler = recentsTransitionHandler;
        if (recentsTransitionHandler != null) {
            recentsTransitionHandler.mMixers.add(defaultMixedHandler);
        }
        defaultMixedHandler.mDesktopTasksController = (DesktopTasksController) optional3.orElse(null);
        defaultMixedHandler.mUnfoldHandler = (UnfoldTransitionHandler) optional4.orElse(null);
        defaultMixedHandler.mActivityEmbeddingController = (ActivityEmbeddingController) optional5.orElse(null);
        defaultMixedHandler.mBubbleTransitions = bubbleTransitions;
    }
}
