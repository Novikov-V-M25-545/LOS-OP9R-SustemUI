package com.android.systemui.accessibility.data.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CaptioningModel {
    public boolean isSystemAudioCaptioningEnabled;
    public boolean isSystemAudioCaptioningUiEnabled;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CaptioningModel)) {
            return false;
        }
        CaptioningModel captioningModel = (CaptioningModel) obj;
        return this.isSystemAudioCaptioningUiEnabled == captioningModel.isSystemAudioCaptioningUiEnabled && this.isSystemAudioCaptioningEnabled == captioningModel.isSystemAudioCaptioningEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSystemAudioCaptioningEnabled) + (Boolean.hashCode(this.isSystemAudioCaptioningUiEnabled) * 31);
    }

    public final String toString() {
        return "CaptioningModel(isSystemAudioCaptioningUiEnabled=" + this.isSystemAudioCaptioningUiEnabled + ", isSystemAudioCaptioningEnabled=" + this.isSystemAudioCaptioningEnabled + ")";
    }
}
