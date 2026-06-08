package com.android.systemui.keyboard.shortcut.data.source;

import android.content.res.Resources;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGlyphMap;
import android.view.KeyboardShortcutGroup;
import android.view.KeyboardShortcutInfo;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SystemShortcutsSource implements KeyboardShortcutGroupsSource {
    public InputManager inputManager;
    public Resources resources;

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public final Object shortcutGroups(int i, Continuation continuation) {
        Iterable iterablePlus;
        KeyboardShortcutGroup[] keyboardShortcutGroupArr = new KeyboardShortcutGroup[2];
        String string = this.resources.getString(R.string.shortcut_helper_category_system_controls);
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_access_all_apps_search), 0, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_access_home_screen), 36, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_overview_open_apps), 61, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_cycle_forward), 61, 2, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_cycle_back), 61, 3, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_go_back), 67, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_go_back), 111, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_go_back), 21, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_full_screenshot), 47, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_access_system_app_shortcuts), 76, 65536, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.group_system_access_notification_shade), 42, 65536, listBuilderCreateListBuilder);
        listBuilderCreateListBuilder.add(new KeyboardShortcutInfo(this.resources.getString(R.string.group_system_lock_screen), 40, 65536));
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        KeyGlyphMap keyGlyphMap = this.inputManager.getKeyGlyphMap(i);
        if (keyGlyphMap != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 : keyGlyphMap.getFunctionRowKeys()) {
                Integer num = (Integer) ShortcutHelperKeys.keyLabelResIds.get(Integer.valueOf(i2));
                if (num != null) {
                    arrayList.add(new KeyboardShortcutInfo(this.resources.getString(num.intValue()), i2, 0));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : keyGlyphMap.getHardwareShortcuts().entrySet()) {
                KeyGlyphMap.KeyCombination keyCombination = (KeyGlyphMap.KeyCombination) entry.getKey();
                Integer num2 = (Integer) ShortcutHelperKeys.keyLabelResIds.get((Integer) entry.getValue());
                if (num2 != null) {
                    arrayList2.add(new KeyboardShortcutInfo(this.resources.getString(num2.intValue()), keyCombination.getKeycode(), keyCombination.getModifierState()));
                }
            }
            iterablePlus = CollectionsKt.plus((Iterable) arrayList2, (Collection) arrayList);
        } else {
            iterablePlus = EmptyList.INSTANCE;
        }
        keyboardShortcutGroupArr[0] = new KeyboardShortcutGroup(string, CollectionsKt.plus(iterablePlus, listBuilderBuild));
        keyboardShortcutGroupArr[1] = new KeyboardShortcutGroup(this.resources.getString(R.string.shortcut_helper_category_system_apps), Arrays.asList(new KeyboardShortcutInfo(this.resources.getString(R.string.group_system_access_system_settings), 37, 65536), new KeyboardShortcutInfo(this.resources.getString(R.string.group_system_access_google_assistant), 62, 65536)));
        return Arrays.asList(keyboardShortcutGroupArr);
    }
}
