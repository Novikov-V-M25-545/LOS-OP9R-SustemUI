package com.android.compose.animation;

import android.view.ViewGroupOverlay;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ ViewGroupOverlay f$0;
    public /* synthetic */ ComposeView f$1;
    public /* synthetic */ ExpandableControllerImpl f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewGroupOverlay viewGroupOverlay = this.f$0;
        ComposeView composeView = this.f$1;
        ExpandableControllerImpl expandableControllerImpl = this.f$2;
        Function1 function1 = this.f$3;
        viewGroupOverlay.add(composeView);
        TransitionAnimator.State state = (TransitionAnimator.State) expandableControllerImpl.animatorState$delegate.getValue();
        if (state == null) {
            throw new IllegalStateException("AnimatedContentInOverlay shouldn't be composed with null animatorState.");
        }
        ExpandableKt.measureAndLayoutComposeViewInOverlay(composeView, state);
        function1.invoke(composeView);
        ExpandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1 expandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1 = new ExpandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1();
        expandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1.$composeViewInOverlay$inlined = composeView;
        expandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1.$overlay$inlined = viewGroupOverlay;
        expandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1.$onOverlayComposeViewChanged$inlined = function1;
        VarHandle.storeStoreFence();
        return expandableKt$AnimatedContentInOverlay_CISuavA$lambda$50$lambda$49$$inlined$onDispose$1;
    }
}
