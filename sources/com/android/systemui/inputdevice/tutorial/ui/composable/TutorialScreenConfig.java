package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.airbnb.lottie.compose.LottieDynamicProperties;
import com.android.wm.shell.R;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TutorialScreenConfig {
    public final Animations animations;
    public final Colors colors;
    public final Strings strings;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Animations {
        public final int educationResId;

        public Animations(int i) {
            this.educationResId = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Animations) && this.educationResId == ((Animations) obj).educationResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.educationResId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.educationResId, "Animations(educationResId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Colors {
        public final LottieDynamicProperties animationColors;
        public final long background;
        public final long bodyText;
        public final long title;

        public Colors(long j, long j2, LottieDynamicProperties lottieDynamicProperties) {
            int iM445toArgb8_81llA = ColorKt.m445toArgb8_81llA(j);
            long j3 = Color.White;
            double dCalculateContrast = ColorUtils.calculateContrast(ColorKt.m445toArgb8_81llA(j3), iM445toArgb8_81llA);
            long j4 = Color.Black;
            j3 = dCalculateContrast < ColorUtils.calculateContrast(ColorKt.m445toArgb8_81llA(j4), iM445toArgb8_81llA) ? j4 : j3;
            this.background = j;
            this.title = j2;
            this.bodyText = j3;
            this.animationColors = lottieDynamicProperties;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Colors)) {
                return false;
            }
            Colors colors = (Colors) obj;
            long j = colors.background;
            int i = Color.$r8$clinit;
            return ULong.m2651equalsimpl0(this.background, j) && ULong.m2651equalsimpl0(this.title, colors.title) && ULong.m2651equalsimpl0(this.bodyText, colors.bodyText) && Intrinsics.areEqual(this.animationColors, colors.animationColors);
        }

        public final int hashCode() {
            int i = Color.$r8$clinit;
            return this.animationColors.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.background) * 31, 31, this.title), 31, this.bodyText);
        }

        public final String toString() {
            String strM442toStringimpl = Color.m442toStringimpl(this.background);
            String strM442toStringimpl2 = Color.m442toStringimpl(this.title);
            String strM442toStringimpl3 = Color.m442toStringimpl(this.bodyText);
            StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Colors(background=", strM442toStringimpl, ", title=", strM442toStringimpl2, ", bodyText=");
            sbM.append(strM442toStringimpl3);
            sbM.append(", animationColors=");
            sbM.append(this.animationColors);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Strings {
        public final int bodyErrorResId;
        public final int bodyResId;
        public final int bodySuccessResId;
        public final int titleResId;
        public final int titleSuccessResId;

        public Strings(int i, int i2, int i3, int i4, int i5) {
            this.titleResId = i;
            this.bodyResId = i2;
            this.titleSuccessResId = i3;
            this.bodySuccessResId = i4;
            this.bodyErrorResId = i5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Strings)) {
                return false;
            }
            Strings strings = (Strings) obj;
            return this.titleResId == strings.titleResId && this.bodyResId == strings.bodyResId && this.titleSuccessResId == strings.titleSuccessResId && this.bodySuccessResId == strings.bodySuccessResId && this.bodyErrorResId == strings.bodyErrorResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.bodyErrorResId) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.string.gesture_error_title, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bodySuccessResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.titleSuccessResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bodyResId, Integer.hashCode(this.titleResId) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.titleResId, this.bodyResId, "Strings(titleResId=", ", bodyResId=", ", titleSuccessResId=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, this.titleSuccessResId, ", bodySuccessResId=", this.bodySuccessResId, ", titleErrorResId=");
            return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(sbM, R.string.gesture_error_title, ", bodyErrorResId=", this.bodyErrorResId, ")");
        }
    }

    public TutorialScreenConfig(Colors colors, Strings strings, Animations animations) {
        this.colors = colors;
        this.strings = strings;
        this.animations = animations;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TutorialScreenConfig)) {
            return false;
        }
        TutorialScreenConfig tutorialScreenConfig = (TutorialScreenConfig) obj;
        return Intrinsics.areEqual(this.colors, tutorialScreenConfig.colors) && Intrinsics.areEqual(this.strings, tutorialScreenConfig.strings) && Intrinsics.areEqual(this.animations, tutorialScreenConfig.animations);
    }

    public final int hashCode() {
        return Integer.hashCode(this.animations.educationResId) + ((this.strings.hashCode() + (this.colors.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TutorialScreenConfig(colors=" + this.colors + ", strings=" + this.strings + ", animations=" + this.animations + ")";
    }
}
