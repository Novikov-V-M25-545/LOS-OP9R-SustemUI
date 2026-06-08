package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public enum DesktopTaskTilingState implements Internal.EnumLite {
    NONE(1),
    LEFT(2),
    RIGHT(3);

    private final int value;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DesktopTaskTilingStateVerifier implements Internal.EnumVerifier {
        public static final DesktopTaskTilingStateVerifier INSTANCE = new DesktopTaskTilingStateVerifier();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public final boolean isInRange(int i) {
            return DesktopTaskTilingState.forNumber(i) != null;
        }
    }

    DesktopTaskTilingState(int i) {
        this.value = i;
    }

    public static DesktopTaskTilingState forNumber(int i) {
        if (i == 1) {
            return NONE;
        }
        if (i == 2) {
            return LEFT;
        }
        if (i != 3) {
            return null;
        }
        return RIGHT;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }
}
