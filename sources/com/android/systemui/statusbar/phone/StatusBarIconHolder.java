package com.android.systemui.statusbar.phone;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class StatusBarIconHolder {
    public StatusBarIcon icon;
    public int tag;
    public int type;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BindableIconHolder extends StatusBarIconHolder {
        public ModernStatusBarViewCreator initializer;
        public boolean isVisible;
        public String slot;

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public final int getType() {
            return 5;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public final boolean isVisible() {
            return this.isVisible;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public final void setVisible(boolean z) {
            this.isVisible = z;
        }

        @Override // com.android.systemui.statusbar.phone.StatusBarIconHolder
        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("StatusBarIconHolder(type=BINDABLE, slot=", this.slot, ")");
        }
    }

    public int getType() {
        return this.type;
    }

    public boolean isVisible() {
        if (getType() != 0) {
            return true;
        }
        StatusBarIcon statusBarIcon = this.icon;
        statusBarIcon.getClass();
        return statusBarIcon.visible;
    }

    public void setVisible(boolean z) {
        if (isVisible() != z && getType() == 0) {
            StatusBarIcon statusBarIcon = this.icon;
            statusBarIcon.getClass();
            statusBarIcon.visible = z;
        }
    }

    public String toString() {
        int type = getType();
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.tag, "StatusBarIconHolder(type=", type != 0 ? type != 3 ? type != 4 ? "UNKNOWN" : "WIFI_NEW" : "MOBILE_NEW" : "ICON", " tag=", " visible="), isVisible(), ")");
    }
}
