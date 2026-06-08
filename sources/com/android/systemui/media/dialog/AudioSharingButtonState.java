package com.android.systemui.media.dialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioSharingButtonState {
    public final boolean isActive;
    public final int resId;

    public AudioSharingButtonState(int i, boolean z) {
        this.resId = i;
        this.isActive = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioSharingButtonState)) {
            return false;
        }
        AudioSharingButtonState audioSharingButtonState = (AudioSharingButtonState) obj;
        return this.resId == audioSharingButtonState.resId && this.isActive == audioSharingButtonState.isActive;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isActive) + (Integer.hashCode(this.resId) * 31);
    }

    public final String toString() {
        return "AudioSharingButtonState(resId=" + this.resId + ", isActive=" + this.isActive + ")";
    }
}
