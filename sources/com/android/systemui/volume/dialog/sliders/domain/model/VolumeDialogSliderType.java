package com.android.systemui.volume.dialog.sliders.domain.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface VolumeDialogSliderType {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AudioSharingStream implements VolumeDialogSliderType {
        public int audioStream;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AudioSharingStream) && this.audioStream == ((AudioSharingStream) obj).audioStream;
        }

        @Override // com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType
        public final int getAudioStream() {
            return this.audioStream;
        }

        public final int hashCode() {
            return Integer.hashCode(this.audioStream);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.audioStream, "AudioSharingStream(audioStream=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoteMediaStream implements VolumeDialogSliderType {
        public int audioStream;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemoteMediaStream) && this.audioStream == ((RemoteMediaStream) obj).audioStream;
        }

        @Override // com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType
        public final int getAudioStream() {
            return this.audioStream;
        }

        public final int hashCode() {
            return Integer.hashCode(this.audioStream);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.audioStream, "RemoteMediaStream(audioStream=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Stream implements VolumeDialogSliderType {
        public int audioStream;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Stream) && this.audioStream == ((Stream) obj).audioStream;
        }

        @Override // com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType
        public final int getAudioStream() {
            return this.audioStream;
        }

        public final int hashCode() {
            return Integer.hashCode(this.audioStream);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.audioStream, "Stream(audioStream=", ")");
        }
    }

    int getAudioStream();
}
