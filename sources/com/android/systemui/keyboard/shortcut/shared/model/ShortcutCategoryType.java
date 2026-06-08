package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ShortcutCategoryType {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Accessibility implements ShortcutCategoryType {
        public static final Accessibility INSTANCE = new Accessibility();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Accessibility);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 1934979884;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return false;
        }

        public final String toString() {
            return "Accessibility";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppCategories implements ShortcutCategoryType {
        public static final AppCategories INSTANCE = new AppCategories();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AppCategories);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 630118651;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return true;
        }

        public final String toString() {
            return "AppCategories";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CurrentApp implements ShortcutCategoryType {
        public String packageName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CurrentApp) && Intrinsics.areEqual(this.packageName, ((CurrentApp) obj).packageName);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean getIncludeInCustomization() {
            return false;
        }

        public final int hashCode() {
            return this.packageName.hashCode();
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return false;
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("CurrentApp(packageName=", this.packageName, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InputMethodEditor implements ShortcutCategoryType {
        public static final InputMethodEditor INSTANCE = new InputMethodEditor();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InputMethodEditor);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean getIncludeInCustomization() {
            return false;
        }

        public final int hashCode() {
            return -371863178;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return false;
        }

        public final String toString() {
            return "InputMethodEditor";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MultiTasking implements ShortcutCategoryType {
        public static final MultiTasking INSTANCE = new MultiTasking();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MultiTasking);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 1497658150;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return true;
        }

        public final String toString() {
            return "MultiTasking";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class System implements ShortcutCategoryType {
        public static final System INSTANCE = new System();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof System);
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean getIncludeInCustomization() {
            return true;
        }

        public final int hashCode() {
            return 211418641;
        }

        @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType
        public final boolean isTrusted() {
            return true;
        }

        public final String toString() {
            return "System";
        }
    }

    boolean getIncludeInCustomization();

    boolean isTrusted();
}
