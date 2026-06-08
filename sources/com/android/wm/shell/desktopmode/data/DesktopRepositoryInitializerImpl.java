package com.android.wm.shell.desktopmode.data;

import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepositoryInitializerImpl {
    public StateFlowImpl _isInitialized;
    public DesktopRepositoryInitializer$DeskRecreationFactory deskRecreationFactory;
    public DesktopConfig desktopConfig;
    public DesktopState desktopState;
    public DisplayController displayController;
    public StateFlowImpl isInitialized;
    public CoroutineScope mainCoroutineScope;
    public DesktopPersistentRepository persistentRepository;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultDeskRecreationFactory implements DesktopRepositoryInitializer$DeskRecreationFactory {
        @Override // com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer$DeskRecreationFactory
        public final Object recreateDesk(int i, int i2, int i3, Continuation continuation) {
            return new Integer(i3);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $desktopSupportedOnDefaultDisplay;
        final /* synthetic */ DesktopUserRepositories $userRepositories;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DesktopUserRepositories desktopUserRepositories, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$userRepositories = desktopUserRepositories;
            this.$desktopSupportedOnDefaultDisplay = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopRepositoryInitializerImpl.this.new AnonymousClass1(this.$userRepositories, this.$desktopSupportedOnDefaultDisplay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x010d A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x011d A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0154  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0155 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x01a9 A[Catch: all -> 0x0045, LOOP:1: B:48:0x01a3->B:50:0x01a9, LOOP_END, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x01bf  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x01e2 A[Catch: all -> 0x0045, LOOP:2: B:55:0x01dc->B:57:0x01e2, LOOP_END, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:61:0x020f A[Catch: all -> 0x0045, LOOP:3: B:59:0x0209->B:61:0x020f, LOOP_END, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0248 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x027e A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:7:0x003a, B:69:0x0278, B:71:0x027e, B:35:0x0117, B:37:0x011d, B:40:0x0150, B:43:0x0155, B:47:0x0178, B:48:0x01a3, B:50:0x01a9, B:54:0x01c4, B:55:0x01dc, B:57:0x01e2, B:58:0x01f7, B:59:0x0209, B:61:0x020f, B:62:0x0226, B:63:0x0242, B:65:0x0248, B:68:0x0273, B:12:0x006e, B:15:0x0094, B:18:0x00b1, B:21:0x00cf, B:24:0x00da, B:30:0x00fc, B:34:0x010d, B:27:0x00e3), top: B:79:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x02ad A[DONT_GENERATE] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0154 -> B:35:0x0117). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0273 -> B:69:0x0278). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 732
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:23:0x00cb, B:30:0x00dd], limit reached: 35 */
    /* JADX WARN: Path cross not found for [B:30:0x00dd, B:23:0x00cb], limit reached: 35 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00c2 -> B:21:0x00c7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$getDesksToRestore(com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl r17, com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r18, int r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl.access$getDesksToRestore(com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl, com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$restoreDesktop(com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl r21, com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r22, com.android.wm.shell.desktopmode.data.persistence.Desktop r23, java.util.Map r24, boolean r25, int r26, com.android.wm.shell.desktopmode.data.DesktopRepository r27, boolean r28, kotlin.coroutines.jvm.internal.ContinuationImpl r29) {
        /*
            Method dump skipped, instruction units count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl.access$restoreDesktop(com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl, com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState, com.android.wm.shell.desktopmode.data.persistence.Desktop, java.util.Map, boolean, int, com.android.wm.shell.desktopmode.data.DesktopRepository, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopRepositoryInitializerImpl", objArr);
        ProtoLog.v(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void initialize(DesktopUserRepositories desktopUserRepositories) {
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(0);
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue() && (zIsDesktopModeSupportedOnDisplay || DesktopExperienceFlags.ENABLE_EXTERNAL_DISPLAY_PERSISTENCE_BUGFIX.isTrue())) {
            BuildersKt.launch$default(this.mainCoroutineScope, null, null, new AnonymousClass1(desktopUserRepositories, zIsDesktopModeSupportedOnDisplay, null), 3);
            return;
        }
        StateFlowImpl stateFlowImpl = this._isInitialized;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }
}
