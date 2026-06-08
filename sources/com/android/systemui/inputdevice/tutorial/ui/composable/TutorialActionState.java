package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface TutorialActionState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Error implements TutorialActionState {
        public static final Error INSTANCE = new Error();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Error);
        }

        public final int hashCode() {
            return -1127423507;
        }

        public final String toString() {
            return "Error";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Finished implements TutorialActionState {
        public final int successAnimation;

        public Finished(int i) {
            this.successAnimation = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Finished) && this.successAnimation == ((Finished) obj).successAnimation;
        }

        public final int hashCode() {
            return Integer.hashCode(this.successAnimation);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.successAnimation, "Finished(successAnimation=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InProgress implements TutorialActionState, Progress {
        public String endMarker;
        public float progress;
        public String startMarker;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) obj;
            return Float.compare(this.progress, inProgress.progress) == 0 && Intrinsics.areEqual(this.startMarker, inProgress.startMarker) && Intrinsics.areEqual(this.endMarker, inProgress.endMarker);
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public final String getEndMarker() {
            return this.endMarker;
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public final float getProgress() {
            return this.progress;
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public final String getStartMarker() {
            return this.startMarker;
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.progress) * 31;
            String str = this.startMarker;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.endMarker;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            float f = this.progress;
            String str = this.startMarker;
            String str2 = this.endMarker;
            StringBuilder sb = new StringBuilder("InProgress(progress=");
            sb.append(f);
            sb.append(", startMarker=");
            sb.append(str);
            sb.append(", endMarker=");
            return MediaType$$ExternalSyntheticOutline0.m(sb, str2, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InProgressAfterError implements TutorialActionState, Progress {
        public InProgress inProgress;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InProgressAfterError) && Intrinsics.areEqual(this.inProgress, ((InProgressAfterError) obj).inProgress);
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public final String getEndMarker() {
            return this.inProgress.endMarker;
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public final float getProgress() {
            return this.inProgress.progress;
        }

        @Override // com.android.systemui.inputdevice.tutorial.ui.composable.Progress
        public final String getStartMarker() {
            return this.inProgress.startMarker;
        }

        public final int hashCode() {
            return this.inProgress.hashCode();
        }

        public final String toString() {
            return "InProgressAfterError(inProgress=" + this.inProgress + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotStarted implements TutorialActionState {
        public static final NotStarted INSTANCE = new NotStarted();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotStarted);
        }

        public final int hashCode() {
            return -757726871;
        }

        public final String toString() {
            return "NotStarted";
        }
    }
}
