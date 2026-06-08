package com.android.systemui.statusbar.featurepods.popups.ui.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.featurepods.popups.ui.model.ColorsModel;
import com.android.systemui.statusbar.featurepods.popups.ui.model.HoverBehavior;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PopupChipModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Hidden extends PopupChipModel {
        public final PopupChipId chipId;

        public Hidden(PopupChipId popupChipId) {
            this.chipId = popupChipId;
            Objects.toString(popupChipId);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Hidden) && this.chipId.equals(((Hidden) obj).chipId);
        }

        public final int hashCode() {
            return Boolean.hashCode(true) + (this.chipId.hashCode() * 31);
        }

        public final String toString() {
            return "Hidden(chipId=" + this.chipId + ", shouldAnimate=true)";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Shown extends PopupChipModel {
        public final PopupChipId chipId;
        public final String chipText;
        public final ColorsModel colors;
        public final String contentDescription;
        public final Function0 hidePopup;
        public final HoverBehavior hoverBehavior;
        public final List icons;
        public final boolean isPopupShown;
        public final Function0 showPopup;

        public Shown(PopupChipId popupChipId, List list, String str, HoverBehavior hoverBehavior, String str2, int i) {
            ColorsModel colorsModel = (i & 8) != 0 ? ColorsModel.SystemTheme.INSTANCE : ColorsModel.AvControlsTheme.INSTANCE;
            AnimatedDialog$$ExternalSyntheticLambda4 animatedDialog$$ExternalSyntheticLambda4 = new AnimatedDialog$$ExternalSyntheticLambda4();
            AnimatedDialog$$ExternalSyntheticLambda4 animatedDialog$$ExternalSyntheticLambda42 = new AnimatedDialog$$ExternalSyntheticLambda4();
            hoverBehavior = (i & 128) != 0 ? HoverBehavior.None.INSTANCE : hoverBehavior;
            str2 = (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? null : str2;
            this.chipId = popupChipId;
            this.icons = list;
            this.chipText = str;
            this.colors = colorsModel;
            this.isPopupShown = false;
            this.showPopup = animatedDialog$$ExternalSyntheticLambda4;
            this.hidePopup = animatedDialog$$ExternalSyntheticLambda42;
            this.hoverBehavior = hoverBehavior;
            this.contentDescription = str2;
            Objects.toString(popupChipId);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Shown)) {
                return false;
            }
            Shown shown = (Shown) obj;
            return Intrinsics.areEqual(this.chipId, shown.chipId) && Intrinsics.areEqual(this.icons, shown.icons) && Intrinsics.areEqual(this.chipText, shown.chipText) && Intrinsics.areEqual(this.colors, shown.colors) && this.isPopupShown == shown.isPopupShown && Intrinsics.areEqual(this.showPopup, shown.showPopup) && Intrinsics.areEqual(this.hidePopup, shown.hidePopup) && Intrinsics.areEqual(this.hoverBehavior, shown.hoverBehavior) && Intrinsics.areEqual(this.contentDescription, shown.contentDescription);
        }

        public final int hashCode() {
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icons, this.chipId.hashCode() * 31, 31);
            String str = this.chipText;
            int iHashCode = (this.hoverBehavior.hashCode() + ((this.hidePopup.hashCode() + ((this.showPopup.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((this.colors.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, this.isPopupShown)) * 31)) * 31)) * 31;
            String str2 = this.contentDescription;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            List list = this.icons;
            StringBuilder sb = new StringBuilder("Shown(chipId=");
            sb.append(this.chipId);
            sb.append(", icons=");
            sb.append(list);
            sb.append(", chipText=");
            sb.append(this.chipText);
            sb.append(", colors=");
            sb.append(this.colors);
            sb.append(", isPopupShown=");
            sb.append(this.isPopupShown);
            sb.append(", showPopup=");
            sb.append(this.showPopup);
            sb.append(", hidePopup=");
            sb.append(this.hidePopup);
            sb.append(", hoverBehavior=");
            sb.append(this.hoverBehavior);
            sb.append(", contentDescription=");
            return MediaType$$ExternalSyntheticOutline0.m(sb, this.contentDescription, ")");
        }
    }
}
