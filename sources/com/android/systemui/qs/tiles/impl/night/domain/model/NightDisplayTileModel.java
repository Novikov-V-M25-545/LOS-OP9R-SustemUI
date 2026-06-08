package com.android.systemui.qs.tiles.impl.night.domain.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface NightDisplayTileModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AutoModeCustom implements NightDisplayTileModel {
        public LocalTime endTime;
        public boolean is24HourFormat;
        public boolean isActivated;
        public boolean isEnrolledInForcedNightDisplayAutoMode;
        public LocalTime startTime;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoModeCustom)) {
                return false;
            }
            AutoModeCustom autoModeCustom = (AutoModeCustom) obj;
            return this.isActivated == autoModeCustom.isActivated && this.isEnrolledInForcedNightDisplayAutoMode == autoModeCustom.isEnrolledInForcedNightDisplayAutoMode && Intrinsics.areEqual(this.startTime, autoModeCustom.startTime) && Intrinsics.areEqual(this.endTime, autoModeCustom.endTime) && this.is24HourFormat == autoModeCustom.is24HourFormat;
        }

        public final int hashCode() {
            int iM = TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isActivated) * 31, 31, this.isEnrolledInForcedNightDisplayAutoMode);
            LocalTime localTime = this.startTime;
            int iHashCode = (iM + (localTime == null ? 0 : localTime.hashCode())) * 31;
            LocalTime localTime2 = this.endTime;
            return Boolean.hashCode(this.is24HourFormat) + ((iHashCode + (localTime2 != null ? localTime2.hashCode() : 0)) * 31);
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isActivated() {
            return this.isActivated;
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isEnrolledInForcedNightDisplayAutoMode() {
            return this.isEnrolledInForcedNightDisplayAutoMode;
        }

        public final String toString() {
            boolean z = this.isActivated;
            boolean z2 = this.isEnrolledInForcedNightDisplayAutoMode;
            LocalTime localTime = this.startTime;
            LocalTime localTime2 = this.endTime;
            boolean z3 = this.is24HourFormat;
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("AutoModeCustom(isActivated=", ", isEnrolledInForcedNightDisplayAutoMode=", ", startTime=", z, z2);
            sbM.append(localTime);
            sbM.append(", endTime=");
            sbM.append(localTime2);
            sbM.append(", is24HourFormat=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z3, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AutoModeOff implements NightDisplayTileModel {
        public boolean isActivated;
        public boolean isEnrolledInForcedNightDisplayAutoMode;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoModeOff)) {
                return false;
            }
            AutoModeOff autoModeOff = (AutoModeOff) obj;
            return this.isActivated == autoModeOff.isActivated && this.isEnrolledInForcedNightDisplayAutoMode == autoModeOff.isEnrolledInForcedNightDisplayAutoMode;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isEnrolledInForcedNightDisplayAutoMode) + (Boolean.hashCode(this.isActivated) * 31);
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isActivated() {
            return this.isActivated;
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isEnrolledInForcedNightDisplayAutoMode() {
            return this.isEnrolledInForcedNightDisplayAutoMode;
        }

        public final String toString() {
            return "AutoModeOff(isActivated=" + this.isActivated + ", isEnrolledInForcedNightDisplayAutoMode=" + this.isEnrolledInForcedNightDisplayAutoMode + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AutoModeTwilight implements NightDisplayTileModel {
        public boolean isActivated;
        public boolean isEnrolledInForcedNightDisplayAutoMode;
        public boolean isLocationEnabled;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoModeTwilight)) {
                return false;
            }
            AutoModeTwilight autoModeTwilight = (AutoModeTwilight) obj;
            return this.isActivated == autoModeTwilight.isActivated && this.isEnrolledInForcedNightDisplayAutoMode == autoModeTwilight.isEnrolledInForcedNightDisplayAutoMode && this.isLocationEnabled == autoModeTwilight.isLocationEnabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isLocationEnabled) + TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isActivated) * 31, 31, this.isEnrolledInForcedNightDisplayAutoMode);
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isActivated() {
            return this.isActivated;
        }

        @Override // com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel
        public final boolean isEnrolledInForcedNightDisplayAutoMode() {
            return this.isEnrolledInForcedNightDisplayAutoMode;
        }

        public final String toString() {
            boolean z = this.isActivated;
            boolean z2 = this.isEnrolledInForcedNightDisplayAutoMode;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m("AutoModeTwilight(isActivated=", ", isEnrolledInForcedNightDisplayAutoMode=", ", isLocationEnabled=", z, z2), this.isLocationEnabled, ")");
        }
    }

    boolean isActivated();

    boolean isEnrolledInForcedNightDisplayAutoMode();
}
