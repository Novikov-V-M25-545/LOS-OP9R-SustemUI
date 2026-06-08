package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.window.DesktopExperienceFlags;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopTasksController desktopTasksController = this.f$0;
        DesktopState desktopState = desktopTasksController.desktopState;
        int i = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        boolean z = true;
        if (DesktopExperienceFlags.MOVE_TO_NEXT_DISPLAY_SHORTCUT_WITH_PROJECTED_MODE.isTrue() && desktopState.isProjectedMode() && iIntValue == 0) {
            DesktopTasksController.logD$4("moveToNextDesktopDisplay: Moving to default display during projected mode.", new Object[0]);
        } else {
            if (desktopState.isDesktopModeSupportedOnDisplay(iIntValue)) {
                List focusedNonDesktopTasks = desktopTasksController.getFocusedNonDesktopTasks(iIntValue, i);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : focusedNonDesktopTasks) {
                    ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                    if (!DesktopWallpaperActivity.Companion.isWallpaperTask((ActivityManager.RunningTaskInfo) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    DesktopTasksController.logD$4(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(iIntValue, "moveToNextDesktopDisplay: Choose displayId=", " for the next display."), new Object[0]);
                } else {
                    DesktopTasksController.logD$4(BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(iIntValue, "moveToNextDesktopDisplay: Skip displayId=", " as it has focused non desktop tasks ", CollectionsKt.joinToString$default(arrayList, null, null, null, null, 63)), new Object[0]);
                }
            } else {
                DesktopTasksController.logD$4(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(iIntValue, "moveToNextDesktopDisplay: Skip displayId=", " as desktop mode is not supported."), new Object[0]);
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
