package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import android.util.Log;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows;
import com.android.systemui.shade.ui.ShadeColors;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerToGoneFlows$createScrimAlphaFlow$2$2 implements Function0 {
    public /* synthetic */ boolean $isAnyExpanded;
    public /* synthetic */ Ref$ObjectRef $startState;
    public /* synthetic */ Function0 $willRunAnimationOnKeyguard;
    public /* synthetic */ BouncerToGoneFlows this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Ref$ObjectRef ref$ObjectRef = this.$startState;
        BouncerToGoneFlows bouncerToGoneFlows = this.this$0;
        boolean z = bouncerToGoneFlows.statusBarStateController.mLeaveOpenOnKeyguardHide;
        boolean zBooleanValue = ((Boolean) this.$willRunAnimationOnKeyguard.invoke()).booleanValue();
        boolean z2 = this.$isAnyExpanded;
        boolean zBooleanValue2 = ((Boolean) bouncerToGoneFlows.windowRootViewBlurInteractor.isBlurCurrentlySupported.getValue()).booleanValue();
        boolean z3 = (8 & 1) != 0 ? false : z2;
        boolean z4 = (8 & 2) != 0 ? false : z;
        boolean z5 = (8 & 4) != 0 ? false : zBooleanValue;
        Context context = bouncerToGoneFlows.context;
        float alphaComponent = (((zBooleanValue2 ? ColorUtils.setAlphaComponent(context.getColor(R.color.notification_scrim_base), 127) : context.getColor(R.color.notification_scrim_fallback)) >> 24) & 255) / 255.0f;
        float fShadePanel = ((ShadeColors.shadePanel(bouncerToGoneFlows.context, zBooleanValue2, true) >> 24) & 255) / 255.0f;
        Context context2 = bouncerToGoneFlows.context;
        BouncerToGoneFlows.StartState startState = new BouncerToGoneFlows.StartState(z3, z4, z5, alphaComponent, fShadePanel, (((zBooleanValue2 ? ShadeColors.shadePanel(context2, zBooleanValue2, true) : context2.getColor(R.color.bouncer_fallback_bg)) >> 24) & 255) / 255.0f);
        ref$ObjectRef.element = startState;
        Log.d("BouncerToGoneFlows", "onStart BouncerToGone with " + startState);
        return Unit.INSTANCE;
    }
}
