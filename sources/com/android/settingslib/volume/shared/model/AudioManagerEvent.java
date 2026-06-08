package com.android.settingslib.volume.shared.model;

import android.media.AudioSystem;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface AudioManagerEvent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternalRingerModeChanged implements AudioManagerEvent {
        public static final InternalRingerModeChanged INSTANCE = new InternalRingerModeChanged();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InternalRingerModeChanged);
        }

        public final int hashCode() {
            return 648091418;
        }

        public final String toString() {
            return "InternalRingerModeChanged";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StreamDevicesChanged implements AudioManagerEvent {
        public static final StreamDevicesChanged INSTANCE = new StreamDevicesChanged();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof StreamDevicesChanged);
        }

        public final int hashCode() {
            return 1307421940;
        }

        public final String toString() {
            return "StreamDevicesChanged";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StreamMasterMuteChanged implements AudioManagerEvent {
        public static final StreamMasterMuteChanged INSTANCE = new StreamMasterMuteChanged();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof StreamMasterMuteChanged);
        }

        public final int hashCode() {
            return 591006620;
        }

        public final String toString() {
            return "StreamMasterMuteChanged";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StreamMuteChanged implements StreamAudioManagerEvent {
        public int audioStream;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamMuteChanged)) {
                return false;
            }
            int i = this.audioStream;
            int i2 = ((StreamMuteChanged) obj).audioStream;
            Set set = AudioStream.supportedStreamTypes;
            return i == i2;
        }

        @Override // com.android.settingslib.volume.shared.model.StreamAudioManagerEvent
        /* JADX INFO: renamed from: getAudioStream-2ffMKO0, reason: not valid java name */
        public final int mo918getAudioStream2ffMKO0() {
            return this.audioStream;
        }

        public final int hashCode() {
            int i = this.audioStream;
            Set set = AudioStream.supportedStreamTypes;
            return Integer.hashCode(i);
        }

        public final String toString() {
            int i = this.audioStream;
            Set set = AudioStream.supportedStreamTypes;
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("StreamMuteChanged(audioStream=", AudioSystem.streamToString(i), ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StreamVolumeChanged implements StreamAudioManagerEvent {
        public int audioStream;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamVolumeChanged)) {
                return false;
            }
            int i = this.audioStream;
            int i2 = ((StreamVolumeChanged) obj).audioStream;
            Set set = AudioStream.supportedStreamTypes;
            return i == i2;
        }

        @Override // com.android.settingslib.volume.shared.model.StreamAudioManagerEvent
        /* JADX INFO: renamed from: getAudioStream-2ffMKO0 */
        public final int mo918getAudioStream2ffMKO0() {
            return this.audioStream;
        }

        public final int hashCode() {
            int i = this.audioStream;
            Set set = AudioStream.supportedStreamTypes;
            return Integer.hashCode(i);
        }

        public final String toString() {
            int i = this.audioStream;
            Set set = AudioStream.supportedStreamTypes;
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("StreamVolumeChanged(audioStream=", AudioSystem.streamToString(i), ")");
        }
    }
}
