package com.android.systemui.screencapture.common.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ScreenCaptureUiState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Invisible implements ScreenCaptureUiState {
        public static final Invisible INSTANCE = new Invisible();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Invisible);
        }

        public final int hashCode() {
            return -1952100416;
        }

        public final String toString() {
            return "Invisible";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Visible implements ScreenCaptureUiState {
        public ScreenCaptureUiParameters parameters;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Visible) && Intrinsics.areEqual(this.parameters, ((Visible) obj).parameters);
        }

        public final int hashCode() {
            return this.parameters.hashCode();
        }

        public final String toString() {
            return "Visible(parameters=" + this.parameters + ")";
        }
    }
}
