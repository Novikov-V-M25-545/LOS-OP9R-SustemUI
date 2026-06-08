package com.android.systemui.volume.panel.component.mediaoutput.domain.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.volume.domain.model.AudioOutputDevice;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaOutputComponentModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Calling implements MediaOutputComponentModel {
        public AudioOutputDevice device;
        public boolean isInAudioSharing;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Calling)) {
                return false;
            }
            Calling calling = (Calling) obj;
            return Intrinsics.areEqual(this.device, calling.device) && this.isInAudioSharing == calling.isInAudioSharing;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean getCanOpenAudioSwitcher() {
            return false;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final AudioOutputDevice getDevice() {
            return this.device;
        }

        public final int hashCode() {
            return Boolean.hashCode(false) + TransitionData$$ExternalSyntheticOutline0.m(this.device.hashCode() * 31, 31, this.isInAudioSharing);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean isInAudioSharing() {
            return this.isInAudioSharing;
        }

        public final String toString() {
            return "Calling(device=" + this.device + ", isInAudioSharing=" + this.isInAudioSharing + ", canOpenAudioSwitcher=false)";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Idle implements MediaOutputComponentModel {
        public boolean canOpenAudioSwitcher;
        public AudioOutputDevice device;
        public boolean isInAudioSharing;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) obj;
            return Intrinsics.areEqual(this.device, idle.device) && this.isInAudioSharing == idle.isInAudioSharing && this.canOpenAudioSwitcher == idle.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean getCanOpenAudioSwitcher() {
            return this.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final AudioOutputDevice getDevice() {
            return this.device;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.canOpenAudioSwitcher) + TransitionData$$ExternalSyntheticOutline0.m(this.device.hashCode() * 31, 31, this.isInAudioSharing);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean isInAudioSharing() {
            return this.isInAudioSharing;
        }

        public final String toString() {
            AudioOutputDevice audioOutputDevice = this.device;
            boolean z = this.isInAudioSharing;
            boolean z2 = this.canOpenAudioSwitcher;
            StringBuilder sb = new StringBuilder("Idle(device=");
            sb.append(audioOutputDevice);
            sb.append(", isInAudioSharing=");
            sb.append(z);
            sb.append(", canOpenAudioSwitcher=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaSession implements MediaOutputComponentModel {
        public boolean canOpenAudioSwitcher;
        public AudioOutputDevice device;
        public boolean isInAudioSharing;
        public boolean isPlaybackActive;
        public MediaDeviceSession session;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaSession)) {
                return false;
            }
            MediaSession mediaSession = (MediaSession) obj;
            return Intrinsics.areEqual(this.session, mediaSession.session) && this.isPlaybackActive == mediaSession.isPlaybackActive && Intrinsics.areEqual(this.device, mediaSession.device) && this.isInAudioSharing == mediaSession.isInAudioSharing && this.canOpenAudioSwitcher == mediaSession.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean getCanOpenAudioSwitcher() {
            return this.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final AudioOutputDevice getDevice() {
            return this.device;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.canOpenAudioSwitcher) + TransitionData$$ExternalSyntheticOutline0.m((this.device.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(this.session.hashCode() * 31, 31, this.isPlaybackActive)) * 31, 31, this.isInAudioSharing);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean isInAudioSharing() {
            return this.isInAudioSharing;
        }

        public final String toString() {
            MediaDeviceSession mediaDeviceSession = this.session;
            boolean z = this.isPlaybackActive;
            AudioOutputDevice audioOutputDevice = this.device;
            boolean z2 = this.isInAudioSharing;
            boolean z3 = this.canOpenAudioSwitcher;
            StringBuilder sb = new StringBuilder("MediaSession(session=");
            sb.append(mediaDeviceSession);
            sb.append(", isPlaybackActive=");
            sb.append(z);
            sb.append(", device=");
            sb.append(audioOutputDevice);
            sb.append(", isInAudioSharing=");
            sb.append(z2);
            sb.append(", canOpenAudioSwitcher=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, ")");
        }
    }

    boolean getCanOpenAudioSwitcher();

    AudioOutputDevice getDevice();

    boolean isInAudioSharing();
}
