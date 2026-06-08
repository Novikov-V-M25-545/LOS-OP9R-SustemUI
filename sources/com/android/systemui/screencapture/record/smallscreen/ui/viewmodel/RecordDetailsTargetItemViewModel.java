package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface RecordDetailsTargetItemViewModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EntireScreen implements RecordDetailsTargetItemViewModel {
        public boolean isSelectable;
        public int labelRes;
        public ScreenCaptureTarget.Fullscreen screenCaptureTarget;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EntireScreen) && this.screenCaptureTarget.equals(((EntireScreen) obj).screenCaptureTarget);
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final int getLabelRes() {
            return this.labelRes;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final ScreenCaptureTarget getScreenCaptureTarget() {
            return this.screenCaptureTarget;
        }

        public final int hashCode() {
            return Integer.hashCode(this.screenCaptureTarget.displayId);
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final boolean isSelectable() {
            return this.isSelectable;
        }

        public final String toString() {
            return "EntireScreen(screenCaptureTarget=" + this.screenCaptureTarget + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SingleApp implements RecordDetailsTargetItemViewModel {
        public final ScreenCaptureTarget.App screenCaptureTarget;
        public final ScreenCaptureRecentTask task;

        public SingleApp(ScreenCaptureRecentTask screenCaptureRecentTask) {
            this.task = screenCaptureRecentTask;
            this.screenCaptureTarget = new ScreenCaptureTarget.App(screenCaptureRecentTask.displayId, screenCaptureRecentTask.taskId);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SingleApp) && Intrinsics.areEqual(this.task, ((SingleApp) obj).task);
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final int getLabelRes() {
            return R.string.screen_record_single_app;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final ScreenCaptureTarget getScreenCaptureTarget() {
            return this.screenCaptureTarget;
        }

        public final int hashCode() {
            return this.task.hashCode();
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final boolean isSelectable() {
            return true;
        }

        public final String toString() {
            return "SingleApp(task=" + this.task + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SingleAppNoRecents implements RecordDetailsTargetItemViewModel {
        public static final SingleAppNoRecents INSTANCE = new SingleAppNoRecents();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SingleAppNoRecents);
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final int getLabelRes() {
            return R.string.screen_record_single_app_no_recents;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final ScreenCaptureTarget getScreenCaptureTarget() {
            return null;
        }

        public final int hashCode() {
            return -663235522;
        }

        @Override // com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel
        public final boolean isSelectable() {
            return false;
        }

        public final String toString() {
            return "SingleAppNoRecents";
        }
    }

    int getLabelRes();

    ScreenCaptureTarget getScreenCaptureTarget();

    boolean isSelectable();
}
