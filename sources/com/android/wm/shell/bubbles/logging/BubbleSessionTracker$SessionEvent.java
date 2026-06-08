package com.android.wm.shell.bubbles.logging;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BubbleSessionTracker$SessionEvent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Ended extends BubbleSessionTracker$SessionEvent {
        public final boolean forBubbleBar;

        public Ended(boolean z) {
            this.forBubbleBar = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Ended) && this.forBubbleBar == ((Ended) obj).forBubbleBar;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.forBubbleBar);
        }

        public final String toString() {
            return ClockEventController$$ExternalSyntheticOutline0.m("Ended(forBubbleBar=", ")", this.forBubbleBar);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Started extends BubbleSessionTracker$SessionEvent {
        public final boolean forBubbleBar;
        public final String selectedBubblePackage;

        public Started(String str, boolean z) {
            this.forBubbleBar = z;
            this.selectedBubblePackage = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Started)) {
                return false;
            }
            Started started = (Started) obj;
            return this.forBubbleBar == started.forBubbleBar && this.selectedBubblePackage.equals(started.selectedBubblePackage);
        }

        public final int hashCode() {
            return this.selectedBubblePackage.hashCode() + (Boolean.hashCode(this.forBubbleBar) * 31);
        }

        public final String toString() {
            return "Started(forBubbleBar=" + this.forBubbleBar + ", selectedBubblePackage=" + this.selectedBubblePackage + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SwitchedBubble extends BubbleSessionTracker$SessionEvent {
        public final boolean forBubbleBar;
        public final String toBubblePackage;

        public SwitchedBubble(String str, boolean z) {
            this.forBubbleBar = z;
            this.toBubblePackage = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SwitchedBubble)) {
                return false;
            }
            SwitchedBubble switchedBubble = (SwitchedBubble) obj;
            return this.forBubbleBar == switchedBubble.forBubbleBar && this.toBubblePackage.equals(switchedBubble.toBubblePackage);
        }

        public final int hashCode() {
            return this.toBubblePackage.hashCode() + (Boolean.hashCode(this.forBubbleBar) * 31);
        }

        public final String toString() {
            return "SwitchedBubble(forBubbleBar=" + this.forBubbleBar + ", toBubblePackage=" + this.toBubblePackage + ")";
        }
    }
}
