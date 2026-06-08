package com.android.compose.animation;

import com.android.compose.animation.ExpandableControllerImpl;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandableControllerImpl$expandable$1 implements Expandable {
    public /* synthetic */ ExpandableControllerImpl this$0;

    @Override // com.android.systemui.animation.Expandable
    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, Integer num2, boolean z) {
        ExpandableControllerImpl expandableControllerImpl = this.this$0;
        if (!((Boolean) expandableControllerImpl.isComposed.invoke()).booleanValue()) {
            return null;
        }
        ExpandableControllerImpl.AnonymousClass1 anonymousClass1TransitionController = expandableControllerImpl.transitionController();
        ExpandableControllerImpl$activityController$1 expandableControllerImpl$activityController$1 = new ExpandableControllerImpl$activityController$1();
        expandableControllerImpl$activityController$1.$delegate = anonymousClass1TransitionController;
        expandableControllerImpl$activityController$1.$launchCujType = num;
        expandableControllerImpl$activityController$1.$returnCujType = num2;
        expandableControllerImpl$activityController$1.this$0 = expandableControllerImpl;
        expandableControllerImpl$activityController$1.$$delegate_0 = anonymousClass1TransitionController;
        expandableControllerImpl$activityController$1.transitionCookie = transitionCookie;
        VarHandle.storeStoreFence();
        if (z) {
            expandableControllerImpl.activityControllerForDisposal = expandableControllerImpl$activityController$1;
        }
        return expandableControllerImpl$activityController$1;
    }

    @Override // com.android.systemui.animation.Expandable
    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        ExpandableControllerImpl expandableControllerImpl = this.this$0;
        if (!((Boolean) expandableControllerImpl.isComposed.invoke()).booleanValue()) {
            return null;
        }
        ExpandableControllerImpl$dialogController$1 expandableControllerImpl$dialogController$1 = new ExpandableControllerImpl$dialogController$1();
        expandableControllerImpl$dialogController$1.this$0 = expandableControllerImpl;
        expandableControllerImpl$dialogController$1.viewRoot = expandableControllerImpl.composeViewRoot.getViewRootImpl();
        expandableControllerImpl$dialogController$1.sourceIdentity = expandableControllerImpl;
        expandableControllerImpl$dialogController$1.cuj = dialogCuj;
        VarHandle.storeStoreFence();
        return expandableControllerImpl$dialogController$1;
    }
}
