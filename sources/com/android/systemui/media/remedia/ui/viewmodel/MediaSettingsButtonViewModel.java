package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaSettingsButtonViewModel {
    public Icon.Resource icon;
    public MediaViewModel$$ExternalSyntheticLambda0 onClick;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSettingsButtonViewModel)) {
            return false;
        }
        MediaSettingsButtonViewModel mediaSettingsButtonViewModel = (MediaSettingsButtonViewModel) obj;
        return this.icon.equals(mediaSettingsButtonViewModel.icon) && this.onClick.equals(mediaSettingsButtonViewModel.onClick);
    }

    public final int hashCode() {
        return this.onClick.hashCode() + (this.icon.hashCode() * 31);
    }

    public final String toString() {
        return "MediaSettingsButtonViewModel(icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }
}
