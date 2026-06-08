package com.android.systemui.media.remedia.ui.viewmodel;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCardGutsViewModel {
    public boolean isVisible;
    public MediaViewModel$$ExternalSyntheticLambda0 onLongClick;
    public MediaGutsButtonViewModel primaryAction;
    public MediaGutsButtonViewModel secondaryAction;
    public MediaGutsSettingsButtonViewModel settingsButton;
    public String text;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaCardGutsViewModel)) {
            return false;
        }
        MediaCardGutsViewModel mediaCardGutsViewModel = (MediaCardGutsViewModel) obj;
        return this.isVisible == mediaCardGutsViewModel.isVisible && this.text.equals(mediaCardGutsViewModel.text) && this.primaryAction.equals(mediaCardGutsViewModel.primaryAction) && Intrinsics.areEqual(this.secondaryAction, mediaCardGutsViewModel.secondaryAction) && this.settingsButton.equals(mediaCardGutsViewModel.settingsButton) && this.onLongClick.equals(mediaCardGutsViewModel.onLongClick);
    }

    public final int hashCode() {
        int iHashCode = (this.primaryAction.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isVisible) * 31, this.text, 31)) * 31;
        MediaGutsButtonViewModel mediaGutsButtonViewModel = this.secondaryAction;
        return this.onLongClick.hashCode() + ((this.settingsButton.hashCode() + ((iHashCode + (mediaGutsButtonViewModel == null ? 0 : mediaGutsButtonViewModel.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "MediaCardGutsViewModel(isVisible=" + this.isVisible + ", text=" + this.text + ", primaryAction=" + this.primaryAction + ", secondaryAction=" + this.secondaryAction + ", settingsButton=" + this.settingsButton + ", onLongClick=" + this.onLongClick + ")";
    }
}
