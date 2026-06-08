package com.android.systemui.animation;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TransitionAnimator$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionAnimator.State f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ Function0 f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ Function0 f$13;
    public /* synthetic */ Ref$FloatRef f$14;
    public /* synthetic */ Ref$FloatRef f$15;
    public /* synthetic */ Ref$ObjectRef f$16;
    public /* synthetic */ Ref$ObjectRef f$17;
    public /* synthetic */ Ref$BooleanRef f$2;
    public /* synthetic */ TransitionAnimator f$3;
    public /* synthetic */ TransitionAnimator.Controller f$4;
    public /* synthetic */ GradientDrawable f$5;
    public /* synthetic */ View f$6;
    public /* synthetic */ ViewGroupOverlay f$7;
    public /* synthetic */ View f$8;
    public /* synthetic */ ViewOverlay f$9;

    public /* synthetic */ TransitionAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                TransitionAnimator.createSpringAnimation$updateProgress(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$14, this.f$15, this.f$16, this.f$17, (TransitionAnimator.SpringState) obj);
                break;
            case 1:
                TransitionAnimator.createSpringAnimation$updateProgress(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$14, this.f$15, this.f$16, this.f$17, (TransitionAnimator.SpringState) obj);
                break;
            default:
                TransitionAnimator.createSpringAnimation$updateProgress(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$14, this.f$15, this.f$16, this.f$17, (TransitionAnimator.SpringState) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
