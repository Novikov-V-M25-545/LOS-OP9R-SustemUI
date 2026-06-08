package androidx.navigationevent;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationEventState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Idle extends NavigationEventState {
        public final List backInfo;
        public final NavigationEventInfo$NotProvided currentInfo;
        public final List forwardInfo;

        public Idle(NavigationEventInfo$NotProvided navigationEventInfo$NotProvided, List list, List list2) {
            this.currentInfo = navigationEventInfo$NotProvided;
            this.backInfo = list;
            this.forwardInfo = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Idle.class != obj.getClass()) {
                return false;
            }
            Idle idle = (Idle) obj;
            return Intrinsics.areEqual(this.backInfo, idle.backInfo) && Intrinsics.areEqual(this.currentInfo, idle.currentInfo) && Intrinsics.areEqual(this.forwardInfo, idle.forwardInfo);
        }

        @Override // androidx.navigationevent.NavigationEventState
        public final List getBackInfo() {
            return this.backInfo;
        }

        @Override // androidx.navigationevent.NavigationEventState
        public final NavigationEventInfo$NotProvided getCurrentInfo() {
            return this.currentInfo;
        }

        @Override // androidx.navigationevent.NavigationEventState
        public final List getForwardInfo() {
            return this.forwardInfo;
        }

        public final int hashCode() {
            return this.forwardInfo.hashCode() + ((this.currentInfo.hashCode() + (this.backInfo.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "Idle(currentInfo=" + this.currentInfo + ", backInfo=" + this.backInfo + ", forwardInfo=" + this.forwardInfo + ')';
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InProgress extends NavigationEventState {
        public final List backInfo;
        public final NavigationEventInfo$NotProvided currentInfo;
        public final List forwardInfo;
        public final NavigationEvent latestEvent;

        public InProgress(NavigationEventInfo$NotProvided navigationEventInfo$NotProvided, List list, List list2, NavigationEvent navigationEvent) {
            this.currentInfo = navigationEventInfo$NotProvided;
            this.backInfo = list;
            this.forwardInfo = list2;
            this.latestEvent = navigationEvent;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || InProgress.class != obj.getClass()) {
                return false;
            }
            InProgress inProgress = (InProgress) obj;
            return Intrinsics.areEqual(this.backInfo, inProgress.backInfo) && Intrinsics.areEqual(this.currentInfo, inProgress.currentInfo) && Intrinsics.areEqual(this.forwardInfo, inProgress.forwardInfo) && Intrinsics.areEqual(this.latestEvent, inProgress.latestEvent);
        }

        @Override // androidx.navigationevent.NavigationEventState
        public final List getBackInfo() {
            return this.backInfo;
        }

        @Override // androidx.navigationevent.NavigationEventState
        public final NavigationEventInfo$NotProvided getCurrentInfo() {
            return this.currentInfo;
        }

        @Override // androidx.navigationevent.NavigationEventState
        public final List getForwardInfo() {
            return this.forwardInfo;
        }

        public final int hashCode() {
            return this.latestEvent.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.forwardInfo, (this.currentInfo.hashCode() + (this.backInfo.hashCode() * 31)) * 31, 31);
        }

        public final String toString() {
            return "InProgress(currentInfo=" + this.currentInfo + ", backInfo=" + this.backInfo + ", forwardInfo=" + this.forwardInfo + ", latestEvent=" + this.latestEvent + ')';
        }
    }

    public abstract List getBackInfo();

    public abstract NavigationEventInfo$NotProvided getCurrentInfo();

    public abstract List getForwardInfo();
}
