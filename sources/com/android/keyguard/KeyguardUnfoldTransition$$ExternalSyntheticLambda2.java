package com.android.keyguard;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.wm.shell.R;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUnfoldTransition$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUnfoldTransition f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardUnfoldTransition$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardUnfoldTransition keyguardUnfoldTransition = this.f$0;
                UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = (UnfoldTransitionProgressProvider) this.f$1;
                KeyguardUnfoldTransition$$ExternalSyntheticLambda4 keyguardUnfoldTransition$$ExternalSyntheticLambda4 = new KeyguardUnfoldTransition$$ExternalSyntheticLambda4();
                UnfoldConstantTranslateAnimator.Direction direction = UnfoldConstantTranslateAnimator.Direction.START;
                KeyguardUnfoldTransition$$ExternalSyntheticLambda1 keyguardUnfoldTransition$$ExternalSyntheticLambda1 = keyguardUnfoldTransition.filterKeyguard;
                Set set = ArraysKt.toSet(new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.date_smartspace_view, direction, keyguardUnfoldTransition$$ExternalSyntheticLambda1, keyguardUnfoldTransition$$ExternalSyntheticLambda4), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.bc_smartspace_view, direction, keyguardUnfoldTransition$$ExternalSyntheticLambda1, keyguardUnfoldTransition$$ExternalSyntheticLambda4), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.weather_smartspace_view, direction, keyguardUnfoldTransition$$ExternalSyntheticLambda1, keyguardUnfoldTransition$$ExternalSyntheticLambda4)});
                ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
                int lockscreen_clock_view_large = clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE();
                KeyguardUnfoldTransition$$ExternalSyntheticLambda2 keyguardUnfoldTransition$$ExternalSyntheticLambda2 = keyguardUnfoldTransition.filterKeyguardAndSplitShadeOnly;
                return new UnfoldConstantTranslateAnimator(SetsKt.plus(ArraysKt.toSet(new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(lockscreen_clock_view_large, direction, keyguardUnfoldTransition$$ExternalSyntheticLambda2), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), direction, keyguardUnfoldTransition$$ExternalSyntheticLambda1), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.notification_stack_scroller, UnfoldConstantTranslateAnimator.Direction.END, keyguardUnfoldTransition$$ExternalSyntheticLambda2)}), (Iterable) set), unfoldTransitionProgressProvider);
            case 1:
                KeyguardUnfoldTransition keyguardUnfoldTransition2 = this.f$0;
                UnfoldTransitionProgressProvider unfoldTransitionProgressProvider2 = (UnfoldTransitionProgressProvider) this.f$1;
                UnfoldConstantTranslateAnimator.Direction direction2 = UnfoldConstantTranslateAnimator.Direction.START;
                KeyguardUnfoldTransition$$ExternalSyntheticLambda1 keyguardUnfoldTransition$$ExternalSyntheticLambda12 = keyguardUnfoldTransition2.filterKeyguard;
                return new UnfoldConstantTranslateAnimator(ArraysKt.toSet(new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.start_button, direction2, keyguardUnfoldTransition$$ExternalSyntheticLambda12), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.end_button, UnfoldConstantTranslateAnimator.Direction.END, keyguardUnfoldTransition$$ExternalSyntheticLambda12)}), unfoldTransitionProgressProvider2);
            default:
                return Boolean.valueOf(((StatusBarStateController) this.f$1).getState() == 1 && !this.f$0.statusViewCentered);
        }
    }
}
