package com.android.settingslib.notification.modes;

import android.R;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.collect.ImmutableMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZenIconKeys {
    public static final ZenIcon.Key MANUAL_DND = ZenIcon.Key.forSystemResource(R.drawable.input_method_item_background_selector);
    public static final ZenIcon.Key IMPLICIT_MODE_DEFAULT = ZenIcon.Key.forSystemResource(R.drawable.input_method_item_background_selector);
    public static final ImmutableMap TYPE_DEFAULTS = ImmutableMap.of(ZenIcon.Key.forSystemResource(R.drawable.input_method_item_background_selector), ZenIcon.Key.forSystemResource(R.drawable.input_method_fullscreen_background_holo), ZenIcon.Key.forSystemResource(R.drawable.input_method_item_background_selected), ZenIcon.Key.forSystemResource(R.drawable.input_method_item_background), ZenIcon.Key.forSystemResource(R.drawable.input_extract_action_bg_material_dark), ZenIcon.Key.forSystemResource(R.drawable.input_extract_action_bg_normal_material_dark), ZenIcon.Key.forSystemResource(R.drawable.input_extract_action_bg_pressed_material_dark), ZenIcon.Key.forSystemResource(R.drawable.input_method_switch_button), ZenIcon.Key.forSystemResource(R.drawable.input_method_fullscreen_background));
    public static final ZenIcon.Key FOR_UNEXPECTED_TYPE = ZenIcon.Key.forSystemResource(R.drawable.input_method_item_background_selector);
}
