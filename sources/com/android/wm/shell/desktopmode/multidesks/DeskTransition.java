package com.android.wm.shell.desktopmode.multidesks;

import android.graphics.Rect;
import android.os.IBinder;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopDisplayEventHandler;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$EnterReason;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ExitReason;
import com.android.wm.shell.desktopmode.DesktopTasksController$$ExternalSyntheticLambda15;
import com.android.wm.shell.desktopmode.DesktopTasksController$$ExternalSyntheticLambda9;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DeskTransition {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActivateDesk implements DeskTransition {
        public final int deskId;
        public final int displayId;
        public final DesktopModeEventLogger$Companion$EnterReason enterReason;
        public DesktopTasksController$$ExternalSyntheticLambda15 runOnTransitEnd;
        public final IBinder token;
        public final int userId;

        public ActivateDesk(IBinder iBinder, int i, int i2, int i3, DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.enterReason = desktopModeEventLogger$Companion$EnterReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final DeskTransition copyWithToken(IBinder iBinder) {
            return new ActivateDesk(iBinder, this.userId, this.displayId, this.deskId, this.enterReason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActivateDesk)) {
                return false;
            }
            ActivateDesk activateDesk = (ActivateDesk) obj;
            return Intrinsics.areEqual(this.token, activateDesk.token) && this.userId == activateDesk.userId && this.displayId == activateDesk.displayId && this.deskId == activateDesk.deskId && this.enterReason == activateDesk.enterReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return this.enterReason.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            IBinder iBinder = this.token;
            StringBuilder sb = new StringBuilder("ActivateDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", displayId=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.displayId, ", deskId=", this.deskId, ", enterReason=");
            sb.append(this.enterReason);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActivateDeskWithTask implements DeskTransition {
        public final int deskId;
        public final int displayId;
        public final DesktopModeEventLogger$Companion$EnterReason enterReason;
        public final int enterTaskId;
        public DesktopTasksController$$ExternalSyntheticLambda15 runOnTransitEnd;
        public final IBinder token;
        public final int userId;

        public ActivateDeskWithTask(IBinder iBinder, int i, int i2, int i3, int i4, DesktopModeEventLogger$Companion$EnterReason desktopModeEventLogger$Companion$EnterReason) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.enterTaskId = i4;
            this.enterReason = desktopModeEventLogger$Companion$EnterReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final DeskTransition copyWithToken(IBinder iBinder) {
            return new ActivateDeskWithTask(iBinder, this.userId, this.displayId, this.deskId, this.enterTaskId, this.enterReason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActivateDeskWithTask)) {
                return false;
            }
            ActivateDeskWithTask activateDeskWithTask = (ActivateDeskWithTask) obj;
            return Intrinsics.areEqual(this.token, activateDeskWithTask.token) && this.userId == activateDeskWithTask.userId && this.displayId == activateDeskWithTask.displayId && this.deskId == activateDeskWithTask.deskId && this.enterTaskId == activateDeskWithTask.enterTaskId && this.enterReason == activateDeskWithTask.enterReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return this.enterReason.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.enterTaskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            IBinder iBinder = this.token;
            StringBuilder sb = new StringBuilder("ActivateDeskWithTask(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", displayId=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.displayId, ", deskId=", this.deskId, ", enterTaskId=");
            sb.append(this.enterTaskId);
            sb.append(", enterReason=");
            sb.append(this.enterReason);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AddTaskToDesk implements DeskTransition {
        public final int deskId;
        public final int displayId;
        public final boolean minimized;
        public final Rect taskBounds;
        public final int taskId;
        public final IBinder token;
        public final int userId;

        public AddTaskToDesk(IBinder iBinder, int i, int i2, int i3, int i4, Rect rect, boolean z) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.taskId = i4;
            this.taskBounds = rect;
            this.minimized = z;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final DeskTransition copyWithToken(IBinder iBinder) {
            return new AddTaskToDesk(iBinder, this.userId, this.displayId, this.deskId, this.taskId, this.taskBounds, this.minimized);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddTaskToDesk)) {
                return false;
            }
            AddTaskToDesk addTaskToDesk = (AddTaskToDesk) obj;
            return Intrinsics.areEqual(this.token, addTaskToDesk.token) && this.userId == addTaskToDesk.userId && this.displayId == addTaskToDesk.displayId && this.deskId == addTaskToDesk.deskId && this.taskId == addTaskToDesk.taskId && Intrinsics.areEqual(this.taskBounds, addTaskToDesk.taskBounds) && this.minimized == addTaskToDesk.minimized;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31), 31);
            Rect rect = this.taskBounds;
            return Boolean.hashCode(this.minimized) + ((iM + (rect == null ? 0 : rect.hashCode())) * 31);
        }

        public final String toString() {
            IBinder iBinder = this.token;
            Rect rect = this.taskBounds;
            StringBuilder sb = new StringBuilder("AddTaskToDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", displayId=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.displayId, ", deskId=", this.deskId, ", taskId=");
            sb.append(this.taskId);
            sb.append(", taskBounds=");
            sb.append(rect);
            sb.append(", minimized=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.minimized, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ChangeDeskDisplay implements DeskTransition {
        public final int deskId;
        public final int displayId;
        public final IBinder token;
        public final String uniqueDisplayId;
        public final int userId;

        public ChangeDeskDisplay(IBinder iBinder, int i, int i2, int i3, String str) {
            this.token = iBinder;
            this.userId = i;
            this.deskId = i2;
            this.displayId = i3;
            this.uniqueDisplayId = str;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final DeskTransition copyWithToken(IBinder iBinder) {
            return new ChangeDeskDisplay(iBinder, this.userId, this.deskId, this.displayId, this.uniqueDisplayId);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChangeDeskDisplay)) {
                return false;
            }
            ChangeDeskDisplay changeDeskDisplay = (ChangeDeskDisplay) obj;
            return Intrinsics.areEqual(this.token, changeDeskDisplay.token) && this.userId == changeDeskDisplay.userId && this.deskId == changeDeskDisplay.deskId && this.displayId == changeDeskDisplay.displayId && Intrinsics.areEqual(this.uniqueDisplayId, changeDeskDisplay.uniqueDisplayId);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31);
            String str = this.uniqueDisplayId;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            IBinder iBinder = this.token;
            StringBuilder sb = new StringBuilder("ChangeDeskDisplay(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", deskId=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.deskId, ", displayId=", this.displayId, ", uniqueDisplayId=");
            return MediaType$$ExternalSyntheticOutline0.m(sb, this.uniqueDisplayId, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeactivateDesk implements DeskTransition {
        public final int deskId;
        public final int displayId;
        public final DesktopModeEventLogger$Companion$ExitReason exitReason;
        public DesktopTasksController$$ExternalSyntheticLambda9 runOnTransitEnd;
        public final boolean switchingUser;
        public final IBinder token;
        public final int userId;

        public DeactivateDesk(IBinder iBinder, int i, int i2, int i3, boolean z, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
            this.token = iBinder;
            this.userId = i;
            this.deskId = i2;
            this.displayId = i3;
            this.switchingUser = z;
            this.exitReason = desktopModeEventLogger$Companion$ExitReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final DeskTransition copyWithToken(IBinder iBinder) {
            return new DeactivateDesk(iBinder, this.userId, this.deskId, this.displayId, this.switchingUser, this.exitReason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeactivateDesk)) {
                return false;
            }
            DeactivateDesk deactivateDesk = (DeactivateDesk) obj;
            return Intrinsics.areEqual(this.token, deactivateDesk.token) && this.userId == deactivateDesk.userId && this.deskId == deactivateDesk.deskId && this.displayId == deactivateDesk.displayId && this.switchingUser == deactivateDesk.switchingUser && this.exitReason == deactivateDesk.exitReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return this.exitReason.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31), 31, this.switchingUser);
        }

        public final String toString() {
            IBinder iBinder = this.token;
            StringBuilder sb = new StringBuilder("DeactivateDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", deskId=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.deskId, ", displayId=", this.displayId, ", switchingUser=");
            sb.append(this.switchingUser);
            sb.append(", exitReason=");
            sb.append(this.exitReason);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoveDisplay implements DeskTransition {
        public final int displayId;
        public final IBinder token;
        public final int userId;

        public RemoveDisplay(IBinder iBinder, int i, int i2) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final DeskTransition copyWithToken(IBinder iBinder) {
            return new RemoveDisplay(iBinder, this.userId, this.displayId);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoveDisplay)) {
                return false;
            }
            RemoveDisplay removeDisplay = (RemoveDisplay) obj;
            return Intrinsics.areEqual(this.token, removeDisplay.token) && this.userId == removeDisplay.userId && this.displayId == removeDisplay.displayId;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31);
        }

        public final String toString() {
            IBinder iBinder = this.token;
            StringBuilder sb = new StringBuilder("RemoveDisplay(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", displayId=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.displayId, ")");
        }
    }

    DeskTransition copyWithToken(IBinder iBinder);

    IBinder getToken();

    int getUserId();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoveDesk implements DeskTransition {
        public final int deskId;
        public final int displayId;
        public final DesktopModeEventLogger$Companion$ExitReason exitReason;
        public final DesktopDisplayEventHandler onDeskRemovedListener;
        public final Function0 runOnTransitEnd;
        public final Set tasks;
        public final IBinder token;
        public final int userId;

        public RemoveDesk(IBinder iBinder, int i, int i2, int i3, Set set, DesktopDisplayEventHandler desktopDisplayEventHandler, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.tasks = set;
            this.onDeskRemovedListener = desktopDisplayEventHandler;
            this.exitReason = desktopModeEventLogger$Companion$ExitReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final DeskTransition copyWithToken(IBinder iBinder) {
            return new RemoveDesk(iBinder, this.userId, this.displayId, this.deskId, this.tasks, this.onDeskRemovedListener, this.exitReason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoveDesk)) {
                return false;
            }
            RemoveDesk removeDesk = (RemoveDesk) obj;
            return Intrinsics.areEqual(this.token, removeDesk.token) && this.userId == removeDesk.userId && this.displayId == removeDesk.displayId && this.deskId == removeDesk.deskId && Intrinsics.areEqual(this.tasks, removeDesk.tasks) && Intrinsics.areEqual(this.onDeskRemovedListener, removeDesk.onDeskRemovedListener) && this.exitReason == removeDesk.exitReason;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            int iHashCode = (this.tasks.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31)) * 31;
            DesktopDisplayEventHandler desktopDisplayEventHandler = this.onDeskRemovedListener;
            return this.exitReason.hashCode() + ((iHashCode + (desktopDisplayEventHandler == null ? 0 : desktopDisplayEventHandler.hashCode())) * 31);
        }

        public final String toString() {
            IBinder iBinder = this.token;
            Set set = this.tasks;
            StringBuilder sb = new StringBuilder("RemoveDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(this.userId);
            sb.append(", displayId=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.displayId, ", deskId=", this.deskId, ", tasks=");
            sb.append(set);
            sb.append(", onDeskRemovedListener=");
            sb.append(this.onDeskRemovedListener);
            sb.append(", exitReason=");
            sb.append(this.exitReason);
            sb.append(")");
            return sb.toString();
        }

        public RemoveDesk(IBinder iBinder, int i, int i2, int i3, Set set, DesktopDisplayEventHandler desktopDisplayEventHandler, DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason, Function0 function0) {
            this(iBinder, i, i2, i3, set, desktopDisplayEventHandler, desktopModeEventLogger$Companion$ExitReason);
            this.runOnTransitEnd = function0;
        }
    }
}
