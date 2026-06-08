package com.android.systemui.qs.tiles.impl.irecording.data.model;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingModel {
    public boolean isRecording;

    public final boolean equals(Object obj) {
        return (obj instanceof IssueRecordingModel) && this.isRecording == ((IssueRecordingModel) obj).isRecording;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isRecording);
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("IssueRecordingModel(isRecording=", ")", this.isRecording);
    }
}
