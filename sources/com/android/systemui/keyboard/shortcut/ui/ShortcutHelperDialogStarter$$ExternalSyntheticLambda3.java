package com.android.systemui.keyboard.shortcut.ui;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperDialogStarter$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ ShortcutHelperDialogStarter f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ShortcutHelperDialogStarter shortcutHelperDialogStarter = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        shortcutHelperDialogStarter.getClass();
        try {
            shortcutHelperDialogStarter.activityStarter.startActivity(new Intent("android.settings.HARD_KEYBOARD_SETTINGS").addFlags(268435456), true, null, false, UserHandle.CURRENT);
            systemUIDialog.dismiss();
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }
}
