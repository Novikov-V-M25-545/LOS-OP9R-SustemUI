package com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel;

import com.android.systemui.common.shared.model.Color;
import com.android.systemui.common.shared.model.Icon;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DeviceIconViewModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IsNotPlaying implements DeviceIconViewModel {
        public Color.Loaded backgroundColor;
        public Icon icon;
        public Color.Resource iconColor;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IsNotPlaying)) {
                return false;
            }
            IsNotPlaying isNotPlaying = (IsNotPlaying) obj;
            return this.icon.equals(isNotPlaying.icon) && this.iconColor.equals(isNotPlaying.iconColor) && this.backgroundColor.equals(isNotPlaying.backgroundColor);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public final Color getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public final Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public final Color getIconColor() {
            return this.iconColor;
        }

        public final int hashCode() {
            return this.backgroundColor.hashCode() + ((this.iconColor.hashCode() + (this.icon.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "IsNotPlaying(icon=" + this.icon + ", iconColor=" + this.iconColor + ", backgroundColor=" + this.backgroundColor + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IsPlaying implements DeviceIconViewModel {
        public Color.Resource backgroundColor;
        public Icon icon;
        public Color.Resource iconColor;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IsPlaying)) {
                return false;
            }
            IsPlaying isPlaying = (IsPlaying) obj;
            return this.icon.equals(isPlaying.icon) && this.iconColor.equals(isPlaying.iconColor) && this.backgroundColor.equals(isPlaying.backgroundColor);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public final Color getBackgroundColor() {
            return this.backgroundColor;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public final Icon getIcon() {
            return this.icon;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel.DeviceIconViewModel
        public final Color getIconColor() {
            return this.iconColor;
        }

        public final int hashCode() {
            return this.backgroundColor.hashCode() + ((this.iconColor.hashCode() + (this.icon.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "IsPlaying(icon=" + this.icon + ", iconColor=" + this.iconColor + ", backgroundColor=" + this.backgroundColor + ")";
        }
    }

    Color getBackgroundColor();

    Icon getIcon();

    Color getIconColor();
}
