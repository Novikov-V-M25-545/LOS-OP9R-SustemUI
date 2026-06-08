package com.android.systemui.biometrics.shared.model;

import android.hardware.biometrics.BiometricSourceType;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface AuthenticationState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Acquired implements AuthenticationState {
        public int acquiredInfo;
        public BiometricSourceType biometricSourceType;
        public AuthenticationReason requestReason;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Acquired)) {
                return false;
            }
            Acquired acquired = (Acquired) obj;
            return this.biometricSourceType == acquired.biometricSourceType && Intrinsics.areEqual(this.requestReason, acquired.requestReason) && this.acquiredInfo == acquired.acquiredInfo;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.acquiredInfo) + ((this.requestReason.hashCode() + (this.biometricSourceType.hashCode() * 31)) * 31);
        }

        public final String toString() {
            BiometricSourceType biometricSourceType = this.biometricSourceType;
            AuthenticationReason authenticationReason = this.requestReason;
            int i = this.acquiredInfo;
            StringBuilder sb = new StringBuilder("Acquired(biometricSourceType=");
            sb.append(biometricSourceType);
            sb.append(", requestReason=");
            sb.append(authenticationReason);
            sb.append(", acquiredInfo=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Error implements AuthenticationState {
        public BiometricSourceType biometricSourceType;
        public int errCode;
        public String errString;
        public AuthenticationReason requestReason;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Error)) {
                return false;
            }
            Error error = (Error) obj;
            return this.biometricSourceType == error.biometricSourceType && Intrinsics.areEqual(this.errString, error.errString) && this.errCode == error.errCode && Intrinsics.areEqual(this.requestReason, error.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            int iHashCode = this.biometricSourceType.hashCode() * 31;
            String str = this.errString;
            return this.requestReason.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.errCode, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public final String toString() {
            return "Error(biometricSourceType=" + this.biometricSourceType + ", errString=" + this.errString + ", errCode=" + this.errCode + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Failed implements AuthenticationState {
        public BiometricSourceType biometricSourceType;
        public AuthenticationReason requestReason;
        public int userId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) obj;
            return this.biometricSourceType == failed.biometricSourceType && Intrinsics.areEqual(this.requestReason, failed.requestReason) && this.userId == failed.userId;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.userId) + ((this.requestReason.hashCode() + (this.biometricSourceType.hashCode() * 31)) * 31);
        }

        public final String toString() {
            BiometricSourceType biometricSourceType = this.biometricSourceType;
            AuthenticationReason authenticationReason = this.requestReason;
            int i = this.userId;
            StringBuilder sb = new StringBuilder("Failed(biometricSourceType=");
            sb.append(biometricSourceType);
            sb.append(", requestReason=");
            sb.append(authenticationReason);
            sb.append(", userId=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Help implements AuthenticationState {
        public BiometricSourceType biometricSourceType;
        public int helpCode;
        public String helpString;
        public AuthenticationReason requestReason;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Help)) {
                return false;
            }
            Help help = (Help) obj;
            return this.biometricSourceType == help.biometricSourceType && Intrinsics.areEqual(this.helpString, help.helpString) && this.helpCode == help.helpCode && Intrinsics.areEqual(this.requestReason, help.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            int iHashCode = this.biometricSourceType.hashCode() * 31;
            String str = this.helpString;
            return this.requestReason.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.helpCode, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        }

        public final String toString() {
            return "Help(biometricSourceType=" + this.biometricSourceType + ", helpString=" + this.helpString + ", helpCode=" + this.helpCode + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Idle implements AuthenticationState {
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            AuthenticationReason.NotRunning notRunning = AuthenticationReason.NotRunning.INSTANCE;
            return notRunning.equals(notRunning);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return null;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return AuthenticationReason.NotRunning.INSTANCE;
        }

        public final int hashCode() {
            return 1553231364;
        }

        public final String toString() {
            return "Idle(biometricSourceType=null, requestReason=" + AuthenticationReason.NotRunning.INSTANCE + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Started implements AuthenticationState {
        public BiometricSourceType biometricSourceType;
        public AuthenticationReason requestReason;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Started)) {
                return false;
            }
            Started started = (Started) obj;
            return this.biometricSourceType == started.biometricSourceType && Intrinsics.areEqual(this.requestReason, started.requestReason);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            return this.requestReason.hashCode() + (this.biometricSourceType.hashCode() * 31);
        }

        public final String toString() {
            return "Started(biometricSourceType=" + this.biometricSourceType + ", requestReason=" + this.requestReason + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Stopped implements AuthenticationState {
        public BiometricSourceType biometricSourceType;

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Stopped) || this.biometricSourceType != ((Stopped) obj).biometricSourceType) {
                return false;
            }
            AuthenticationReason.NotRunning notRunning = AuthenticationReason.NotRunning.INSTANCE;
            return notRunning.equals(notRunning);
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return AuthenticationReason.NotRunning.INSTANCE;
        }

        public final int hashCode() {
            return (this.biometricSourceType.hashCode() * 31) + 1553231364;
        }

        public final String toString() {
            return "Stopped(biometricSourceType=" + this.biometricSourceType + ", requestReason=" + AuthenticationReason.NotRunning.INSTANCE + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Succeeded implements AuthenticationState {
        public BiometricSourceType biometricSourceType;
        public boolean isStrongBiometric;
        public AuthenticationReason requestReason;
        public int userId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Succeeded)) {
                return false;
            }
            Succeeded succeeded = (Succeeded) obj;
            return this.biometricSourceType == succeeded.biometricSourceType && this.isStrongBiometric == succeeded.isStrongBiometric && Intrinsics.areEqual(this.requestReason, succeeded.requestReason) && this.userId == succeeded.userId;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final BiometricSourceType getBiometricSourceType() {
            return this.biometricSourceType;
        }

        @Override // com.android.systemui.biometrics.shared.model.AuthenticationState
        public final AuthenticationReason getRequestReason() {
            return this.requestReason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.userId) + ((this.requestReason.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(this.biometricSourceType.hashCode() * 31, 31, this.isStrongBiometric)) * 31);
        }

        public final String toString() {
            return "Succeeded(biometricSourceType=" + this.biometricSourceType + ", isStrongBiometric=" + this.isStrongBiometric + ", requestReason=" + this.requestReason + ", userId=" + this.userId + ")";
        }
    }

    BiometricSourceType getBiometricSourceType();

    AuthenticationReason getRequestReason();
}
