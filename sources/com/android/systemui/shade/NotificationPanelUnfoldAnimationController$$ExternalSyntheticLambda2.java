package com.android.systemui.shade;

import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import com.android.wm.shell.R;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPanelUnfoldAnimationController f$0;

    public /* synthetic */ NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        NotificationPanelUnfoldAnimationController notificationPanelUnfoldAnimationController = this.f$0;
        switch (i) {
            case 0:
                UnfoldConstantTranslateAnimator.Direction direction = UnfoldConstantTranslateAnimator.Direction.START;
                NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 = notificationPanelUnfoldAnimationController.filterShade;
                return new UnfoldConstantTranslateAnimator(ArraysKt.toSet(new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.quick_settings_panel, direction, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.qs_footer_actions, direction, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.notification_stack_scroller, UnfoldConstantTranslateAnimator.Direction.END, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0)}), notificationPanelUnfoldAnimationController.progressProvider);
            default:
                UnfoldConstantTranslateAnimator.Direction direction2 = UnfoldConstantTranslateAnimator.Direction.END;
                NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02 = notificationPanelUnfoldAnimationController.filterShade;
                UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate = new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.shade_header_system_icons, direction2, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02);
                UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate2 = new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.privacy_container, direction2, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02);
                UnfoldConstantTranslateAnimator.ViewIdToTranslate viewIdToTranslate3 = new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.carrier_group, direction2, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02);
                UnfoldConstantTranslateAnimator.Direction direction3 = UnfoldConstantTranslateAnimator.Direction.START;
                return new UnfoldConstantTranslateAnimator(ArraysKt.toSet(new UnfoldConstantTranslateAnimator.ViewIdToTranslate[]{viewIdToTranslate, viewIdToTranslate2, viewIdToTranslate3, new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.clock, direction3, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02), new UnfoldConstantTranslateAnimator.ViewIdToTranslate(R.id.date, direction3, notificationPanelUnfoldAnimationController$$ExternalSyntheticLambda02)}), notificationPanelUnfoldAnimationController.progressProvider);
        }
    }
}
