package com.android.systemui.keyboard.shortcut.data.source;

import android.content.res.Resources;
import android.view.KeyboardShortcutGroup;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultitaskingShortcutsSource implements KeyboardShortcutGroupsSource {
    public DesktopState desktopState;
    public Resources resources;

    @Override // com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource
    public final Object shortcutGroups(int i, Continuation continuation) {
        String string = this.resources.getString(R.string.shortcutHelper_category_split_screen);
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_multitasking_rhs), 22, 69632, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_multitasking_lhs), 21, 69632, listBuilderCreateListBuilder);
        MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_multitasking_full_screen), 19, 69632, listBuilderCreateListBuilder);
        if (this.desktopState.canEnterDesktopMode()) {
            MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_multitasking_desktop_view), 20, 69632, listBuilderCreateListBuilder);
            if (DesktopExperienceFlags.ENABLE_MOVE_TO_NEXT_DISPLAY_SHORTCUT.isTrue()) {
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_multitasking_move_to_next_display), 32, 69632, listBuilderCreateListBuilder);
            }
            if (DesktopModeFlags.ENABLE_TASK_RESIZING_KEYBOARD_SHORTCUTS.isTrue()) {
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_desktop_mode_snap_left_window), 71, 65536, listBuilderCreateListBuilder);
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_desktop_mode_snap_right_window), 72, 65536, listBuilderCreateListBuilder);
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_desktop_mode_toggle_maximize_window), 70, 65536, listBuilderCreateListBuilder);
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_desktop_mode_minimize_window), 69, 65536, listBuilderCreateListBuilder);
            }
            if (DesktopExperienceFlags.CLOSE_TASK_KEYBOARD_SHORTCUT.isTrue()) {
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_desktop_mode_close_window), 51, 69632, listBuilderCreateListBuilder);
            }
            if (DesktopExperienceFlags.ENABLE_KEYBOARD_SHORTCUTS_TO_SWITCH_DESKS.isTrue()) {
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_multiple_desktop_mode_switch_between_desks), 71, 69632, listBuilderCreateListBuilder);
                MultitaskingShortcutsSource$$ExternalSyntheticOutline0.m(this.resources.getString(R.string.system_multiple_desktop_mode_switch_between_desks), 72, 69632, listBuilderCreateListBuilder);
            }
        }
        return Collections.singletonList(new KeyboardShortcutGroup(string, listBuilderCreateListBuilder.build()));
    }
}
