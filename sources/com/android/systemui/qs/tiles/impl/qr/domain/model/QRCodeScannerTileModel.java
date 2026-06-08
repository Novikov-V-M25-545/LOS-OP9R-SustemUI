package com.android.systemui.qs.tiles.impl.qr.domain.model;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface QRCodeScannerTileModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Available implements QRCodeScannerTileModel {
        public Intent intent;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Available) && Intrinsics.areEqual(this.intent, ((Available) obj).intent);
        }

        public final int hashCode() {
            return this.intent.hashCode();
        }

        public final String toString() {
            return "Available(intent=" + this.intent + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TemporarilyUnavailable implements QRCodeScannerTileModel {
        public static final TemporarilyUnavailable INSTANCE = new TemporarilyUnavailable();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TemporarilyUnavailable);
        }

        public final int hashCode() {
            return -684068981;
        }

        public final String toString() {
            return "TemporarilyUnavailable";
        }
    }
}
