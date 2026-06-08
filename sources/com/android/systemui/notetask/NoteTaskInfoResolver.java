package com.android.systemui.notetask;

import android.app.role.RoleManager;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.notetask.NoteTaskLaunchMode;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskInfoResolver {
    public static final PackageManager.ApplicationInfoFlags EMPTY_APPLICATION_INFO_FLAGS;
    public static final String TAG;
    public PackageManager packageManager;
    public RoleManager roleManager;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskInfoResolver.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
        PackageManager.ApplicationInfoFlags applicationInfoFlagsOf = PackageManager.ApplicationInfoFlags.of(0L);
        applicationInfoFlagsOf.getClass();
        EMPTY_APPLICATION_INFO_FLAGS = applicationInfoFlagsOf;
    }

    public final NoteTaskInfo resolveInfo(NoteTaskEntryPoint noteTaskEntryPoint, boolean z, UserHandle userHandle) {
        int i;
        String str = (String) CollectionsKt.firstOrNull(this.roleManager.getRoleHoldersAsUser("android.app.role.NOTES", userHandle));
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            i = this.packageManager.getApplicationInfoAsUser(str, EMPTY_APPLICATION_INFO_FLAGS, userHandle).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Couldn't find notes app UID", e);
            i = 0;
        }
        NoteTaskInfo noteTaskInfo = new NoteTaskInfo();
        noteTaskInfo.packageName = str;
        noteTaskInfo.uid = i;
        noteTaskInfo.user = userHandle;
        noteTaskInfo.entryPoint = noteTaskEntryPoint;
        noteTaskInfo.isKeyguardLocked = z;
        noteTaskInfo.launchMode = (z || noteTaskEntryPoint == NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT_IN_MULTI_WINDOW_MODE) ? NoteTaskLaunchMode.Activity.INSTANCE : noteTaskEntryPoint == NoteTaskEntryPoint.QS_NOTES_TILE ? new NoteTaskLaunchMode.AppBubble(NoteTaskBubbleExpandBehavior.KEEP_IF_EXPANDED) : new NoteTaskLaunchMode.AppBubble(NoteTaskBubbleExpandBehavior.DEFAULT);
        VarHandle.storeStoreFence();
        return noteTaskInfo;
    }
}
