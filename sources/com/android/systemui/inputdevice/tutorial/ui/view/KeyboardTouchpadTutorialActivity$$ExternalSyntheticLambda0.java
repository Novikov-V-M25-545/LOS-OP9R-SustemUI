package com.android.systemui.inputdevice.tutorial.ui.view;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyboardTouchpadTutorialActivity f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = this.f$0;
        return keyboardTouchpadTutorialActivity.viewModelFactoryAssistedProvider.create(keyboardTouchpadTutorialActivity.touchpadTutorialScreensProvider.isPresent());
    }
}
