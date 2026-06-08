package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.keyguard.ui.SwipeUpAnywhereGestureHandler;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerViewModel;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.gesture.TapGestureDetector;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AlternateBouncerViewBinder$bind$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SwipeUpAnywhereGestureHandler swipeUpAnywhereGestureHandler = (SwipeUpAnywhereGestureHandler) this.f$0;
                TapGestureDetector tapGestureDetector = (TapGestureDetector) this.f$1;
                swipeUpAnywhereGestureHandler.removeOnGestureDetectedCallback("AlternateBouncer-SWIPE");
                tapGestureDetector.removeOnGestureDetectedCallback("AlternateBouncer-TAP");
                break;
            case 1:
                AlternateBouncerDependencies alternateBouncerDependencies = (AlternateBouncerDependencies) this.f$0;
                AlternateBouncerViewModel alternateBouncerViewModel = (AlternateBouncerViewModel) this.f$1;
                PowerInteractor.onUserTouch$default(alternateBouncerDependencies.powerInteractor);
                alternateBouncerViewModel.statusBarKeyguardViewManager.showPrimaryBouncer("AlternateBouncerViewModel#onTapped", true);
                break;
            default:
                AlternateBouncerDependencies alternateBouncerDependencies2 = (AlternateBouncerDependencies) this.f$0;
                AlternateBouncerViewModel alternateBouncerViewModel2 = (AlternateBouncerViewModel) this.f$1;
                PowerInteractor.onUserTouch$default(alternateBouncerDependencies2.powerInteractor);
                alternateBouncerViewModel2.statusBarKeyguardViewManager.showPrimaryBouncer("AlternateBouncerViewModel#onTapped", true);
                break;
        }
        return Unit.INSTANCE;
    }
}
