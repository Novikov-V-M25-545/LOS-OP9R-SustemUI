package com.android.systemui.media.remedia.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaNavigationViewModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Hidden implements MediaNavigationViewModel {
        public static final Hidden INSTANCE = new Hidden();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Hidden);
        }

        public final int hashCode() {
            return -877663410;
        }

        public final String toString() {
            return "Hidden";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Showing implements MediaNavigationViewModel {
        public String contentDescription;
        public boolean isScrubbing;
        public boolean isSquiggly;
        public MediaSecondaryActionViewModel left;
        public MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda6 onScrubChange;
        public MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 onScrubFinished;
        public float progress;
        public MediaSecondaryActionViewModel right;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Showing)) {
                return false;
            }
            Showing showing = (Showing) obj;
            return Float.compare(this.progress, showing.progress) == 0 && this.left.equals(showing.left) && this.right.equals(showing.right) && this.isSquiggly == showing.isSquiggly && this.isScrubbing == showing.isScrubbing && this.onScrubChange.equals(showing.onScrubChange) && this.onScrubFinished.equals(showing.onScrubFinished) && Intrinsics.areEqual(this.contentDescription, showing.contentDescription);
        }

        public final int hashCode() {
            return this.contentDescription.hashCode() + ((this.onScrubFinished.hashCode() + ((this.onScrubChange.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.right.hashCode() + ((this.left.hashCode() + (Float.hashCode(this.progress) * 31)) * 31)) * 31, 31, this.isSquiggly), 31, this.isScrubbing)) * 31)) * 31);
        }

        public final String toString() {
            return "Showing(progress=" + this.progress + ", left=" + this.left + ", right=" + this.right + ", isSquiggly=" + this.isSquiggly + ", isScrubbing=" + this.isScrubbing + ", onScrubChange=" + this.onScrubChange + ", onScrubFinished=" + this.onScrubFinished + ", contentDescription=" + this.contentDescription + ")";
        }
    }
}
