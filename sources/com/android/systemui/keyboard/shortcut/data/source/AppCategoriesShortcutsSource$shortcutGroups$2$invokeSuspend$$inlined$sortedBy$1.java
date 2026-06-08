package com.android.systemui.keyboard.shortcut.data.source;

import android.view.KeyboardShortcutInfo;
import java.util.Comparator;
import java.util.Locale;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppCategoriesShortcutsSource$shortcutGroups$2$invokeSuspend$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        CharSequence label = ((KeyboardShortcutInfo) obj).getLabel();
        label.getClass();
        String string = label.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        CharSequence label2 = ((KeyboardShortcutInfo) obj2).getLabel();
        label2.getClass();
        return ComparisonsKt___ComparisonsJvmKt.compareValues(lowerCase, label2.toString().toLowerCase(locale));
    }
}
