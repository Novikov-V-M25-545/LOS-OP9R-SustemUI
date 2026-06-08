package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingTouchHandlingView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView f$0;
    public /* synthetic */ KeyguardTouchHandlingViewModel f$1;
    public /* synthetic */ MutableStateFlow f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.f$0;
        KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = this.f$1;
        MutableStateFlow mutableStateFlow = this.f$2;
        udfpsAccessibilityOverlayOverlappingTouchHandlingView.getInteractionHandler().isLongPressHandlingEnabled = keyguardTouchHandlingViewModel.isLongPressHandlingEnabled();
        udfpsAccessibilityOverlayOverlappingTouchHandlingView.getInteractionHandler().isDoubleTapHandlingEnabled = ((Boolean) keyguardTouchHandlingViewModel.isDoubleTapHandlingEnabled$delegate.getValue()).booleanValue();
        mutableStateFlow.setValue(Boolean.valueOf(keyguardTouchHandlingViewModel.isLongPressHandlingEnabled()));
        return Unit.INSTANCE;
    }
}
