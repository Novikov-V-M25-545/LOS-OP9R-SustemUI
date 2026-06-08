package com.android.systemui.keyboard.shortcut.ui;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((SystemUIDialog) obj).dismiss();
                break;
            default:
                ((ShortcutCustomizationDialogStarter) obj).viewModel.shortcutCustomizationInteractor.customShortcutRepository._selectedKeyCombination.setValue(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
