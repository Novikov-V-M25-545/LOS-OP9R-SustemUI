package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayPauseActionViewModel {
    public Icon.Loaded icon;
    public MediaViewModel$$ExternalSyntheticLambda4 onClick;
    public MediaSessionState state;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPlayPauseActionViewModel)) {
            return false;
        }
        MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = (MediaPlayPauseActionViewModel) obj;
        return this.state.equals(mediaPlayPauseActionViewModel.state) && this.icon.equals(mediaPlayPauseActionViewModel.icon) && Intrinsics.areEqual(this.onClick, mediaPlayPauseActionViewModel.onClick);
    }

    public final int hashCode() {
        int iHashCode = (this.icon.hashCode() + (this.state.hashCode() * 31)) * 31;
        MediaViewModel$$ExternalSyntheticLambda4 mediaViewModel$$ExternalSyntheticLambda4 = this.onClick;
        return iHashCode + (mediaViewModel$$ExternalSyntheticLambda4 == null ? 0 : mediaViewModel$$ExternalSyntheticLambda4.hashCode());
    }

    public final String toString() {
        return "MediaPlayPauseActionViewModel(state=" + this.state + ", icon=" + this.icon + ", onClick=" + this.onClick + ")";
    }
}
