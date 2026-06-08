package com.android.systemui.inputdevice.tutorial.ui.view;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyboardTouchpadTutorialActivity $this_viewModels;

    public /* synthetic */ KeyboardTouchpadTutorialActivity$special$$inlined$viewModels$default$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return this.$this_viewModels.getViewModelStore();
            default:
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
        }
    }
}
