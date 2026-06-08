package com.android.systemui.keyboard.shortcut.data.source;

import android.content.res.Resources;
import android.view.KeyboardShortcutGroup;
import android.view.KeyboardShortcutInfo;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoBuilder;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityShortcutsSource implements KeyboardShortcutGroupsSource {
    public Resources resources;

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public final Object shortcutGroups(int i, Continuation continuation) {
        String string = this.resources.getString(R.string.shortcutHelper_category_accessibility);
        ArrayList arrayList = new ArrayList();
        String string2 = this.resources.getString(R.string.group_accessibility_toggle_bounce_keys);
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = new KeyboardShortcutInfoBuilder();
        VarHandle.storeStoreFence();
        keyboardShortcutInfoBuilder.modifiers = 65538;
        keyboardShortcutInfoBuilder.keyCode = 10;
        arrayList.add(new KeyboardShortcutInfo(string2, keyboardShortcutInfoBuilder.keyCode, keyboardShortcutInfoBuilder.modifiers));
        String string3 = this.resources.getString(R.string.group_accessibility_toggle_mouse_keys);
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder2 = new KeyboardShortcutInfoBuilder();
        VarHandle.storeStoreFence();
        keyboardShortcutInfoBuilder2.modifiers = 65538;
        keyboardShortcutInfoBuilder2.keyCode = 11;
        arrayList.add(new KeyboardShortcutInfo(string3, keyboardShortcutInfoBuilder2.keyCode, keyboardShortcutInfoBuilder2.modifiers));
        String string4 = this.resources.getString(R.string.group_accessibility_toggle_sticky_keys);
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder3 = new KeyboardShortcutInfoBuilder();
        VarHandle.storeStoreFence();
        keyboardShortcutInfoBuilder3.modifiers = 65538;
        keyboardShortcutInfoBuilder3.keyCode = 12;
        arrayList.add(new KeyboardShortcutInfo(string4, keyboardShortcutInfoBuilder3.keyCode, keyboardShortcutInfoBuilder3.modifiers));
        String string5 = this.resources.getString(R.string.group_accessibility_toggle_slow_keys);
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder4 = new KeyboardShortcutInfoBuilder();
        VarHandle.storeStoreFence();
        keyboardShortcutInfoBuilder4.modifiers = 65538;
        keyboardShortcutInfoBuilder4.keyCode = 13;
        arrayList.add(new KeyboardShortcutInfo(string5, keyboardShortcutInfoBuilder4.keyCode, keyboardShortcutInfoBuilder4.modifiers));
        String string6 = this.resources.getString(R.string.group_accessibility_toggle_voice_access);
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder5 = new KeyboardShortcutInfoBuilder();
        VarHandle.storeStoreFence();
        keyboardShortcutInfoBuilder5.modifiers = 65538;
        keyboardShortcutInfoBuilder5.keyCode = 50;
        arrayList.add(new KeyboardShortcutInfo(string6, keyboardShortcutInfoBuilder5.keyCode, keyboardShortcutInfoBuilder5.modifiers));
        String string7 = this.resources.getString(R.string.group_accessibility_toggle_magnification);
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder6 = new KeyboardShortcutInfoBuilder();
        VarHandle.storeStoreFence();
        keyboardShortcutInfoBuilder6.modifiers = 65538;
        keyboardShortcutInfoBuilder6.keyCode = 41;
        arrayList.add(new KeyboardShortcutInfo(string7, keyboardShortcutInfoBuilder6.keyCode, keyboardShortcutInfoBuilder6.modifiers));
        return Collections.singletonList(new KeyboardShortcutGroup(string, arrayList));
    }
}
