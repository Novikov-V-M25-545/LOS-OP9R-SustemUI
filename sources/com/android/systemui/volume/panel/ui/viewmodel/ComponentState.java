package com.android.systemui.volume.panel.ui.viewmodel;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ComponentState {
    public ComposeVolumePanelUiComponent component;
    public boolean isVisible;
    public String key;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentState)) {
            return false;
        }
        ComponentState componentState = (ComponentState) obj;
        return Intrinsics.areEqual(this.key, componentState.key) && Intrinsics.areEqual(this.component, componentState.component) && this.isVisible == componentState.isVisible;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isVisible) + ((this.component.hashCode() + (this.key.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.key;
        ComposeVolumePanelUiComponent composeVolumePanelUiComponent = this.component;
        boolean z = this.isVisible;
        StringBuilder sb = new StringBuilder("ComponentState(key=");
        sb.append(str);
        sb.append(", component=");
        sb.append(composeVolumePanelUiComponent);
        sb.append(", isVisible=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z, ")");
    }
}
