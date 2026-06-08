package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGlyphMap;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyCharacterMap;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.data.model.InternalKeyboardShortcutGroup;
import com.android.systemui.keyboard.shortcut.data.model.InternalKeyboardShortcutInfo;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperExclusions;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutIcon;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCategoriesUtils {
    public static final List SUPPORTED_MODIFIERS = Arrays.asList(65536, Integer.valueOf(LineageHardwareManager.FEATURE_AUTO_CONTRAST), 2, 1, 4, 8);
    public CoroutineContext backgroundCoroutineContext;
    public Context context;
    public InputManager inputManager;
    public ShortcutHelperExclusions shortcutHelperExclusions;

    /* JADX WARN: Multi-variable type inference failed */
    public final ShortcutCategory fetchShortcutCategory(ShortcutCategoryType shortcutCategoryType, List list, InputDevice inputDevice, Set set) {
        KeyGlyphMap keyGlyphMap;
        String str;
        KeyCharacterMap keyCharacterMap;
        String resPackage;
        boolean z;
        ShortcutIcon shortcutIcon;
        Object shortcut;
        int[] functionRowKeys;
        ShortcutCategoriesUtils shortcutCategoriesUtils = this;
        ShortcutCategory shortcutCategory = null;
        if (shortcutCategoryType == null) {
            return null;
        }
        KeyGlyphMap keyGlyphMap2 = shortcutCategoriesUtils.inputManager.getKeyGlyphMap(inputDevice.getId());
        KeyCharacterMap keyCharacterMap2 = inputDevice.getKeyCharacterMap();
        boolean zIsTrusted = shortcutCategoryType.isTrusted();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InternalKeyboardShortcutGroup internalKeyboardShortcutGroup = (InternalKeyboardShortcutGroup) it.next();
            String str2 = internalKeyboardShortcutGroup.label;
            List list2 = internalKeyboardShortcutGroup.items;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                InternalKeyboardShortcutInfo internalKeyboardShortcutInfo = (InternalKeyboardShortcutInfo) obj;
                ShortcutCategory shortcutCategory2 = shortcutCategory;
                int i = internalKeyboardShortcutInfo.keycode;
                if (i == 0 || set.contains(Integer.valueOf(i)) || (keyGlyphMap2 != null && (functionRowKeys = keyGlyphMap2.getFunctionRowKeys()) != null && ArraysKt.indexOf(internalKeyboardShortcutInfo.keycode, functionRowKeys) >= 0)) {
                    arrayList2.add(obj);
                }
                shortcutCategory = shortcutCategory2;
            }
            ShortcutCategory shortcutCategory3 = shortcutCategory;
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                InternalKeyboardShortcutInfo internalKeyboardShortcutInfo2 = (InternalKeyboardShortcutInfo) obj2;
                ShortcutCommand shortcutCommand = shortcutCategoriesUtils.toShortcutCommand(keyGlyphMap2, keyCharacterMap2, internalKeyboardShortcutInfo2);
                if (shortcutCommand == null) {
                    keyGlyphMap = keyGlyphMap2;
                    keyCharacterMap = keyCharacterMap2;
                    z = zIsTrusted;
                    shortcut = shortcutCategory3;
                } else {
                    keyGlyphMap = keyGlyphMap2;
                    String str3 = internalKeyboardShortcutInfo2.label;
                    if (zIsTrusted) {
                        str = str3;
                        Icon icon = internalKeyboardShortcutInfo2.icon;
                        if (icon != null) {
                            keyCharacterMap = keyCharacterMap2;
                            if (icon.getType() == 2 && (resPackage = icon.getResPackage()) != null && resPackage.length() != 0 && icon.getResId() > 0) {
                                z = zIsTrusted;
                                shortcutIcon = new ShortcutIcon(icon.getResPackage(), icon.getResId());
                            }
                            List listSingletonList = Collections.singletonList(shortcutCommand);
                            ShortcutHelperExclusions shortcutHelperExclusions = shortcutCategoriesUtils.shortcutHelperExclusions;
                            shortcut = new Shortcut(str, listSingletonList, shortcutIcon, !Arrays.asList(shortcutHelperExclusions.context.getString(R.string.group_system_cycle_forward), shortcutHelperExclusions.context.getString(R.string.group_system_cycle_back), shortcutHelperExclusions.context.getString(R.string.system_multiple_desktop_mode_switch_between_desks)).contains(internalKeyboardShortcutInfo2.label), (String) null, (String) null, 104);
                        }
                        z = zIsTrusted;
                        shortcutIcon = shortcutCategory3;
                        List listSingletonList2 = Collections.singletonList(shortcutCommand);
                        ShortcutHelperExclusions shortcutHelperExclusions2 = shortcutCategoriesUtils.shortcutHelperExclusions;
                        shortcut = new Shortcut(str, listSingletonList2, shortcutIcon, !Arrays.asList(shortcutHelperExclusions2.context.getString(R.string.group_system_cycle_forward), shortcutHelperExclusions2.context.getString(R.string.group_system_cycle_back), shortcutHelperExclusions2.context.getString(R.string.system_multiple_desktop_mode_switch_between_desks)).contains(internalKeyboardShortcutInfo2.label), (String) null, (String) null, 104);
                    } else {
                        str = str3;
                    }
                    keyCharacterMap = keyCharacterMap2;
                    z = zIsTrusted;
                    shortcutIcon = shortcutCategory3;
                    List listSingletonList22 = Collections.singletonList(shortcutCommand);
                    ShortcutHelperExclusions shortcutHelperExclusions22 = shortcutCategoriesUtils.shortcutHelperExclusions;
                    shortcut = new Shortcut(str, listSingletonList22, shortcutIcon, !Arrays.asList(shortcutHelperExclusions22.context.getString(R.string.group_system_cycle_forward), shortcutHelperExclusions22.context.getString(R.string.group_system_cycle_back), shortcutHelperExclusions22.context.getString(R.string.system_multiple_desktop_mode_switch_between_desks)).contains(internalKeyboardShortcutInfo2.label), (String) null, (String) null, 104);
                }
                if (shortcut != null) {
                    arrayList3.add(shortcut);
                }
                shortcutCategoriesUtils = this;
                keyGlyphMap2 = keyGlyphMap;
                keyCharacterMap2 = keyCharacterMap;
                zIsTrusted = z;
            }
            arrayList.add(new ShortcutSubCategory(str2, arrayList3));
            shortcutCategoriesUtils = this;
            shortcutCategory = shortcutCategory3;
        }
        ShortcutCategory shortcutCategory4 = shortcutCategory;
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            if (!((ShortcutSubCategory) obj3).shortcuts.isEmpty()) {
                arrayList4.add(obj3);
            }
        }
        if (!arrayList4.isEmpty()) {
            return new ShortcutCategory(shortcutCategoryType, arrayList4);
        }
        Log.w("ShortcutCategoriesUtils", "Empty sub categories after converting " + list);
        return shortcutCategory4;
    }

    public final ShortcutCommand toShortcutCommand(KeyGlyphMap keyGlyphMap, KeyCharacterMap keyCharacterMap, InternalKeyboardShortcutInfo internalKeyboardShortcutInfo) {
        ArrayList arrayList = new ArrayList();
        int i = internalKeyboardShortcutInfo.modifiers;
        char c = internalKeyboardShortcutInfo.baseCharacter;
        int i2 = internalKeyboardShortcutInfo.keycode;
        Iterator it = SUPPORTED_MODIFIERS.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (i != 0) {
                    RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Unsupported modifiers remaining: ", "ShortcutCategoriesUtils");
                    return null;
                }
                if (i2 != 0 || Intrinsics.compare((int) c, 0) > 0) {
                    ShortcutKey shortcutKey = toShortcutKey(keyGlyphMap, keyCharacterMap, i2, c);
                    if (shortcutKey != null) {
                        arrayList.add(shortcutKey);
                    }
                }
                if (arrayList.isEmpty()) {
                    Log.w("ShortcutCategoriesUtils", "No keys for " + internalKeyboardShortcutInfo);
                    return null;
                }
                boolean z = internalKeyboardShortcutInfo.isCustomShortcut;
                ShortcutCommand shortcutCommand = new ShortcutCommand();
                shortcutCommand.keys = arrayList;
                shortcutCommand.isCustom = z;
                VarHandle.storeStoreFence();
                return shortcutCommand;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if ((iIntValue & i) != 0) {
                ShortcutKey shortcutModifierKey = toShortcutModifierKey(iIntValue, keyGlyphMap);
                if (shortcutModifierKey == null) {
                    break;
                }
                arrayList.add(shortcutModifierKey);
                i &= ~iIntValue;
            }
        }
        return null;
    }

    public final ShortcutKey toShortcutKey(KeyGlyphMap keyGlyphMap, KeyCharacterMap keyCharacterMap, int i, char c) {
        Drawable drawableForKeycode = keyGlyphMap != null ? keyGlyphMap.getDrawableForKeycode(this.context, i) : null;
        if (drawableForKeycode != null) {
            return new ShortcutKey.Icon.DrawableIcon(drawableForKeycode);
        }
        Integer num = (Integer) ShortcutHelperKeys.keyIcons.get(Integer.valueOf(i));
        if (num != null) {
            return new ShortcutKey.Icon.ResIdIcon(num.intValue());
        }
        if (Intrinsics.compare((int) c, 0) > 0) {
            return new ShortcutKey.Text(String.valueOf(c).toUpperCase(Locale.ROOT));
        }
        Function1 function1 = (Function1) ShortcutHelperKeys.specialKeyLabels.get(Integer.valueOf(i));
        if (function1 != null) {
            return new ShortcutKey.Text((String) function1.invoke(this.context));
        }
        char displayLabel = keyCharacterMap.getDisplayLabel(i);
        if (displayLabel != 0) {
            return new ShortcutKey.Text(String.valueOf(displayLabel));
        }
        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Couldn't find label or icon for key: ", "ShortcutCategoriesUtils");
        return null;
    }

    public final ShortcutKey toShortcutModifierKey(int i, KeyGlyphMap keyGlyphMap) {
        Drawable drawableForModifierState = keyGlyphMap != null ? keyGlyphMap.getDrawableForModifierState(this.context, i) : null;
        if (drawableForModifierState != null) {
            return new ShortcutKey.Icon.DrawableIcon(drawableForModifierState);
        }
        if (i == 65536) {
            Map map = ShortcutHelperKeys.keyIcons;
            return new ShortcutKey.Icon.ResIdIcon(R.drawable.ic_ksh_key_meta);
        }
        Function1 function1 = (Function1) ShortcutHelperKeys.modifierLabels.get(Integer.valueOf(i));
        if (function1 != null) {
            return new ShortcutKey.Text((String) function1.invoke(this.context));
        }
        Log.wtf("TAG", "Couldn't find label or icon for modifier " + i);
        return null;
    }

    public final List toShortcutModifierKeys(int i, KeyGlyphMap keyGlyphMap) {
        ArrayList arrayList = new ArrayList();
        Iterator it = SUPPORTED_MODIFIERS.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if ((iIntValue & i) != 0) {
                ShortcutKey shortcutModifierKey = toShortcutModifierKey(iIntValue, keyGlyphMap);
                if (shortcutModifierKey == null) {
                    return null;
                }
                arrayList.add(shortcutModifierKey);
                i &= ~iIntValue;
            }
        }
        return arrayList;
    }
}
