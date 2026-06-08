package com.android.systemui.brightness.ui.compose;

import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.brightness.domain.interactor.BrightnessPolicyEnforcementInteractor;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.utils.PolicyRestriction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BrightnessSliderKt$BrightnessSliderContainer$4$3$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BrightnessPolicyEnforcementInteractor brightnessPolicyEnforcementInteractor = ((BrightnessSliderViewModel) this.receiver).brightnessPolicyEnforcementInteractor;
        brightnessPolicyEnforcementInteractor.getClass();
        brightnessPolicyEnforcementInteractor.activityStarter.postStartActivityDismissingKeyguard(RestrictedLockUtils.getShowAdminSupportDetailsIntent(((PolicyRestriction.Restricted) obj).admin), 0);
        return Unit.INSTANCE;
    }
}
