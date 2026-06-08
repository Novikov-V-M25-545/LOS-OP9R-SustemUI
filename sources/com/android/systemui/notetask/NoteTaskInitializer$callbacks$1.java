package com.android.systemui.notetask;

import android.app.role.OnRoleHoldersChangedListener;
import android.content.Context;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.Build;
import android.os.IBinder;
import android.os.UserHandle;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskInitializer$callbacks$1 extends KeyguardUpdateMonitorCallback implements UserTracker.Callback, OnRoleHoldersChangedListener, InputManager.KeyGestureEventHandler {
    public /* synthetic */ NoteTaskInitializer this$0;

    public final void handleKeyGestureEvent(KeyGestureEvent keyGestureEvent, IBinder iBinder) {
        NoteTaskInitializer noteTaskInitializer = this.this$0;
        noteTaskInitializer.getClass();
        if (keyGestureEvent.getKeyGestureType() != 33) {
            return;
        }
        boolean z = Build.IS_DEBUGGABLE;
        String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskInitializer.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        if (z) {
            Log.println(3, simpleName, "handleKeyGestureEvent: Received OPEN_NOTES gesture event from keycodes: " + Arrays.toString(keyGestureEvent.getKeycodes()));
        }
        int i = 1;
        if (keyGestureEvent.getKeycodes().length == 1) {
            int i2 = 0;
            if (keyGestureEvent.getKeycodes()[0] == 311) {
                Executor executor = noteTaskInitializer.backgroundExecutor;
                NoteTaskInitializer$handleKeyGestureEvent$2 noteTaskInitializer$handleKeyGestureEvent$2 = new NoteTaskInitializer$handleKeyGestureEvent$2(i2);
                noteTaskInitializer$handleKeyGestureEvent$2.this$0 = noteTaskInitializer;
                VarHandle.storeStoreFence();
                executor.execute(noteTaskInitializer$handleKeyGestureEvent$2);
                return;
            }
        }
        Executor executor2 = noteTaskInitializer.backgroundExecutor;
        NoteTaskInitializer$handleKeyGestureEvent$2 noteTaskInitializer$handleKeyGestureEvent$22 = new NoteTaskInitializer$handleKeyGestureEvent$2(i);
        noteTaskInitializer$handleKeyGestureEvent$22.this$0 = noteTaskInitializer;
        VarHandle.storeStoreFence();
        executor2.execute(noteTaskInitializer$handleKeyGestureEvent$22);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onProfilesChanged(List list) {
        this.this$0.controller.updateNoteTaskForCurrentUserAndManagedProfiles();
    }

    public final void onRoleHoldersChanged(String str, UserHandle userHandle) {
        NoteTaskController noteTaskController = this.this$0.controller;
        noteTaskController.getClass();
        if (Intrinsics.areEqual(str, "android.app.role.NOTES")) {
            noteTaskController.updateNoteTaskAsUser(userHandle);
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        this.this$0.controller.updateNoteTaskForCurrentUserAndManagedProfiles();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        this.this$0.controller.updateNoteTaskForCurrentUserAndManagedProfiles();
    }
}
