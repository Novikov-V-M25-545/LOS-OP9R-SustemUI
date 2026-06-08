package com.android.systemui.media.controls.shared.model;

import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager$Entry$stop$1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SuggestionData {
    public MediaDeviceManager$Entry$stop$1 onSuggestionSpaceVisible;
    public SuggestedMediaDeviceData suggestedMediaDeviceData;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestionData)) {
            return false;
        }
        SuggestionData suggestionData = (SuggestionData) obj;
        return Intrinsics.areEqual(this.suggestedMediaDeviceData, suggestionData.suggestedMediaDeviceData) && Intrinsics.areEqual(this.onSuggestionSpaceVisible, suggestionData.onSuggestionSpaceVisible);
    }

    public final int hashCode() {
        SuggestedMediaDeviceData suggestedMediaDeviceData = this.suggestedMediaDeviceData;
        return this.onSuggestionSpaceVisible.hashCode() + ((suggestedMediaDeviceData == null ? 0 : suggestedMediaDeviceData.hashCode()) * 31);
    }

    public final String toString() {
        return "SuggestionData(suggestedMediaDeviceData=" + this.suggestedMediaDeviceData + ", onSuggestionSpaceVisible=" + this.onSuggestionSpaceVisible + ")";
    }
}
