package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RingerButtonViewModel {
    public final int contentDescriptionResId;
    public final int hintLabelResId;
    public final int imageResId;
    public final int ringerMode;

    public RingerButtonViewModel(int i, int i2, int i3, int i4) {
        this.imageResId = i;
        this.contentDescriptionResId = i2;
        this.hintLabelResId = i3;
        this.ringerMode = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RingerButtonViewModel)) {
            return false;
        }
        RingerButtonViewModel ringerButtonViewModel = (RingerButtonViewModel) obj;
        if (this.imageResId != ringerButtonViewModel.imageResId || this.contentDescriptionResId != ringerButtonViewModel.contentDescriptionResId || this.hintLabelResId != ringerButtonViewModel.hintLabelResId) {
            return false;
        }
        int i = ringerButtonViewModel.ringerMode;
        Set set = RingerMode.supportedRingerModes;
        return this.ringerMode == i;
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.hintLabelResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.contentDescriptionResId, Integer.hashCode(this.imageResId) * 31, 31), 31);
        Set set = RingerMode.supportedRingerModes;
        return Integer.hashCode(this.ringerMode) + iM;
    }

    public final String toString() {
        String strM923toStringimpl = RingerMode.m923toStringimpl(this.ringerMode);
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.imageResId, this.contentDescriptionResId, "RingerButtonViewModel(imageResId=", ", contentDescriptionResId=", ", hintLabelResId=");
        sbM.append(this.hintLabelResId);
        sbM.append(", ringerMode=");
        sbM.append(strM923toStringimpl);
        sbM.append(")");
        return sbM.toString();
    }
}
