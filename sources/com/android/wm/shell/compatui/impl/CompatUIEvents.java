package com.android.wm.shell.compatui.impl;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CompatUIEvents {
    public final int eventId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SizeCompatRestartButtonAppeared extends CompatUIEvents {
        public int taskId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SizeCompatRestartButtonAppeared) && this.taskId == ((SizeCompatRestartButtonAppeared) obj).taskId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.taskId, "SizeCompatRestartButtonAppeared(taskId=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SizeCompatRestartButtonClicked extends CompatUIEvents {
        public final int taskId;

        public SizeCompatRestartButtonClicked(int i) {
            super(1);
            this.taskId = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SizeCompatRestartButtonClicked) && this.taskId == ((SizeCompatRestartButtonClicked) obj).taskId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.taskId, "SizeCompatRestartButtonClicked(taskId=", ")");
        }
    }

    public CompatUIEvents(int i) {
        this.eventId = i;
    }
}
