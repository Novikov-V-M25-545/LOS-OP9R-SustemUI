package com.android.systemui.keyboard.shortcut.ui.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ShortcutsUiState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Active implements ShortcutsUiState {
        public boolean allowExtendedAppShortcutsCustomization;
        public ShortcutCategoryType defaultSelectedCategory;
        public boolean isCustomizationModeEnabled;
        public String searchQuery;
        public List shortcutCategories;
        public boolean shouldShowCustomAppsShortcutLimitHeader;
        public boolean shouldShowResetButton;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.searchQuery, active.searchQuery) && Intrinsics.areEqual(this.shortcutCategories, active.shortcutCategories) && Intrinsics.areEqual(this.defaultSelectedCategory, active.defaultSelectedCategory) && this.shouldShowResetButton == active.shouldShowResetButton && this.isCustomizationModeEnabled == active.isCustomizationModeEnabled && this.allowExtendedAppShortcutsCustomization == active.allowExtendedAppShortcutsCustomization && this.shouldShowCustomAppsShortcutLimitHeader == active.shouldShowCustomAppsShortcutLimitHeader;
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.shortcutCategories, this.searchQuery.hashCode() * 31, 31);
            ShortcutCategoryType shortcutCategoryType = this.defaultSelectedCategory;
            return Boolean.hashCode(this.shouldShowCustomAppsShortcutLimitHeader) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iM + (shortcutCategoryType == null ? 0 : shortcutCategoryType.hashCode())) * 31, 31, true), 31, this.shouldShowResetButton), 31, this.isCustomizationModeEnabled), 31, this.allowExtendedAppShortcutsCustomization);
        }

        public final String toString() {
            String str = this.searchQuery;
            List list = this.shortcutCategories;
            ShortcutCategoryType shortcutCategoryType = this.defaultSelectedCategory;
            boolean z = this.shouldShowResetButton;
            boolean z2 = this.isCustomizationModeEnabled;
            boolean z3 = this.allowExtendedAppShortcutsCustomization;
            boolean z4 = this.shouldShowCustomAppsShortcutLimitHeader;
            StringBuilder sb = new StringBuilder("Active(searchQuery=");
            sb.append(str);
            sb.append(", shortcutCategories=");
            sb.append(list);
            sb.append(", defaultSelectedCategory=");
            sb.append(shortcutCategoryType);
            sb.append(", isExtendedAppCategoryFlagEnabled=true, shouldShowResetButton=");
            sb.append(z);
            sb.append(", isCustomizationModeEnabled=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", allowExtendedAppShortcutsCustomization=", ", shouldShowCustomAppsShortcutLimitHeader=", sb, z2, z3);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z4, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive implements ShortcutsUiState {
        public static final Inactive INSTANCE = new Inactive();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Inactive);
        }

        public final int hashCode() {
            return 500168522;
        }

        public final String toString() {
            return "Inactive";
        }
    }
}
