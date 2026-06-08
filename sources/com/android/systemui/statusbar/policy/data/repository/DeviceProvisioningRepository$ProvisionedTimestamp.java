package com.android.systemui.statusbar.policy.data.repository;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DeviceProvisioningRepository$ProvisionedTimestamp {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AtInstant extends DeviceProvisioningRepository$ProvisionedTimestamp {
        public final Instant instant;

        public AtInstant(Instant instant) {
            this.instant = instant;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AtInstant) && Intrinsics.areEqual(this.instant, ((AtInstant) obj).instant);
        }

        public final int hashCode() {
            return this.instant.hashCode();
        }

        public final String toString() {
            return "AtInstant(instant=" + this.instant + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotProvisioned extends DeviceProvisioningRepository$ProvisionedTimestamp {
        public static final NotProvisioned INSTANCE = new NotProvisioned();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unknown extends DeviceProvisioningRepository$ProvisionedTimestamp {
        public static final Unknown INSTANCE = new Unknown();
    }
}
