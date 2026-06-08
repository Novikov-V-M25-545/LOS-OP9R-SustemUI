package com.android.systemui.navigationbar.views.buttons;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarButtonClickLogger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NavBarButtonClickLogger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return "Home Button Triggered";
            case 1:
                return "Ime Switcher Triggered";
            case 2:
                return "Back Button Triggered";
            case 3:
                return "Accessibility Button Triggered";
            default:
                return "Recents Button Triggered";
        }
    }
}
