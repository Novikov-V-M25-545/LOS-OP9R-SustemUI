package com.android.systemui.statusbar.notification.interruption;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface VisualInterruptionSuppressor {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EventLogData {
        public final String description;
        public final String number;

        public EventLogData(String str, String str2) {
            this.number = str;
            this.description = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EventLogData)) {
                return false;
            }
            EventLogData eventLogData = (EventLogData) obj;
            return Intrinsics.areEqual(this.number, eventLogData.number) && Intrinsics.areEqual(this.description, eventLogData.description);
        }

        public final int hashCode() {
            return this.description.hashCode() + (this.number.hashCode() * 31);
        }

        public final String toString() {
            return MotionLayout$$ExternalSyntheticOutline0.m("EventLogData(number=", this.number, ", description=", this.description, ")");
        }
    }

    default void start() {
    }
}
