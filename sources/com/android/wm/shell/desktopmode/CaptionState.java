package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Rect;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CaptionState {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppHandle extends CaptionState {
        public final AppHandleIdentifier appHandleIdentifier;
        public final Rect globalAppHandleBounds;
        public final boolean isFocused;
        public final boolean isHandleMenuExpanded;
        public final ActivityManager.RunningTaskInfo runningTaskInfo;

        public AppHandle(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, AppHandleIdentifier appHandleIdentifier, boolean z2) {
            this.runningTaskInfo = runningTaskInfo;
            this.isHandleMenuExpanded = z;
            this.globalAppHandleBounds = rect;
            this.appHandleIdentifier = appHandleIdentifier;
            this.isFocused = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppHandle)) {
                return false;
            }
            AppHandle appHandle = (AppHandle) obj;
            return Intrinsics.areEqual(this.runningTaskInfo, appHandle.runningTaskInfo) && this.isHandleMenuExpanded == appHandle.isHandleMenuExpanded && Intrinsics.areEqual(this.globalAppHandleBounds, appHandle.globalAppHandleBounds) && Intrinsics.areEqual(this.appHandleIdentifier, appHandle.appHandleIdentifier) && this.isFocused == appHandle.isFocused;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isFocused) + ((this.appHandleIdentifier.hashCode() + ((this.globalAppHandleBounds.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(this.runningTaskInfo.hashCode() * 31, 31, this.isHandleMenuExpanded)) * 31)) * 31);
        }

        public final String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.runningTaskInfo;
            Rect rect = this.globalAppHandleBounds;
            StringBuilder sb = new StringBuilder("AppHandle(runningTaskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", isHandleMenuExpanded=");
            sb.append(this.isHandleMenuExpanded);
            sb.append(", globalAppHandleBounds=");
            sb.append(rect);
            sb.append(", appHandleIdentifier=");
            sb.append(this.appHandleIdentifier);
            sb.append(", isFocused=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.isFocused, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppHeader extends CaptionState {
        public final Rect globalAppChipBounds;
        public final boolean isFocused;
        public final boolean isHeaderMenuExpanded;
        public final ActivityManager.RunningTaskInfo runningTaskInfo;

        public AppHeader(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Rect rect, boolean z2) {
            this.runningTaskInfo = runningTaskInfo;
            this.isHeaderMenuExpanded = z;
            this.globalAppChipBounds = rect;
            this.isFocused = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppHeader)) {
                return false;
            }
            AppHeader appHeader = (AppHeader) obj;
            return Intrinsics.areEqual(this.runningTaskInfo, appHeader.runningTaskInfo) && this.isHeaderMenuExpanded == appHeader.isHeaderMenuExpanded && Intrinsics.areEqual(this.globalAppChipBounds, appHeader.globalAppChipBounds) && this.isFocused == appHeader.isFocused;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isFocused) + ((this.globalAppChipBounds.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(this.runningTaskInfo.hashCode() * 31, 31, this.isHeaderMenuExpanded)) * 31);
        }

        public final String toString() {
            return "AppHeader(runningTaskInfo=" + this.runningTaskInfo + ", isHeaderMenuExpanded=" + this.isHeaderMenuExpanded + ", globalAppChipBounds=" + this.globalAppChipBounds + ", isFocused=" + this.isFocused + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoCaption extends CaptionState {
        public final int taskId;

        public NoCaption(int i) {
            this.taskId = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NoCaption) && this.taskId == ((NoCaption) obj).taskId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.taskId, "NoCaption(taskId=", ")");
        }
    }
}
