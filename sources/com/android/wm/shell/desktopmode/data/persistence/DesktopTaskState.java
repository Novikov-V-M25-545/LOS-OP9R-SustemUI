package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public enum DesktopTaskState implements Internal.EnumLite {
    VISIBLE(0),
    MINIMIZED(1);

    private final int value;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DesktopTaskStateVerifier implements Internal.EnumVerifier {
        public static final DesktopTaskStateVerifier INSTANCE = new DesktopTaskStateVerifier();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public final boolean isInRange(int i) {
            return (i != 0 ? i != 1 ? null : DesktopTaskState.MINIMIZED : DesktopTaskState.VISIBLE) != null;
        }
    }

    DesktopTaskState(int i) {
        this.value = i;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }
}
