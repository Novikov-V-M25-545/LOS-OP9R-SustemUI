package com.android.systemui.volume.panel.component.mediaoutput.domain.model;

import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceSessions {
    public final MediaDeviceSession local;
    public final MediaDeviceSession remote;

    public MediaDeviceSessions(MediaDeviceSession mediaDeviceSession, MediaDeviceSession mediaDeviceSession2) {
        this.local = mediaDeviceSession;
        this.remote = mediaDeviceSession2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceSessions)) {
            return false;
        }
        MediaDeviceSessions mediaDeviceSessions = (MediaDeviceSessions) obj;
        return Intrinsics.areEqual(this.local, mediaDeviceSessions.local) && Intrinsics.areEqual(this.remote, mediaDeviceSessions.remote);
    }

    public final int hashCode() {
        MediaDeviceSession mediaDeviceSession = this.local;
        int iHashCode = (mediaDeviceSession == null ? 0 : mediaDeviceSession.hashCode()) * 31;
        MediaDeviceSession mediaDeviceSession2 = this.remote;
        return iHashCode + (mediaDeviceSession2 != null ? mediaDeviceSession2.hashCode() : 0);
    }

    public final String toString() {
        return "MediaDeviceSessions(local=" + this.local + ", remote=" + this.remote + ")";
    }
}
