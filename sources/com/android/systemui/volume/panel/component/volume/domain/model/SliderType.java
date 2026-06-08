package com.android.systemui.volume.panel.component.volume.domain.model;

import android.media.AudioSystem;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface SliderType {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AudioSharingStream implements SliderType {
        public static final AudioSharingStream INSTANCE = new AudioSharingStream();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AudioSharingStream);
        }

        public final int hashCode() {
            return 16809646;
        }

        public final String toString() {
            return "AudioSharingStream";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaDeviceCast implements SliderType {
        public MediaDeviceSession session;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MediaDeviceCast) && Intrinsics.areEqual(this.session, ((MediaDeviceCast) obj).session);
        }

        public final int hashCode() {
            return this.session.hashCode();
        }

        public final String toString() {
            return "MediaDeviceCast(session=" + this.session + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Stream implements SliderType {
        public int stream;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Stream)) {
                return false;
            }
            int i = this.stream;
            int i2 = ((Stream) obj).stream;
            Set set = AudioStream.supportedStreamTypes;
            return i == i2;
        }

        public final int hashCode() {
            int i = this.stream;
            Set set = AudioStream.supportedStreamTypes;
            return Integer.hashCode(i);
        }

        public final String toString() {
            int i = this.stream;
            Set set = AudioStream.supportedStreamTypes;
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Stream(stream=", AudioSystem.streamToString(i), ")");
        }
    }
}
