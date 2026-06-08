package com.android.systemui.screencapture.common.shared.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ScreenCaptureTarget {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class App implements ScreenCaptureTarget {
        public final int displayId;
        public final int taskId;

        public App(int i, int i2) {
            this.displayId = i;
            this.taskId = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof App)) {
                return false;
            }
            App app = (App) obj;
            return this.displayId == app.displayId && this.taskId == app.taskId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.taskId) + (Integer.hashCode(this.displayId) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.displayId, this.taskId, "App(displayId=", ", taskId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppContent implements ScreenCaptureTarget {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AppContent);
        }

        public final int hashCode() {
            return Integer.hashCode(0);
        }

        public final String toString() {
            return "AppContent(contentId=0)";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Fullscreen implements ScreenCaptureTarget {
        public final int displayId;

        public Fullscreen(int i) {
            this.displayId = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Fullscreen) && this.displayId == ((Fullscreen) obj).displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.displayId, "Fullscreen(displayId=", ")");
        }
    }
}
