package com.android.systemui.controls.panels;

import android.content.ComponentName;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SelectedComponentRepository$SelectedComponent {
    public ComponentName componentName;
    public boolean isPanel;
    public String name;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectedComponentRepository$SelectedComponent)) {
            return false;
        }
        SelectedComponentRepository$SelectedComponent selectedComponentRepository$SelectedComponent = (SelectedComponentRepository$SelectedComponent) obj;
        return Intrinsics.areEqual(this.name, selectedComponentRepository$SelectedComponent.name) && Intrinsics.areEqual(this.componentName, selectedComponentRepository$SelectedComponent.componentName) && this.isPanel == selectedComponentRepository$SelectedComponent.isPanel;
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        ComponentName componentName = this.componentName;
        return Boolean.hashCode(this.isPanel) + ((iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.name;
        ComponentName componentName = this.componentName;
        boolean z = this.isPanel;
        StringBuilder sb = new StringBuilder("SelectedComponent(name=");
        sb.append(str);
        sb.append(", componentName=");
        sb.append(componentName);
        sb.append(", isPanel=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z, ")");
    }
}
