package com.android.systemui.qs.tiles.impl.modes.domain.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.common.shared.model.Icon;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesTileModel {
    public final List activeModes;
    public final Icon.Loaded icon;
    public final boolean isActivated;
    public final ZenMode quickMode;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActiveMode {
        public final String id;
        public final String name;

        public ActiveMode(String str, String str2) {
            this.id = str;
            this.name = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActiveMode)) {
                return false;
            }
            ActiveMode activeMode = (ActiveMode) obj;
            return Intrinsics.areEqual(this.id, activeMode.id) && Intrinsics.areEqual(this.name, activeMode.name);
        }

        public final int hashCode() {
            String str = this.id;
            return this.name.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            return MotionLayout$$ExternalSyntheticOutline0.m("ActiveMode(id=", this.id, ", name=", this.name, ")");
        }
    }

    public ModesTileModel(boolean z, List list, Icon.Loaded loaded, ZenMode zenMode) {
        this.isActivated = z;
        this.activeModes = list;
        this.icon = loaded;
        this.quickMode = zenMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModesTileModel)) {
            return false;
        }
        ModesTileModel modesTileModel = (ModesTileModel) obj;
        return this.isActivated == modesTileModel.isActivated && Intrinsics.areEqual(this.activeModes, modesTileModel.activeModes) && Intrinsics.areEqual(this.icon, modesTileModel.icon) && Intrinsics.areEqual(this.quickMode, modesTileModel.quickMode);
    }

    public final int hashCode() {
        int iHashCode = (this.icon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.activeModes, Boolean.hashCode(this.isActivated) * 31, 31)) * 31;
        ZenMode zenMode = this.quickMode;
        return iHashCode + (zenMode == null ? 0 : zenMode.hashCode());
    }

    public final String toString() {
        return "ModesTileModel(isActivated=" + this.isActivated + ", activeModes=" + this.activeModes + ", icon=" + this.icon + ", quickMode=" + this.quickMode + ")";
    }
}
