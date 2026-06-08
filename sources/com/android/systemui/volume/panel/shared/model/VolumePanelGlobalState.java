package com.android.systemui.volume.panel.shared.model;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelGlobalState {
    public final boolean isVisible;

    public VolumePanelGlobalState(boolean z) {
        this.isVisible = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VolumePanelGlobalState) && this.isVisible == ((VolumePanelGlobalState) obj).isVisible;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isVisible);
    }

    public final String toString() {
        return ClockEventController$$ExternalSyntheticOutline0.m("VolumePanelGlobalState(isVisible=", ")", this.isVisible);
    }
}
