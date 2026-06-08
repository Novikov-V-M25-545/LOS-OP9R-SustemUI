package com.android.systemui.keyboard.shortcut.ui.model;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.wm.shell.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ShortcutCustomizationUiState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AddShortcutDialog implements ShortcutCustomizationUiState {
        public final ShortcutKey.Icon.ResIdIcon defaultCustomShortcutModifierKey;
        public final String errorMessage;
        public final List pressedKeys;
        public final String pressedKeysDescription;
        public final String shortcutLabel;

        public AddShortcutDialog(String str, String str2, ShortcutKey.Icon.ResIdIcon resIdIcon, List list, String str3) {
            this.shortcutLabel = str;
            this.errorMessage = str2;
            this.defaultCustomShortcutModifierKey = resIdIcon;
            this.pressedKeys = list;
            this.pressedKeysDescription = str3;
        }

        public static AddShortcutDialog copy$default(AddShortcutDialog addShortcutDialog, String str, List list, String str2, int i) {
            String str3 = addShortcutDialog.shortcutLabel;
            ShortcutKey.Icon.ResIdIcon resIdIcon = addShortcutDialog.defaultCustomShortcutModifierKey;
            if ((i & 8) != 0) {
                list = addShortcutDialog.pressedKeys;
            }
            List list2 = list;
            if ((i & 16) != 0) {
                str2 = addShortcutDialog.pressedKeysDescription;
            }
            return new AddShortcutDialog(str3, str, resIdIcon, list2, str2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddShortcutDialog)) {
                return false;
            }
            AddShortcutDialog addShortcutDialog = (AddShortcutDialog) obj;
            return Intrinsics.areEqual(this.shortcutLabel, addShortcutDialog.shortcutLabel) && Intrinsics.areEqual(this.errorMessage, addShortcutDialog.errorMessage) && Intrinsics.areEqual(this.defaultCustomShortcutModifierKey, addShortcutDialog.defaultCustomShortcutModifierKey) && Intrinsics.areEqual(this.pressedKeys, addShortcutDialog.pressedKeys) && Intrinsics.areEqual(this.pressedKeysDescription, addShortcutDialog.pressedKeysDescription);
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.shortcutLabel.hashCode() * 31, this.errorMessage, 31);
            this.defaultCustomShortcutModifierKey.getClass();
            return this.pressedKeysDescription.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.pressedKeys, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.drawable.ic_ksh_key_meta, iM, 31), 31);
        }

        public final String toString() {
            List list = this.pressedKeys;
            StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("AddShortcutDialog(shortcutLabel=", this.shortcutLabel, ", errorMessage=", this.errorMessage, ", defaultCustomShortcutModifierKey=");
            sbM.append(this.defaultCustomShortcutModifierKey);
            sbM.append(", pressedKeys=");
            sbM.append(list);
            sbM.append(", pressedKeysDescription=");
            return MediaType$$ExternalSyntheticOutline0.m(sbM, this.pressedKeysDescription, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeleteShortcutDialog implements ShortcutCustomizationUiState {
        public static final DeleteShortcutDialog INSTANCE = new DeleteShortcutDialog();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DeleteShortcutDialog);
        }

        public final int hashCode() {
            return -1302184232;
        }

        public final String toString() {
            return "DeleteShortcutDialog";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive implements ShortcutCustomizationUiState {
        public static final Inactive INSTANCE = new Inactive();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Inactive);
        }

        public final int hashCode() {
            return -141128182;
        }

        public final String toString() {
            return "Inactive";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResetShortcutDialog implements ShortcutCustomizationUiState {
        public static final ResetShortcutDialog INSTANCE = new ResetShortcutDialog();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetShortcutDialog);
        }

        public final int hashCode() {
            return 1087295838;
        }

        public final String toString() {
            return "ResetShortcutDialog";
        }
    }
}
