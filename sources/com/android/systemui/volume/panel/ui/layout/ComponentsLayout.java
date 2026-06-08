package com.android.systemui.volume.panel.ui.layout;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ComponentsLayout {
    public ComponentState bottomBarComponent;
    public List contentComponents;
    public List footerComponents;
    public List headerComponents;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentsLayout)) {
            return false;
        }
        ComponentsLayout componentsLayout = (ComponentsLayout) obj;
        return Intrinsics.areEqual(this.headerComponents, componentsLayout.headerComponents) && Intrinsics.areEqual(this.contentComponents, componentsLayout.contentComponents) && Intrinsics.areEqual(this.footerComponents, componentsLayout.footerComponents) && Intrinsics.areEqual(this.bottomBarComponent, componentsLayout.bottomBarComponent);
    }

    public final int hashCode() {
        return this.bottomBarComponent.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.footerComponents, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.contentComponents, this.headerComponents.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ComponentsLayout(headerComponents=" + this.headerComponents + ", contentComponents=" + this.contentComponents + ", footerComponents=" + this.footerComponents + ", bottomBarComponent=" + this.bottomBarComponent + ")";
    }
}
