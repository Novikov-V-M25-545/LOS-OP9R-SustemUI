package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface AuthenticationReason {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BiometricPromptAuthentication implements AuthenticationReason {
        public static final BiometricPromptAuthentication INSTANCE = new BiometricPromptAuthentication();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BiometricPromptAuthentication);
        }

        public final int hashCode() {
            return -1668294596;
        }

        public final String toString() {
            return "BiometricPromptAuthentication";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceEntryAuthentication implements AuthenticationReason {
        public static final DeviceEntryAuthentication INSTANCE = new DeviceEntryAuthentication();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DeviceEntryAuthentication);
        }

        public final int hashCode() {
            return 268387260;
        }

        public final String toString() {
            return "DeviceEntryAuthentication";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotRunning implements AuthenticationReason {
        public static final NotRunning INSTANCE = new NotRunning();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotRunning);
        }

        public final int hashCode() {
            return 1553231364;
        }

        public final String toString() {
            return "NotRunning";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OtherAuthentication implements AuthenticationReason {
        public static final OtherAuthentication INSTANCE = new OtherAuthentication();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OtherAuthentication);
        }

        public final int hashCode() {
            return 1596116496;
        }

        public final String toString() {
            return "OtherAuthentication";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsAuthentication implements AuthenticationReason {
        public final SettingsOperations settingsOperation;

        public SettingsAuthentication(SettingsOperations settingsOperations) {
            this.settingsOperation = settingsOperations;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SettingsAuthentication) && this.settingsOperation == ((SettingsAuthentication) obj).settingsOperation;
        }

        public final int hashCode() {
            return this.settingsOperation.hashCode();
        }

        public final String toString() {
            return "SettingsAuthentication(settingsOperation=" + this.settingsOperation + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsOperations {
        public static final /* synthetic */ SettingsOperations[] $VALUES;
        public static final SettingsOperations ENROLL_ENROLLING;
        public static final SettingsOperations ENROLL_FIND_SENSOR;
        public static final SettingsOperations OTHER;

        static {
            SettingsOperations settingsOperations = new SettingsOperations("ENROLL_ENROLLING", 0);
            ENROLL_ENROLLING = settingsOperations;
            SettingsOperations settingsOperations2 = new SettingsOperations("ENROLL_FIND_SENSOR", 1);
            ENROLL_FIND_SENSOR = settingsOperations2;
            SettingsOperations settingsOperations3 = new SettingsOperations("OTHER", 2);
            OTHER = settingsOperations3;
            SettingsOperations[] settingsOperationsArr = {settingsOperations, settingsOperations2, settingsOperations3};
            $VALUES = settingsOperationsArr;
            EnumEntriesKt.enumEntries(settingsOperationsArr);
        }

        public static SettingsOperations valueOf(String str) {
            return (SettingsOperations) Enum.valueOf(SettingsOperations.class, str);
        }

        public static SettingsOperations[] values() {
            return (SettingsOperations[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unknown implements AuthenticationReason {
        public static final Unknown INSTANCE = new Unknown();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        public final int hashCode() {
            return 367281330;
        }

        public final String toString() {
            return "Unknown";
        }
    }
}
