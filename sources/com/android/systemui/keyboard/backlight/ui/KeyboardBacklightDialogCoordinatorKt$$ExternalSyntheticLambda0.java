package com.android.systemui.keyboard.backlight.ui;

import android.content.Context;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Context context = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        KeyboardBacklightDialog keyboardBacklightDialog = new KeyboardBacklightDialog(context, R.style.Theme_SystemUI_Dialog);
        keyboardBacklightDialog.dialogBottomMargin = 208;
        keyboardBacklightDialog.filledRectangleColor = context.getColor(android.R.color.materialColorSecondary);
        keyboardBacklightDialog.emptyRectangleColor = context.getColor(android.R.color.materialColorPaletteKeyColorSecondary);
        keyboardBacklightDialog.backgroundColor = context.getColor(android.R.color.materialColorSurfaceVariant);
        keyboardBacklightDialog.defaultIconColor = context.getColor(android.R.color.materialColorOnSecondary);
        keyboardBacklightDialog.defaultIconBackgroundColor = context.getColor(android.R.color.materialColorSecondary);
        keyboardBacklightDialog.dimmedIconColor = context.getColor(android.R.color.materialColorOnTertiaryFixed);
        keyboardBacklightDialog.dimmedIconBackgroundColor = context.getColor(android.R.color.materialColorTextPrimaryInverse);
        keyboardBacklightDialog.levelContentDescription = context.getString(R.string.keyboard_backlight_value);
        keyboardBacklightDialog.currentLevel = iIntValue;
        keyboardBacklightDialog.maxLevel = iIntValue2;
        VarHandle.storeStoreFence();
        return keyboardBacklightDialog;
    }
}
