package com.android.systemui.haptics.msdl.qs;

import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateAwareExpandableKt$withStateAwareness$3 implements Expandable {
    public /* synthetic */ Expandable $delegate;
    public /* synthetic */ Function0 $onActivityLaunchTransitionEnd;
    public /* synthetic */ Function0 $onActivityLaunchTransitionStart;
    public /* synthetic */ Function0 $onDialogDrawingEnd;
    public /* synthetic */ Function0 $onDialogDrawingStart;

    @Override // com.android.systemui.animation.Expandable
    public final ActivityTransitionAnimator.Controller activityTransitionController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, Integer num2, boolean z) {
        ActivityTransitionAnimator.Controller controllerActivityTransitionController = this.$delegate.activityTransitionController(num, transitionCookie, num2, z);
        if (controllerActivityTransitionController == null) {
            return null;
        }
        Function0 function0 = this.$onActivityLaunchTransitionStart;
        Function0 function02 = this.$onActivityLaunchTransitionEnd;
        StateAwareExpandableKt$withStateAwareness$1 stateAwareExpandableKt$withStateAwareness$1 = new StateAwareExpandableKt$withStateAwareness$1();
        stateAwareExpandableKt$withStateAwareness$1.$delegate = controllerActivityTransitionController;
        stateAwareExpandableKt$withStateAwareness$1.$onActivityLaunchTransitionStart = function0;
        stateAwareExpandableKt$withStateAwareness$1.$onActivityLaunchTransitionEnd = function02;
        stateAwareExpandableKt$withStateAwareness$1.$$delegate_0 = controllerActivityTransitionController;
        VarHandle.storeStoreFence();
        return stateAwareExpandableKt$withStateAwareness$1;
    }

    @Override // com.android.systemui.animation.Expandable
    public final DialogTransitionAnimator.Controller dialogTransitionController(DialogCuj dialogCuj) {
        DialogTransitionAnimator.Controller controllerDialogTransitionController = this.$delegate.dialogTransitionController(dialogCuj);
        if (controllerDialogTransitionController == null) {
            return null;
        }
        Function0 function0 = this.$onDialogDrawingStart;
        Function0 function02 = this.$onDialogDrawingEnd;
        StateAwareExpandableKt$withStateAwareness$2 stateAwareExpandableKt$withStateAwareness$2 = new StateAwareExpandableKt$withStateAwareness$2();
        stateAwareExpandableKt$withStateAwareness$2.$delegate = controllerDialogTransitionController;
        stateAwareExpandableKt$withStateAwareness$2.$onDialogDrawingStart = function0;
        stateAwareExpandableKt$withStateAwareness$2.$onDialogDrawingEnd = function02;
        stateAwareExpandableKt$withStateAwareness$2.$$delegate_0 = controllerDialogTransitionController;
        VarHandle.storeStoreFence();
        return stateAwareExpandableKt$withStateAwareness$2;
    }
}
