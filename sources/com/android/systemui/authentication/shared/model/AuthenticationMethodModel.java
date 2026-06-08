package com.android.systemui.authentication.shared.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AuthenticationMethodModel implements Diffable {
    public final boolean isSecure;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Biometric extends AuthenticationMethodModel {
        public static final Biometric INSTANCE = new Biometric(true);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Biometric);
        }

        public final int hashCode() {
            return 351775715;
        }

        public final String toString() {
            return "Biometric";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class None extends AuthenticationMethodModel {
        public static final None INSTANCE = new None(false);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return -42893011;
        }

        public final String toString() {
            return "None";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Password extends AuthenticationMethodModel {
        public static final Password INSTANCE = new Password(true);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Password);
        }

        public final int hashCode() {
            return -302806512;
        }

        public final String toString() {
            return "Password";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Pattern extends AuthenticationMethodModel {
        public static final Pattern INSTANCE = new Pattern(true);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pattern);
        }

        public final int hashCode() {
            return -840115845;
        }

        public final String toString() {
            return "Pattern";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Pin extends AuthenticationMethodModel {
        public static final Pin INSTANCE = new Pin(true);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Pin);
        }

        public final int hashCode() {
            return 829902080;
        }

        public final String toString() {
            return "Pin";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Sim extends AuthenticationMethodModel {
        public static final Sim INSTANCE = new Sim(true);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Sim);
        }

        public final int hashCode() {
            return 829904962;
        }

        public final String toString() {
            return "Sim";
        }
    }

    public AuthenticationMethodModel(boolean z) {
        this.isSecure = z;
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("authenticationMethod", toString());
    }
}
