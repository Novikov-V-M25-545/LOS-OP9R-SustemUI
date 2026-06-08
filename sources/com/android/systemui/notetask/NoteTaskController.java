package com.android.systemui.notetask;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.app.role.RoleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.content.pm.UserInfo;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import android.widget.Toast;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.notetask.shortcut.CreateNoteTaskShortcutActivity;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskController {
    public static final String TAG;
    public final ActivityManager activityManager;
    public final CoroutineScope applicationScope;
    public final CoroutineContext bgCoroutineContext;
    public final Context context;
    public final DevicePolicyManager devicePolicyManager;
    public final NoteTaskEventLogger eventLogger;
    public final AtomicReference infoReference = new AtomicReference();
    public final boolean isEnabled;
    public final KeyguardManager keyguardManager;
    public final NoteTaskBubblesController noteTaskBubblesController;
    public final NoteTaskInfoResolver resolver;
    public final RoleManager roleManager;
    public final SecureSettings secureSettings;
    public final ShortcutManager shortcutManager;
    public final UserManager userManager;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.notetask.NoteTaskController$launchUpdateNoteTaskAsUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = NoteTaskController.this.new AnonymousClass1(this.$user, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zIsUserUnlocked = NoteTaskController.this.userManager.isUserUnlocked(this.$user);
            Unit unit = Unit.INSTANCE;
            if (!zIsUserUnlocked) {
                UserHandle userHandle = this.$user;
                boolean z = Build.IS_DEBUGGABLE;
                String simpleName = Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                str = simpleName != null ? simpleName : "";
                if (z) {
                    Log.println(3, str, "updateNoteTaskAsUserInternal call but user locked: user=" + userHandle);
                }
                return unit;
            }
            String str2 = (String) CollectionsKt.firstOrNull(NoteTaskController.this.roleManager.getRoleHoldersAsUser("android.app.role.NOTES", this.$user));
            boolean z2 = (!NoteTaskController.this.isEnabled || str2 == null || str2.length() == 0) ? false : true;
            NoteTaskController noteTaskController = NoteTaskController.this;
            UserHandle userHandle2 = this.$user;
            if (noteTaskController.userManager.isUserUnlocked(userHandle2)) {
                ComponentName componentName = new ComponentName(noteTaskController.context, (Class<?>) CreateNoteTaskShortcutActivity.class);
                int i = z2 ? 1 : 2;
                noteTaskController.context.createContextAsUser(userHandle2, 0).getPackageManager().setComponentEnabledSetting(componentName, i, 1);
                boolean z3 = Build.IS_DEBUGGABLE;
                String simpleName2 = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
                str = simpleName2 != null ? simpleName2 : "";
                if (z3) {
                    Log.println(3, str, "setNoteTaskShortcutEnabled for user " + userHandle2 + "- completed: " + i);
                }
            } else {
                boolean z4 = Build.IS_DEBUGGABLE;
                String simpleName3 = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
                str = simpleName3 != null ? simpleName3 : "";
                if (z4) {
                    Log.println(3, str, "setNoteTaskShortcutEnabled call but user locked: user=" + userHandle2);
                }
            }
            if (!z2) {
                NoteTaskController.this.shortcutManager.disableShortcuts(Collections.singletonList("note_task_shortcut_id"));
                return unit;
            }
            NoteTaskController.this.shortcutManager.enableShortcuts(Collections.singletonList("note_task_shortcut_id"));
            NoteTaskController noteTaskController2 = NoteTaskController.this;
            NoteTaskController.this.shortcutManager.updateShortcuts(Collections.singletonList(NoteTaskRoleManagerExt.createNoteShortcutInfoAsUser(noteTaskController2.roleManager, noteTaskController2.context, this.$user)));
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.notetask.NoteTaskController$showNoteTaskAsUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07181 extends SuspendLambda implements Function2 {
        final /* synthetic */ NoteTaskEntryPoint $entryPoint;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07181(NoteTaskEntryPoint noteTaskEntryPoint, UserHandle userHandle, Continuation continuation) {
            super(2, continuation);
            this.$entryPoint = noteTaskEntryPoint;
            this.$user = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NoteTaskController.this.new C07181(this.$entryPoint, this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07181) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NoteTaskController noteTaskController = NoteTaskController.this;
                NoteTaskEntryPoint noteTaskEntryPoint = this.$entryPoint;
                UserHandle userHandle = this.$user;
                this.label = 1;
                if (NoteTaskController.access$awaitShowNoteTaskAsUser(noteTaskController, noteTaskEntryPoint, userHandle, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
    }

    public NoteTaskController(Context context, RoleManager roleManager, ShortcutManager shortcutManager, NoteTaskInfoResolver noteTaskInfoResolver, NoteTaskEventLogger noteTaskEventLogger, NoteTaskBubblesController noteTaskBubblesController, UserManager userManager, KeyguardManager keyguardManager, ActivityManager activityManager, boolean z, DevicePolicyManager devicePolicyManager, UserTracker userTracker, SecureSettings secureSettings, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.context = context;
        this.roleManager = roleManager;
        this.shortcutManager = shortcutManager;
        this.resolver = noteTaskInfoResolver;
        this.eventLogger = noteTaskEventLogger;
        this.noteTaskBubblesController = noteTaskBubblesController;
        this.userManager = userManager;
        this.keyguardManager = keyguardManager;
        this.activityManager = activityManager;
        this.isEnabled = z;
        this.devicePolicyManager = devicePolicyManager;
        this.userTracker = userTracker;
        this.secureSettings = secureSettings;
        this.applicationScope = coroutineScope;
        this.bgCoroutineContext = coroutineContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0248 A[Catch: ActivityNotFoundException -> 0x0159, TryCatch #1 {ActivityNotFoundException -> 0x0159, blocks: (B:60:0x0128, B:64:0x0138, B:67:0x0160, B:76:0x0180, B:78:0x0184, B:92:0x01e5, B:94:0x01e9, B:96:0x01ed, B:98:0x01fc, B:100:0x0206, B:101:0x020a, B:103:0x0210, B:107:0x0237, B:108:0x0248, B:112:0x0262, B:120:0x0294, B:121:0x0299, B:70:0x0169, B:73:0x016f), top: B:136:0x0128 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0283 A[Catch: ActivityNotFoundException -> 0x029a, TRY_LEAVE, TryCatch #0 {ActivityNotFoundException -> 0x029a, blocks: (B:85:0x01c0, B:89:0x01d0, B:114:0x0273, B:118:0x0283), top: B:134:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d0 A[Catch: ActivityNotFoundException -> 0x029a, TRY_LEAVE, TryCatch #0 {ActivityNotFoundException -> 0x029a, blocks: (B:85:0x01c0, B:89:0x01d0, B:114:0x0273, B:118:0x0283), top: B:134:0x01c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$awaitShowNoteTaskAsUser(com.android.systemui.notetask.NoteTaskController r20, com.android.systemui.notetask.NoteTaskEntryPoint r21, android.os.UserHandle r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notetask.NoteTaskController.access$awaitShowNoteTaskAsUser(com.android.systemui.notetask.NoteTaskController, com.android.systemui.notetask.NoteTaskEntryPoint, android.os.UserHandle, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final UserHandle getCurrentRunningUser$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        return Process.myUserHandle();
    }

    public final UserHandle getUserForHandlingNotesTaking(NoteTaskEntryPoint noteTaskEntryPoint) {
        Object next;
        UserHandle userHandle;
        UserTracker userTracker = this.userTracker;
        if (noteTaskEntryPoint == NoteTaskEntryPoint.TAIL_BUTTON) {
            int identifier = ((UserTrackerImpl) userTracker).getUserHandle().getIdentifier();
            return UserHandle.of(this.secureSettings.getIntForUser(identifier, "default_note_task_profile", identifier));
        }
        if (!this.devicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile() || noteTaskEntryPoint != NoteTaskEntryPoint.QUICK_AFFORDANCE) {
            return ((UserTrackerImpl) userTracker).getUserHandle();
        }
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        Iterator it = userTrackerImpl.getUserProfiles().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (this.userManager.isManagedProfile(((UserInfo) next).id)) {
                break;
            }
        }
        UserInfo userInfo = (UserInfo) next;
        return (userInfo == null || (userHandle = userInfo.getUserHandle()) == null) ? userTrackerImpl.getUserHandle() : userHandle;
    }

    public final void launchUpdateNoteTaskAsUser(UserHandle userHandle) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, TextUndoManager$$ExternalSyntheticOutline0.m(TAG, "#launchUpdateNoteTaskAsUser"), this.bgCoroutineContext, null, new AnonymousClass1(userHandle, null), 4);
    }

    public final void showNoDefaultNotesAppToast() {
        Toast.makeText(this.context, R.string.set_default_notes_app_toast_content, 0).show();
    }

    public final void showNoteTaskAsUser(NoteTaskEntryPoint noteTaskEntryPoint, UserHandle userHandle) {
        if (this.isEnabled) {
            CoroutineTracingKt.launchTraced$default(this.applicationScope, TextUndoManager$$ExternalSyntheticOutline0.m(TAG, "#showNoteTaskAsUser"), null, null, new C07181(noteTaskEntryPoint, userHandle, null), 6);
        }
    }

    public final void updateNoteTaskAsUser(UserHandle userHandle) {
        String str;
        if (!this.userManager.isUserUnlocked(userHandle)) {
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
            str = simpleName != null ? simpleName : "";
            if (z) {
                Log.println(3, str, "updateNoteTaskAsUser call but user locked: user=" + userHandle);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(userHandle, getCurrentRunningUser$frameworks__base__packages__SystemUI__android_common__SystemUI_core())) {
            launchUpdateNoteTaskAsUser(userHandle);
            return;
        }
        int i = NoteTaskControllerUpdateService.$r8$clinit;
        try {
            this.context.startServiceAsUser(new Intent(this.context, (Class<?>) NoteTaskControllerUpdateService.class), userHandle);
        } catch (SecurityException e) {
            boolean z2 = Build.IS_DEBUGGABLE;
            String simpleName2 = Reflection.getOrCreateKotlinClass(NoteTaskController.class).getSimpleName();
            str = simpleName2 != null ? simpleName2 : "";
            if (z2) {
                Log.printlns(0, 3, str, "Unable to start 'NoteTaskControllerUpdateService'.", e);
            }
        }
    }

    public final void updateNoteTaskForCurrentUserAndManagedProfiles() {
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) this.userTracker;
        updateNoteTaskAsUser(userTrackerImpl.getUserHandle());
        for (UserInfo userInfo : userTrackerImpl.getUserProfiles()) {
            if (this.userManager.isManagedProfile(userInfo.id)) {
                updateNoteTaskAsUser(userInfo.getUserHandle());
            }
        }
    }

    public static /* synthetic */ void getInfoReference$annotations() {
    }
}
