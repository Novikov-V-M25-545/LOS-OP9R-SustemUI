package com.android.systemui.media.dialog;

import com.android.settingslib.media.MediaDevice;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaSwitchingController$$ExternalSyntheticLambda1 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((MediaDevice) obj).isSelected();
            case 1:
                MediaItem mediaItem = (MediaItem) obj;
                return mediaItem.mMediaDeviceOptional.isPresent() && ((MediaDevice) mediaItem.mMediaDeviceOptional.get()).isMutingExpectedDevice();
            case 2:
                return ((Boolean) ((MediaItem) obj).mMediaDeviceOptional.map(new MediaSwitchingController$$ExternalSyntheticLambda7()).orElse(Boolean.FALSE)).booleanValue();
            default:
                return ((MediaDevice) obj).isMutingExpectedDevice();
        }
    }
}
