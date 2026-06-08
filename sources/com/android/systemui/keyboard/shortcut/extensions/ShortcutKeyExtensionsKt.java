package com.android.systemui.keyboard.shortcut.extensions;

import android.content.Context;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.wm.shell.R;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutKeyExtensionsKt {
    public static final String toContentDescription(ShortcutKey shortcutKey, Context context) {
        Object next;
        Function1 function1;
        String string = context.getString(R.string.shortcut_helper_key_combinations_forward_slash);
        if (shortcutKey instanceof ShortcutKey.Text) {
            String str = ((ShortcutKey.Text) shortcutKey).value;
            return Intrinsics.areEqual(str, "/") ? string : str;
        }
        if (shortcutKey instanceof ShortcutKey.Icon.ResIdIcon) {
            int i = ((ShortcutKey.Icon.ResIdIcon) shortcutKey).drawableResId;
            Map map = ShortcutHelperKeys.keyIcons;
            if (i == R.drawable.ic_ksh_key_meta) {
                function1 = (Function1) ShortcutHelperKeys.modifierLabels.get(65536);
            } else {
                Iterator it = ShortcutHelperKeys.keyIcons.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Number) ((Map.Entry) next).getValue()).intValue() == i) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                Integer num = entry != null ? (Integer) entry.getKey() : null;
                Map map2 = ShortcutHelperKeys.keyIcons;
                function1 = (Function1) ShortcutHelperKeys.specialKeyLabels.get(num);
            }
            if (function1 != null) {
                return (String) function1.invoke(context);
            }
        } else if (!(shortcutKey instanceof ShortcutKey.Icon.DrawableIcon)) {
            throw new NoWhenBranchMatchedException();
        }
        return null;
    }
}
