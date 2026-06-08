package com.android.systemui.keyboard.shortcut.shared.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ShortcutCustomizationRequestInfo {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Reset implements ShortcutCustomizationRequestInfo {
        public static final Reset INSTANCE = new Reset();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Reset);
        }

        public final int hashCode() {
            return 2128349791;
        }

        public final String toString() {
            return "Reset";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SingleShortcutCustomization extends ShortcutCustomizationRequestInfo {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Add implements SingleShortcutCustomization {
            public final ShortcutCategoryType categoryType;
            public final String className;
            public final ShortcutCommand defaultShortcutCommand;
            public final String label;
            public final String packageName;
            public final String subCategoryLabel;

            public Add(String str, ShortcutCategoryType shortcutCategoryType, String str2, ShortcutCommand shortcutCommand, String str3, String str4) {
                this.label = str;
                this.categoryType = shortcutCategoryType;
                this.subCategoryLabel = str2;
                this.defaultShortcutCommand = shortcutCommand;
                this.packageName = str3;
                this.className = str4;
            }

            public static Add copy$default(Add add, ShortcutCategoryType shortcutCategoryType, String str, int i) {
                String str2 = add.label;
                if ((i & 2) != 0) {
                    shortcutCategoryType = add.categoryType;
                }
                ShortcutCategoryType shortcutCategoryType2 = shortcutCategoryType;
                if ((i & 4) != 0) {
                    str = add.subCategoryLabel;
                }
                ShortcutCommand shortcutCommand = add.defaultShortcutCommand;
                String str3 = add.packageName;
                String str4 = add.className;
                add.getClass();
                return new Add(str2, shortcutCategoryType2, str, shortcutCommand, str3, str4);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Add)) {
                    return false;
                }
                Add add = (Add) obj;
                return Intrinsics.areEqual(this.label, add.label) && Intrinsics.areEqual(this.categoryType, add.categoryType) && Intrinsics.areEqual(this.subCategoryLabel, add.subCategoryLabel) && Intrinsics.areEqual(this.defaultShortcutCommand, add.defaultShortcutCommand) && Intrinsics.areEqual(this.packageName, add.packageName) && Intrinsics.areEqual(this.className, add.className);
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final ShortcutCategoryType getCategoryType() {
                return this.categoryType;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final String getClassName() {
                return this.className;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final ShortcutCommand getDefaultShortcutCommand() {
                return this.defaultShortcutCommand;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final String getLabel() {
                return this.label;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final String getPackageName() {
                return this.packageName;
            }

            public final int hashCode() {
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.categoryType.hashCode() + (this.label.hashCode() * 31)) * 31, this.subCategoryLabel, 31);
                ShortcutCommand shortcutCommand = this.defaultShortcutCommand;
                return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (shortcutCommand == null ? 0 : shortcutCommand.hashCode())) * 31, this.packageName, 31);
            }

            public final String toString() {
                return "Add(label=" + this.label + ", categoryType=" + this.categoryType + ", subCategoryLabel=" + this.subCategoryLabel + ", defaultShortcutCommand=" + this.defaultShortcutCommand + ", packageName=" + this.packageName + ", className=" + this.className + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Delete implements SingleShortcutCustomization {
            public final ShortcutCategoryType categoryType;
            public final String className;
            public final ShortcutCommand customShortcutCommand;
            public final ShortcutCommand defaultShortcutCommand;
            public final String label;
            public final String packageName;
            public final String subCategoryLabel;

            public Delete(String str, ShortcutCategoryType shortcutCategoryType, String str2, ShortcutCommand shortcutCommand, ShortcutCommand shortcutCommand2, String str3, String str4) {
                this.label = str;
                this.categoryType = shortcutCategoryType;
                this.subCategoryLabel = str2;
                this.defaultShortcutCommand = shortcutCommand;
                this.customShortcutCommand = shortcutCommand2;
                this.packageName = str3;
                this.className = str4;
            }

            public static Delete copy$default(Delete delete, ShortcutCategoryType shortcutCategoryType, String str, int i) {
                String str2 = delete.label;
                if ((i & 2) != 0) {
                    shortcutCategoryType = delete.categoryType;
                }
                ShortcutCategoryType shortcutCategoryType2 = shortcutCategoryType;
                if ((i & 4) != 0) {
                    str = delete.subCategoryLabel;
                }
                ShortcutCommand shortcutCommand = delete.defaultShortcutCommand;
                ShortcutCommand shortcutCommand2 = delete.customShortcutCommand;
                String str3 = delete.packageName;
                String str4 = delete.className;
                delete.getClass();
                return new Delete(str2, shortcutCategoryType2, str, shortcutCommand, shortcutCommand2, str3, str4);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Delete)) {
                    return false;
                }
                Delete delete = (Delete) obj;
                return Intrinsics.areEqual(this.label, delete.label) && Intrinsics.areEqual(this.categoryType, delete.categoryType) && Intrinsics.areEqual(this.subCategoryLabel, delete.subCategoryLabel) && Intrinsics.areEqual(this.defaultShortcutCommand, delete.defaultShortcutCommand) && Intrinsics.areEqual(this.customShortcutCommand, delete.customShortcutCommand) && Intrinsics.areEqual(this.packageName, delete.packageName) && Intrinsics.areEqual(this.className, delete.className);
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final ShortcutCategoryType getCategoryType() {
                return this.categoryType;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final String getClassName() {
                return this.className;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final ShortcutCommand getDefaultShortcutCommand() {
                return this.defaultShortcutCommand;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final String getLabel() {
                return this.label;
            }

            @Override // com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo.SingleShortcutCustomization
            public final String getPackageName() {
                return this.packageName;
            }

            public final int hashCode() {
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.categoryType.hashCode() + (this.label.hashCode() * 31)) * 31, this.subCategoryLabel, 31);
                ShortcutCommand shortcutCommand = this.defaultShortcutCommand;
                int iHashCode = (iM + (shortcutCommand == null ? 0 : shortcutCommand.hashCode())) * 31;
                ShortcutCommand shortcutCommand2 = this.customShortcutCommand;
                return this.className.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (shortcutCommand2 != null ? shortcutCommand2.hashCode() : 0)) * 31, this.packageName, 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Delete(label=");
                sb.append(this.label);
                sb.append(", categoryType=");
                sb.append(this.categoryType);
                sb.append(", subCategoryLabel=");
                sb.append(this.subCategoryLabel);
                sb.append(", defaultShortcutCommand=");
                sb.append(this.defaultShortcutCommand);
                sb.append(", customShortcutCommand=");
                sb.append(this.customShortcutCommand);
                sb.append(", packageName=");
                sb.append(this.packageName);
                sb.append(", className=");
                return MediaType$$ExternalSyntheticOutline0.m(sb, this.className, ")");
            }
        }

        ShortcutCategoryType getCategoryType();

        String getClassName();

        ShortcutCommand getDefaultShortcutCommand();

        String getLabel();

        String getPackageName();
    }
}
