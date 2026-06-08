package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PromptKind {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Biometric implements PromptKind {
        public final BiometricModalities activeModalities;
        public final PaneType paneType;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class PaneType {
            public static final /* synthetic */ PaneType[] $VALUES;
            public static final PaneType ONE_PANE_LARGE_SCREEN_LANDSCAPE;
            public static final PaneType ONE_PANE_NO_SENSOR_LANDSCAPE;
            public static final PaneType ONE_PANE_PORTRAIT;
            public static final PaneType TWO_PANE_LANDSCAPE;

            static {
                PaneType paneType = new PaneType("TWO_PANE_LANDSCAPE", 0);
                TWO_PANE_LANDSCAPE = paneType;
                PaneType paneType2 = new PaneType("ONE_PANE_PORTRAIT", 1);
                ONE_PANE_PORTRAIT = paneType2;
                PaneType paneType3 = new PaneType("ONE_PANE_NO_SENSOR_LANDSCAPE", 2);
                ONE_PANE_NO_SENSOR_LANDSCAPE = paneType3;
                PaneType paneType4 = new PaneType("ONE_PANE_LARGE_SCREEN_LANDSCAPE", 3);
                ONE_PANE_LARGE_SCREEN_LANDSCAPE = paneType4;
                PaneType[] paneTypeArr = {paneType, paneType2, paneType3, paneType4};
                $VALUES = paneTypeArr;
                EnumEntriesKt.enumEntries(paneTypeArr);
            }

            public static PaneType valueOf(String str) {
                return (PaneType) Enum.valueOf(PaneType.class, str);
            }

            public static PaneType[] values() {
                return (PaneType[]) $VALUES.clone();
            }
        }

        public Biometric(BiometricModalities biometricModalities, PaneType paneType) {
            this.activeModalities = biometricModalities;
            this.paneType = paneType;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Biometric)) {
                return false;
            }
            Biometric biometric = (Biometric) obj;
            return Intrinsics.areEqual(this.activeModalities, biometric.activeModalities) && this.paneType == biometric.paneType;
        }

        public final int hashCode() {
            return this.paneType.hashCode() + (this.activeModalities.hashCode() * 31);
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return true;
        }

        public final String toString() {
            return "Biometric(activeModalities=" + this.activeModalities + ", paneType=" + this.paneType + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class None implements PromptKind {
        public static final None INSTANCE = new None();

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Password implements PromptKind {
        public static final Password INSTANCE = new Password();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Password);
        }

        public final int hashCode() {
            return 1266244087;
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }

        public final String toString() {
            return "Password";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Pattern implements PromptKind {
        public static final Pattern INSTANCE = new Pattern();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pattern);
        }

        public final int hashCode() {
            return 873066676;
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }

        public final String toString() {
            return "Pattern";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Pin implements PromptKind {
        public static final Pin INSTANCE = new Pin();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pin);
        }

        public final int hashCode() {
            return -693442375;
        }

        @Override // com.android.systemui.biometrics.shared.model.PromptKind
        public final boolean isBiometric() {
            return false;
        }

        public final String toString() {
            return "Pin";
        }
    }

    boolean isBiometric();

    default boolean isCredential() {
        return (this instanceof Pin) || (this instanceof Pattern) || (this instanceof Password);
    }

    default boolean isOnePaneNoSensorLandscapeBiometric() {
        Biometric biometric = this instanceof Biometric ? (Biometric) this : null;
        return (biometric != null ? biometric.paneType : null) == Biometric.PaneType.ONE_PANE_NO_SENSOR_LANDSCAPE;
    }
}
