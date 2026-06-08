package com.android.systemui.keyboard.shortcut.ui.composable;

import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Shortcut f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        Object obj;
        Object next2;
        switch (this.$r8$classId) {
            case 0:
                Function1 function1 = this.f$0;
                Shortcut shortcut = this.f$1;
                String str = shortcut.label;
                Iterator it = shortcut.commands.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (!((ShortcutCommand) next).isCustom) {
                        }
                    } else {
                        next = null;
                    }
                }
                function1.invoke(new ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add(str, ShortcutCategoryType.System.INSTANCE, "", (ShortcutCommand) next, shortcut.pkgName, shortcut.className));
                break;
            default:
                Function1 function12 = this.f$0;
                Shortcut shortcut2 = this.f$1;
                String str2 = shortcut2.label;
                Iterator it2 = shortcut2.commands.iterator();
                while (true) {
                    obj = null;
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (!((ShortcutCommand) next2).isCustom) {
                        }
                    } else {
                        next2 = null;
                    }
                }
                ShortcutCommand shortcutCommand = (ShortcutCommand) next2;
                Iterator it3 = shortcut2.commands.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next3 = it3.next();
                        if (((ShortcutCommand) next3).isCustom) {
                            obj = next3;
                        }
                    }
                }
                function12.invoke(new ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete(str2, ShortcutCategoryType.System.INSTANCE, "", shortcutCommand, (ShortcutCommand) obj, shortcut2.pkgName, shortcut2.className));
                break;
        }
        return Unit.INSTANCE;
    }
}
