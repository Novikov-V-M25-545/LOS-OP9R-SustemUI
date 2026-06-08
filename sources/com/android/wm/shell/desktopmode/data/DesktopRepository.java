package com.android.wm.shell.desktopmode.data;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Slog;
import android.util.SparseArray;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.WindowContainerToken;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.util.SparseArrayKt;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.WorkSerializer;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.ExceptionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.FlatteningSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1;
import kotlin.sequences.TransformingSequence;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepository {
    public ArraySet activeTasksListeners;
    public SparseArray boundsBeforeFullImmersiveByTaskId;
    public SparseArray boundsBeforeMaximizeByTaskId;
    public SparseArray boundsBeforeMinimizeByTaskId;
    public ArrayMap deskChangeListeners;
    public DesktopConfig desktopConfig;
    public MultiDesktopData desktopData;
    public SparseArray desktopExclusionRegions;
    public Executor desktopGestureExclusionExecutor;
    public EdgeBackGestureHandler$$ExternalSyntheticLambda2 desktopGestureExclusionListener;
    public CoroutineScope mainCoroutineScope;
    public DesktopPersistentRepository persistentRepository;
    public WorkSerializer persistentUpdateQueue;
    public ArrayMap preservedDisplaysByUniqueId;
    public int userId;
    public ArrayMap visibleTasksListeners;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ActiveTasksListener {
        void onActiveTasksChanged(int i);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DeskChangeListener {
        void onActiveDeskChanged(int i, int i2, int i3);

        void onCanCreateDesksChanged(boolean z);

        void onDeskAdded(int i, int i2);

        void onDeskRemoved(int i, int i2);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PreservedTiledAppData {
        public Integer leftTiledTask;
        public Integer rightTiledTask;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PreservedTiledAppData)) {
                return false;
            }
            PreservedTiledAppData preservedTiledAppData = (PreservedTiledAppData) obj;
            return Intrinsics.areEqual(this.leftTiledTask, preservedTiledAppData.leftTiledTask) && Intrinsics.areEqual(this.rightTiledTask, preservedTiledAppData.rightTiledTask);
        }

        public final int hashCode() {
            Integer num = this.leftTiledTask;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.rightTiledTask;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public final String toString() {
            return "PreservedTiledAppData(leftTiledTask=" + this.leftTiledTask + ", rightTiledTask=" + this.rightTiledTask + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface VisibleTasksListener {
        void onTasksVisibilityChanged(int i, int i2);
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.DesktopRepository$updatePersistentRepositoryForDesk$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopRepository.access$updatePersistentRepositoryForDesk(DesktopRepository.this, null, this);
        }
    }

    public static final Region access$calculateDesktopExclusionRegion(DesktopRepository desktopRepository) {
        Region region = new Region();
        SparseArrayKt.AnonymousClass1 anonymousClass1ValueIterator = SparseArrayKt.valueIterator(desktopRepository.desktopExclusionRegions);
        while (anonymousClass1ValueIterator.hasNext()) {
            region.op((Region) anonymousClass1ValueIterator.next(), Region.Op.UNION);
        }
        return region;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.android.wm.shell.desktopmode.data.DesktopRepository, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [long] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$updatePersistentRepositoryForDesk(com.android.wm.shell.desktopmode.data.DesktopRepository r13, com.android.wm.shell.desktopmode.data.Desk r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            r13.getClass()
            boolean r0 = r15 instanceof com.android.wm.shell.desktopmode.data.DesktopRepository.AnonymousClass2
            if (r0 == 0) goto L17
            r0 = r15
            com.android.wm.shell.desktopmode.data.DesktopRepository$updatePersistentRepositoryForDesk$2 r0 = (com.android.wm.shell.desktopmode.data.DesktopRepository.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.label = r1
        L15:
            r10 = r0
            goto L1d
        L17:
            com.android.wm.shell.desktopmode.data.DesktopRepository$updatePersistentRepositoryForDesk$2 r0 = new com.android.wm.shell.desktopmode.data.DesktopRepository$updatePersistentRepositoryForDesk$2
            r0.<init>(r15)
            goto L15
        L1d:
            java.lang.Object r15 = r10.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L4c
            if (r1 != r2) goto L44
            boolean r13 = r10.Z$0
            long r1 = r10.J$0
            java.lang.Object r14 = r10.L$2
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r14 = r10.L$1
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r14 = r10.L$0
            com.android.wm.shell.desktopmode.data.Desk r14 = (com.android.wm.shell.desktopmode.data.Desk) r14
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L41
            goto La3
        L3d:
            r0 = move-exception
            r14 = r0
            goto Lab
        L41:
            r0 = move-exception
            r14 = r0
            goto L96
        L44:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L4c:
            kotlin.ResultKt.throwOnFailure(r15)
            r11 = 4096(0x1000, double:2.0237E-320)
            boolean r15 = android.os.Trace.isTagEnabled(r11)
            if (r15 == 0) goto L5c
            java.lang.String r1 = "DesktopRepository#updatePersistentRepositoryForDesk"
            android.os.Trace.traceBegin(r11, r1)
        L5c:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository r1 = r13.persistentRepository     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            int r13 = r13.userId     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            int r3 = r14.deskId     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            java.lang.String r4 = r14.uniqueDisplayId     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            android.util.ArraySet r5 = r14.visibleTasks     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            android.util.ArraySet r6 = r14.minimizedTasks     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            java.util.ArrayList r7 = r14.freeformTasksInZOrder     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            java.lang.Integer r8 = r14.leftTiledTaskId     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            java.lang.Integer r9 = r14.rightTiledTaskId     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r14 = 0
            r10.L$0 = r14     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r10.L$1 = r14     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r10.L$2 = r14     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r14 = 0
            r10.I$0 = r14     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r10.J$0 = r11     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r10.I$1 = r14     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r10.Z$0 = r15     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r10.I$2 = r14     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r10.label = r2     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            r2 = r13
            java.lang.Object r13 = r1.addOrUpdateDesktop(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8d java.lang.Exception -> L92
            if (r13 != r0) goto L8a
            return r0
        L8a:
            r13 = r15
            r1 = r11
            goto La3
        L8d:
            r0 = move-exception
            r14 = r0
            r13 = r15
            r1 = r11
            goto Lab
        L92:
            r0 = move-exception
            r14 = r0
            r13 = r15
            r1 = r11
        L96:
            java.lang.String r15 = "An exception occurred while updating the persistent repository \n%s"
            java.lang.StackTraceElement[] r14 = r14.getStackTrace()     // Catch: java.lang.Throwable -> L3d
            java.lang.Object[] r14 = new java.lang.Object[]{r14}     // Catch: java.lang.Throwable -> L3d
            logE(r15, r14)     // Catch: java.lang.Throwable -> L3d
        La3:
            if (r13 == 0) goto La8
            android.os.Trace.traceEnd(r1)
        La8:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Lab:
            if (r13 == 0) goto Lb0
            android.os.Trace.traceEnd(r1)
        Lb0:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepository.access$updatePersistentRepositoryForDesk(com.android.wm.shell.desktopmode.data.DesktopRepository, com.android.wm.shell.desktopmode.data.Desk, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopRepository", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopRepository", objArr);
        ProtoLog.e(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopRepository", objArr);
        ProtoLog.w(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void addClosingTask(int i, int i2, Integer num) {
        Desk activeDesk;
        MultiDesktopData multiDesktopData = this.desktopData;
        if ((num == null || (activeDesk = multiDesktopData.getDesk(num.intValue())) == null) && (activeDesk = multiDesktopData.getActiveDesk(i)) == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Expected active desk in display: ").toString());
        }
        int i3 = activeDesk.deskId;
        if (activeDesk.closingTasks.add(Integer.valueOf(i2))) {
            logD("Added closing task=%d displayId=%d deskId=%d", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3));
        } else {
            logW("Task with taskId=%d displayId=%d deskId=%d is already closing", Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(i3));
        }
    }

    public final void addDesk(int i, int i2, String str, boolean z) {
        boolean z2;
        int i3;
        int i4 = i;
        logD("addDesk for displayId=%d and deskId=%d", Integer.valueOf(i4), Integer.valueOf(i2));
        boolean zCanCreateDesks = canCreateDesks();
        MultiDesktopData multiDesktopData = this.desktopData;
        switch (multiDesktopData.$r8$classId) {
            case 0:
                z2 = zCanCreateDesks;
                DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) multiDesktopData.desktopDisplays).get(i4);
                if (desktopDisplay == null) {
                    desktopDisplay = new DesktopDisplay(i4);
                    ((SparseArray) multiDesktopData.desktopDisplays).set(i4, desktopDisplay);
                }
                Set set = desktopDisplay.orderedDesks;
                if (set == null || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (((Desk) it.next()).deskId == i2) {
                            throw new IllegalStateException(TextFieldBuffer$$ExternalSyntheticOutline0.m("Attempting to create desk#", i2, i4, " that already exists in display#").toString());
                        }
                    }
                }
                Set set2 = desktopDisplay.orderedDesks;
                Desk desk = new Desk(i2, i4, null, null, null, null, null, null, null, null, null, str, z, 2044);
                i3 = i2;
                i4 = i4;
                set2.add(desk);
                break;
            default:
                if (i4 != i2) {
                    throw new IllegalStateException("Display and desk ids must match");
                }
                DesktopRepository$SingleDesktopData$deskByDisplayId$1 desktopRepository$SingleDesktopData$deskByDisplayId$1 = (DesktopRepository$SingleDesktopData$deskByDisplayId$1) multiDesktopData.desktopDisplays;
                if (((Desk) desktopRepository$SingleDesktopData$deskByDisplayId$1.get(i4)) == null) {
                    z2 = zCanCreateDesks;
                    desktopRepository$SingleDesktopData$deskByDisplayId$1.set(i4, new Desk(i4, i, null, null, null, null, null, null, null, null, null, str, z, 2044));
                } else {
                    z2 = zCanCreateDesks;
                }
                i3 = i2;
                break;
                break;
        }
        if (z) {
            return;
        }
        boolean zCanCreateDesks2 = canCreateDesks();
        for (Map.Entry entry : this.deskChangeListeners.entrySet()) {
            DeskChangeListener deskChangeListener = (DeskChangeListener) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            DesktopRepository$addDesk$1$1 desktopRepository$addDesk$1$1 = new DesktopRepository$addDesk$1$1();
            desktopRepository$addDesk$1$1.$listener = deskChangeListener;
            desktopRepository$addDesk$1$1.$displayId = i4;
            desktopRepository$addDesk$1$1.$deskId = i3;
            desktopRepository$addDesk$1$1.$couldCreateDesk = z2;
            desktopRepository$addDesk$1$1.$canCreateDesk = zCanCreateDesks2;
            VarHandle.storeStoreFence();
            executor.execute(desktopRepository$addDesk$1$1);
        }
    }

    public final void addLeftTiledTaskToDesk(int i, int i2, int i3) {
        logD("addLeftTiledTaskToDesk for displayId=%d, taskId=%d, deskId=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Desk desk = this.desktopData.getDesk(i3);
        if (desk == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "Did not find desk: ").toString());
        }
        desk.leftTiledTaskId = Integer.valueOf(i2);
        if (desk.transientDesk || !DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            return;
        }
        if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        } else {
            updatePersistentRepositoryForDesk(i3);
        }
    }

    public final void addRightTiledTaskToDesk(int i, int i2, int i3) {
        logD("addRightTiledTaskToDesk for displayId=%d, taskId=%d, deskId=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Desk desk = this.desktopData.getDesk(i3);
        if (desk == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "Did not find desk: ").toString());
        }
        desk.rightTiledTaskId = Integer.valueOf(i2);
        if (desk.transientDesk || !DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            return;
        }
        if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        } else {
            updatePersistentRepositoryForDesk(i3);
        }
    }

    public final void addTask(Rect rect, int i, int i2, boolean z) {
        logD("addTask for displayId=%d, taskId=%d, isVisible=%b,taskBounds=%s", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), rect);
        Desk defaultDesk = this.desktopData.getDefaultDesk(i);
        if (defaultDesk == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Expected desk in display: ").toString());
        }
        addTaskToDesk(i, defaultDesk.deskId, i2, z, rect);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void addTaskToDesk(int i, int i2, int i3, boolean z, Rect rect) {
        MultiDesktopData multiDesktopData = this.desktopData;
        logD("addTaskToDesk for displayId=%d, deskId=%d, taskId=%d, isVisible=%b, taskBounds=%s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z), rect);
        if (i2 == i3) {
            Slog.e("DesktopRepository", SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "Adding desk to itself: deskId="), new Exception());
        }
        Desk desk = multiDesktopData.getDesk(i2);
        if (desk == null) {
            throw new IllegalStateException(("Could not find desk: " + i2).toString());
        }
        Rect rect2 = new Rect();
        DesktopRepository$$ExternalSyntheticLambda3 desktopRepository$$ExternalSyntheticLambda3 = new DesktopRepository$$ExternalSyntheticLambda3(1);
        desktopRepository$$ExternalSyntheticLambda3.f$0 = i3;
        desktopRepository$$ExternalSyntheticLambda3.f$1 = rect2;
        VarHandle.storeStoreFence();
        multiDesktopData.forAllDesks(desktopRepository$$ExternalSyntheticLambda3);
        desk.freeformTasksInZOrder.add(0, Integer.valueOf(i3));
        if (!rect2.isEmpty()) {
            desk.boundsByTaskId.put(Integer.valueOf(i3), rect2);
        }
        if (!desk.transientDesk && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            updatePersistentRepository(i);
        }
        Desk desk2 = multiDesktopData.getDesk(i2);
        if (desk2 == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "Did not find desk: ").toString());
        }
        removeActiveTask(i3, Integer.valueOf(i2));
        if (!desk2.activeTasks.add(Integer.valueOf(i3))) {
            logD("Active task=%d already added, displayId=%d, deskId=%d", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2));
        } else if (!desk2.transientDesk) {
            updateActiveTasksListeners(i);
        }
        updateTaskInDesk(i, i2, i3, z, rect);
    }

    public final void addVisibleTasksListener(VisibleTasksListener visibleTasksListener, Executor executor) {
        this.visibleTasksListeners.put(visibleTasksListener, executor);
        Sequence sequenceDesksSequence = this.desktopData.desksSequence();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceDesksSequence) {
            Integer numValueOf = Integer.valueOf(((Desk) obj).displayId);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int visibleTaskCount = getVisibleTaskCount(iIntValue);
            DesktopRepository$addVisibleTasksListener$2$1 desktopRepository$addVisibleTasksListener$2$1 = new DesktopRepository$addVisibleTasksListener$2$1(0);
            desktopRepository$addVisibleTasksListener$2$1.$visibleTasksListener = visibleTasksListener;
            desktopRepository$addVisibleTasksListener$2$1.$displayId = iIntValue;
            desktopRepository$addVisibleTasksListener$2$1.$visibleTaskCount = visibleTaskCount;
            VarHandle.storeStoreFence();
            executor.execute(desktopRepository$addVisibleTasksListener$2$1);
        }
    }

    public final boolean canCreateDesks() {
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            return false;
        }
        int i = ((DesktopConfigImpl) this.desktopConfig).maxDeskLimit;
        return i == 0 || i > this.desktopData.getNumberOfDesks();
    }

    public final void clearTopTransparentFullscreenTaskData(int i) {
        TopTransparentFullscreenTaskData topTransparentFullscreenTaskData;
        MultiDesktopData multiDesktopData = this.desktopData;
        Desk desk = multiDesktopData.getDesk(i);
        logD("Top transparent fullscreen task cleared for desk: taskId=%d, deskId=%d", (desk == null || (topTransparentFullscreenTaskData = desk.topTransparentFullscreenTaskData) == null) ? null : Integer.valueOf(topTransparentFullscreenTaskData.taskId), Integer.valueOf(i));
        Desk desk2 = multiDesktopData.getDesk(i);
        if (desk2 != null) {
            desk2.topTransparentFullscreenTaskData = null;
        }
    }

    public final Integer getActiveDeskId(int i) {
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        if (activeDesk != null) {
            return Integer.valueOf(activeDesk.deskId);
        }
        return null;
    }

    public final Set getActiveTaskIdsInDesk(int i) {
        ArraySet arraySet;
        Set set;
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null && (arraySet = desk.activeTasks) != null && (set = CollectionsKt.toSet(arraySet)) != null) {
            return set;
        }
        logW("getTasksInDesk: could not find desk: deskId=%d", Integer.valueOf(i));
        return EmptySet.INSTANCE;
    }

    public final Set getAllDeskIds() {
        return SequencesKt.toSet(new TransformingSequence(this.desktopData.desksSequence(), new DesktopRepository$$ExternalSyntheticLambda1(0)));
    }

    public final List getAllDesks() {
        return SequencesKt.toList(this.desktopData.desksSequence());
    }

    public final Integer getDefaultDeskId(int i) {
        Desk defaultDesk = this.desktopData.getDefaultDesk(i);
        if (defaultDesk != null) {
            return Integer.valueOf(defaultDesk.deskId);
        }
        return null;
    }

    public final Integer getDeskIdForTask(int i) {
        Object next;
        Iterator it = this.desktopData.desksSequence().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Desk) next).activeTasks.contains(Integer.valueOf(i))) {
                break;
            }
        }
        Desk desk = (Desk) next;
        if (desk != null) {
            return Integer.valueOf(desk.deskId);
        }
        return null;
    }

    public final Set getDeskIds(int i) {
        return SequencesKt.toSet(new TransformingSequence(this.desktopData.desksSequence(i), new DesktopRepository$$ExternalSyntheticLambda1(2)));
    }

    public final Integer getDeskPosition(int i) {
        MultiDesktopData multiDesktopData = this.desktopData;
        Iterator it = multiDesktopData.getOrderedDesks(multiDesktopData.getDisplayForDesk(i)).iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((Desk) it.next()).deskId == i) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        return Integer.valueOf(i2);
    }

    public final Integer getDisplayIdForTask(int i) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        MultiDesktopData multiDesktopData = this.desktopData;
        DesktopRepository$$ExternalSyntheticLambda3 desktopRepository$$ExternalSyntheticLambda3 = new DesktopRepository$$ExternalSyntheticLambda3(0);
        desktopRepository$$ExternalSyntheticLambda3.f$0 = i;
        desktopRepository$$ExternalSyntheticLambda3.f$1 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        multiDesktopData.forAllDesks(desktopRepository$$ExternalSyntheticLambda3);
        if (ref$ObjectRef.element == null) {
            logW("No display id found for task: taskId=%d", Integer.valueOf(i));
        }
        return (Integer) ref$ObjectRef.element;
    }

    public final List getExpandedTasksIdsInDeskOrdered(int i) {
        ArrayList freeformTasksIdsInDeskInZOrder = getFreeformTasksIdsInDeskInZOrder(i);
        ArrayList arrayList = new ArrayList();
        int size = freeformTasksIdsInDeskInZOrder.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = freeformTasksIdsInDeskInZOrder.get(i2);
            i2++;
            if (!isMinimizedTask(((Number) obj).intValue())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List getExpandedTasksOrdered(int i) {
        ArrayList freeformTasksInZOrder = getFreeformTasksInZOrder(i);
        ArrayList arrayList = new ArrayList();
        int size = freeformTasksInZOrder.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = freeformTasksInZOrder.get(i2);
            i2++;
            if (!isMinimizedTask(((Number) obj).intValue())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList getFreeformTasksIdsInDeskInZOrder(int i) {
        Collection collection;
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || (collection = desk.freeformTasksInZOrder) == null) {
            collection = EmptyList.INSTANCE;
        }
        return new ArrayList(collection);
    }

    public final ArrayList getFreeformTasksInZOrder(int i) {
        Collection collection;
        Desk defaultDesk = this.desktopData.getDefaultDesk(i);
        if (defaultDesk == null || (collection = defaultDesk.freeformTasksInZOrder) == null) {
            collection = EmptyList.INSTANCE;
        }
        return new ArrayList(collection);
    }

    public final Integer getLeftTiledTask(int i) {
        logD("getLeftTiledTask for deskId=%d", Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null) {
            return desk.leftTiledTaskId;
        }
        return null;
    }

    public final ArraySet getMinimizedTaskIdsInDesk(int i) {
        Desk desk = this.desktopData.getDesk(i);
        return new ArraySet(desk != null ? desk.minimizedTasks : null);
    }

    public final List getPreservedDeskIds(DesktopDisplay desktopDisplay) {
        Set set = desktopDisplay.orderedDesks;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Desk) it.next()).deskId));
        }
        return arrayList;
    }

    public final Integer getRightTiledTask(int i) {
        logD("getRightTiledTask for deskId=%d", Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null) {
            return desk.rightTiledTaskId;
        }
        return null;
    }

    @Deprecated
    public final int getVisibleTaskCount(int i) {
        ArraySet arraySet;
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        int size = (activeDesk == null || (arraySet = activeDesk.visibleTasks) == null) ? 0 : arraySet.size();
        logD(SubMenuBuilder$$ExternalSyntheticOutline0.m(size, "getVisibleTaskCount="), new Object[0]);
        return size;
    }

    public final boolean isActiveTask(int i) {
        Iterator it = this.desktopData.desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).activeTasks.contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isAnyDeskActive(int r5) {
        /*
            r4 = this;
            com.android.wm.shell.desktopmode.data.DesktopRepository$MultiDesktopData r4 = r4.desktopData
            android.window.DesktopExperienceFlags r0 = android.window.DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND
            boolean r0 = r0.isTrue()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L6b
            com.android.wm.shell.desktopmode.data.Desk r0 = r4.getDefaultDesk(r5)
            if (r0 != 0) goto L1e
            java.lang.String r4 = "Could not find default desk for display: "
            java.lang.String r4 = androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0.m(r5, r4)
            java.lang.Object[] r5 = new java.lang.Object[r2]
            logE(r4, r5)
            return r2
        L1e:
            android.util.ArraySet r5 = r0.visibleTasks
            boolean r5 = r5.isEmpty()
            r3 = r5 ^ 1
            int r0 = r0.deskId
            com.android.wm.shell.desktopmode.data.Desk r4 = r4.getDesk(r0)
            if (r4 == 0) goto L31
            com.android.wm.shell.desktopmode.data.TopTransparentFullscreenTaskData r4 = r4.topTransparentFullscreenTaskData
            goto L32
        L31:
            r4 = 0
        L32:
            if (r4 == 0) goto L36
            r4 = r1
            goto L37
        L36:
            r4 = r2
        L37:
            android.window.DesktopModeFlags r0 = android.window.DesktopModeFlags.INCLUDE_TOP_TRANSPARENT_FULLSCREEN_TASK_IN_DESKTOP_HEURISTIC
            boolean r0 = r0.isTrue()
            if (r0 == 0) goto L5d
            android.window.DesktopModeFlags r0 = android.window.DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MODALS_POLICY
            boolean r0 = r0.isTrue()
            if (r0 == 0) goto L5d
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3}
            java.lang.String r3 = "isAnyDeskActive: hasVisibleTasks=%s hasTopTransparentFullscreenTask=%s"
            logD(r3, r0)
            if (r5 == 0) goto L71
            if (r4 == 0) goto L72
            goto L71
        L5d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "isAnyDeskActive: hasVisibleTasks=%s"
            logD(r5, r4)
            return r3
        L6b:
            com.android.wm.shell.desktopmode.data.Desk r4 = r4.getActiveDesk(r5)
            if (r4 == 0) goto L72
        L71:
            return r1
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.DesktopRepository.isAnyDeskActive(int):boolean");
    }

    public final boolean isClosingTask(int i) {
        Iterator it = this.desktopData.desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).closingTasks.contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isDeskActive(int i) {
        Set allActiveDesks = this.desktopData.getAllActiveDesks();
        if ((allActiveDesks instanceof Collection) && allActiveDesks.isEmpty()) {
            return false;
        }
        Iterator it = allActiveDesks.iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).deskId == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean isMinimizedTask(int i) {
        Iterator it = this.desktopData.desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).minimizedTasks.contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isOnlyTaskInDesk(int i, int i2) {
        Integer num;
        Desk desk = this.desktopData.getDesk(i2);
        return desk != null && desk.activeTasks.size() == 1 && (num = (Integer) CollectionsKt.single(desk.activeTasks)) != null && num.intValue() == i;
    }

    public final boolean isOnlyVisibleNonClosingTask(int i, int i2) {
        Set allActiveDesks;
        MultiDesktopData multiDesktopData = this.desktopData;
        if (i2 != -1) {
            Desk activeDesk = multiDesktopData.getActiveDesk(i2);
            allActiveDesks = activeDesk != null ? Collections.singleton(activeDesk) : EmptySet.INSTANCE;
        } else {
            allActiveDesks = multiDesktopData.getAllActiveDesks();
        }
        Set set = allActiveDesks;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (isOnlyVisibleNonClosingTaskInDesk(i, ((Desk) it.next()).deskId)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isOnlyVisibleNonClosingTaskInDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk != null) {
            Set setSubtract = CollectionsKt.subtract(CollectionsKt.subtract(desk.visibleTasks, desk.closingTasks), desk.minimizedTasks);
            Object obj = null;
            if (setSubtract instanceof List) {
                List list = (List) setSubtract;
                if (list.size() == 1) {
                    obj = list.get(0);
                }
            } else {
                Iterator it = setSubtract.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (!it.hasNext()) {
                        obj = next;
                    }
                }
            }
            Integer num = (Integer) obj;
            if (num != null && num.intValue() == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean isTaskInFullImmersiveState(int i) {
        Iterator it = this.desktopData.desksSequence().iterator();
        while (it.hasNext()) {
            Integer num = ((Desk) it.next()).fullImmersiveTaskId;
            if (num != null && i == num.intValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isVisibleTask(int i) {
        Iterator it = this.desktopData.desksSequence().iterator();
        while (it.hasNext()) {
            if (((Desk) it.next()).visibleTasks.contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isVisibleTaskInDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null) {
            return false;
        }
        return desk.visibleTasks.contains(Integer.valueOf(i));
    }

    public final void minimizeTask(int i, int i2) {
        if (i == -1) {
            Integer displayIdForTask = getDisplayIdForTask(i2);
            if (displayIdForTask != null) {
                minimizeTask(displayIdForTask.intValue(), i2);
                return;
            } else {
                logW("Minimize task: No display id found for task: taskId=%d", Integer.valueOf(i2));
                return;
            }
        }
        Desk activeDesk = this.desktopData.getActiveDesk(i);
        Integer numValueOf = activeDesk != null ? Integer.valueOf(activeDesk.deskId) : null;
        if (numValueOf == null) {
            logD("Minimize task: No active desk found for task: taskId=%d", Integer.valueOf(i2));
        } else {
            minimizeTaskInDesk(i, numValueOf.intValue(), i2);
        }
    }

    public final void minimizeTaskInDesk(int i, int i2, int i3) {
        ArraySet arraySet;
        logD("MinimizeTaskInDesk: displayId=%d deskId=%d, task=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Desk desk = this.desktopData.getDesk(i2);
        if (desk == null || (arraySet = desk.minimizedTasks) == null) {
            logD("Minimize task: No active desk found for task: taskId=%d", Integer.valueOf(i3));
        } else {
            arraySet.add(Integer.valueOf(i3));
        }
        updateTaskInDesk(i, i2, i3, false, null);
        if ((desk == null || !desk.transientDesk) && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
            if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
                updatePersistentRepository(i);
            } else {
                updatePersistentRepositoryForDesk(i2);
            }
        }
    }

    public final void notifyVisibleTaskListeners(int i, int i2) {
        for (Map.Entry entry : this.visibleTasksListeners.entrySet()) {
            VisibleTasksListener visibleTasksListener = (VisibleTasksListener) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            DesktopRepository$addVisibleTasksListener$2$1 desktopRepository$addVisibleTasksListener$2$1 = new DesktopRepository$addVisibleTasksListener$2$1(1);
            desktopRepository$addVisibleTasksListener$2$1.$visibleTasksListener = visibleTasksListener;
            desktopRepository$addVisibleTasksListener$2$1.$displayId = i;
            desktopRepository$addVisibleTasksListener$2$1.$visibleTaskCount = i2;
            VarHandle.storeStoreFence();
            executor.execute(desktopRepository$addVisibleTasksListener$2$1);
        }
    }

    public final void removeActiveTask(int i, Integer num) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Sequence sequenceDesksSequence = this.desktopData.desksSequence();
        DesktopRepository$$ExternalSyntheticLambda0 desktopRepository$$ExternalSyntheticLambda0 = new DesktopRepository$$ExternalSyntheticLambda0();
        desktopRepository$$ExternalSyntheticLambda0.f$0 = num;
        VarHandle.storeStoreFence();
        Iterator it = SequencesKt.filter(sequenceDesksSequence, desktopRepository$$ExternalSyntheticLambda0).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                break;
            }
            Desk desk = (Desk) anonymousClass1.next();
            if (removeActiveTaskFromDesk(desk.deskId, i, false)) {
                logD("Removed active task=%d displayId=%d deskId=%d", Integer.valueOf(i), Integer.valueOf(desk.displayId), Integer.valueOf(desk.deskId));
                if (!desk.transientDesk) {
                    linkedHashSet.add(Integer.valueOf(desk.displayId));
                }
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            updateActiveTasksListeners(((Number) it2.next()).intValue());
        }
    }

    public final boolean removeActiveTaskFromDesk(int i, int i2, boolean z) {
        logD("removeActiveTaskFromDesk for deskId=%d, taskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || !desk.activeTasks.remove(Integer.valueOf(i2))) {
            return false;
        }
        logD("Removed active task=%d from deskId=%d", Integer.valueOf(i2), Integer.valueOf(desk.deskId));
        if (!z) {
            return true;
        }
        updateActiveTasksListeners(desk.displayId);
        return true;
    }

    public final void removeClosingTask(int i) {
        MultiDesktopData multiDesktopData = this.desktopData;
        DesktopRepository$$ExternalSyntheticLambda2 desktopRepository$$ExternalSyntheticLambda2 = new DesktopRepository$$ExternalSyntheticLambda2(1);
        desktopRepository$$ExternalSyntheticLambda2.f$1 = i;
        desktopRepository$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        int i2 = 0;
        switch (multiDesktopData.$r8$classId) {
            case 0:
                SparseArray sparseArray = (SparseArray) multiDesktopData.desktopDisplays;
                int size = sparseArray.size();
                while (i2 < size) {
                    sparseArray.keyAt(i2);
                    Iterator it = ((DesktopDisplay) sparseArray.valueAt(i2)).orderedDesks.iterator();
                    while (it.hasNext()) {
                        desktopRepository$$ExternalSyntheticLambda2.invoke((Desk) it.next());
                    }
                    i2++;
                }
                break;
            default:
                DesktopRepository$SingleDesktopData$deskByDisplayId$1 desktopRepository$SingleDesktopData$deskByDisplayId$1 = (DesktopRepository$SingleDesktopData$deskByDisplayId$1) multiDesktopData.desktopDisplays;
                int size2 = desktopRepository$SingleDesktopData$deskByDisplayId$1.size();
                while (i2 < size2) {
                    desktopRepository$SingleDesktopData$deskByDisplayId$1.keyAt(i2);
                    desktopRepository$$ExternalSyntheticLambda2.invoke((Desk) desktopRepository$SingleDesktopData$deskByDisplayId$1.valueAt(i2));
                    i2++;
                }
                break;
        }
    }

    public final Set removeDesk(int i, boolean z) {
        logD("removeDesk %d", Integer.valueOf(i));
        boolean zCanCreateDesks = canCreateDesks();
        MultiDesktopData multiDesktopData = this.desktopData;
        Desk desk = multiDesktopData.getDesk(i);
        if (desk == null) {
            EmptySet emptySet = EmptySet.INSTANCE;
            logW("Could not find desk to remove: deskId=%d", Integer.valueOf(i));
            return emptySet;
        }
        int i2 = desk.deskId;
        Desk activeDesk = multiDesktopData.getActiveDesk(desk.displayId);
        boolean z2 = activeDesk != null && activeDesk.deskId == i2;
        ArraySet arraySet = new ArraySet(desk.activeTasks);
        switch (multiDesktopData.$r8$classId) {
            case 0:
                multiDesktopData.setDeskInactive(i2);
                SparseArray sparseArray = (SparseArray) multiDesktopData.desktopDisplays;
                int size = sparseArray.size();
                for (int i3 = 0; i3 < size; i3++) {
                    sparseArray.keyAt(i3);
                    Set set = ((DesktopDisplay) sparseArray.valueAt(i3)).orderedDesks;
                    DesktopRepository$MultiDesktopData$remove$1$1 desktopRepository$MultiDesktopData$remove$1$1 = new DesktopRepository$MultiDesktopData$remove$1$1();
                    desktopRepository$MultiDesktopData$remove$1$1.$deskId = i2;
                    VarHandle.storeStoreFence();
                    set.removeIf(desktopRepository$MultiDesktopData$remove$1$1);
                }
                break;
            default:
                Desk desk2 = (Desk) ((DesktopRepository$SingleDesktopData$deskByDisplayId$1) multiDesktopData.desktopDisplays).get(i2);
                if (desk2 != null) {
                    desk2.activeTasks.clear();
                    desk2.visibleTasks.clear();
                    desk2.minimizedTasks.clear();
                    desk2.closingTasks.clear();
                    desk2.freeformTasksInZOrder.clear();
                    desk2.fullImmersiveTaskId = null;
                    desk2.topTransparentFullscreenTaskData = null;
                    desk2.leftTiledTaskId = null;
                    desk2.rightTiledTaskId = null;
                    desk2.boundsByTaskId.clear();
                }
                break;
        }
        if (!desk.transientDesk) {
            boolean zCanCreateDesks2 = canCreateDesks();
            int i4 = desk.displayId;
            notifyVisibleTaskListeners(i4, getVisibleTaskCount(i4));
            for (Map.Entry entry : this.deskChangeListeners.entrySet()) {
                DeskChangeListener deskChangeListener = (DeskChangeListener) entry.getKey();
                Executor executor = (Executor) entry.getValue();
                DesktopRepository$removeDesk$1$1 desktopRepository$removeDesk$1$1 = new DesktopRepository$removeDesk$1$1();
                desktopRepository$removeDesk$1$1.$wasActive = z2;
                desktopRepository$removeDesk$1$1.$listener = deskChangeListener;
                desktopRepository$removeDesk$1$1.$desk = desk;
                desktopRepository$removeDesk$1$1.$checkCanCreateDesksChanged = z;
                desktopRepository$removeDesk$1$1.$couldCreateDesks = zCanCreateDesks;
                desktopRepository$removeDesk$1$1.$canCreateDesks = zCanCreateDesks2;
                VarHandle.storeStoreFence();
                executor.execute(desktopRepository$removeDesk$1$1);
            }
            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue() && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
                    updatePersistentRepository(desk.displayId);
                    return arraySet;
                }
                boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled) {
                    Trace.traceBegin(4096L, "DesktopRepository#removeDeskFromPersistentRepository");
                }
                try {
                    BuildersKt.launch$default(this.mainCoroutineScope, null, null, new DesktopRepository$removeDeskFromPersistentRepository$1$1(this, desk, null), 3);
                    if (zIsTagEnabled) {
                        return arraySet;
                    }
                } finally {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                }
            }
        }
        return arraySet;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void removeTask(int i) {
        logD("Removes freeform task: taskId=%d", Integer.valueOf(i));
        Integer displayIdForTask = getDisplayIdForTask(i);
        if (displayIdForTask != null) {
            int iIntValue = displayIdForTask.intValue();
            logD("Removes freeform task: taskId=%d, displayId=%d", Integer.valueOf(i), Integer.valueOf(iIntValue));
            MultiDesktopData multiDesktopData = this.desktopData;
            DesktopRepository$$ExternalSyntheticLambda2 desktopRepository$$ExternalSyntheticLambda2 = new DesktopRepository$$ExternalSyntheticLambda2(0);
            desktopRepository$$ExternalSyntheticLambda2.f$0 = this;
            desktopRepository$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            multiDesktopData.forAllDesks(iIntValue, desktopRepository$$ExternalSyntheticLambda2);
        }
    }

    public final void removeVisibleTaskFromDesk(int i, int i2) {
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null && desk.visibleTasks.remove(Integer.valueOf(i2))) {
            notifyVisibleTaskListeners(desk.displayId, desk.visibleTasks.size());
        }
    }

    public final void setActiveDesk(int i, int i2) {
        logD("setActiveDesk for displayId=%d and deskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        MultiDesktopData multiDesktopData = this.desktopData;
        Desk activeDesk = multiDesktopData.getActiveDesk(i);
        int i3 = activeDesk != null ? activeDesk.deskId : -1;
        if (i2 == -1 || i2 == i3) {
            return;
        }
        switch (multiDesktopData.$r8$classId) {
            case 0:
                DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) multiDesktopData.desktopDisplays).get(i);
                if (desktopDisplay == null) {
                    throw new IllegalStateException(("Expected display#" + i + " to exist").toString());
                }
                Object obj = null;
                boolean z = false;
                for (Object obj2 : desktopDisplay.orderedDesks) {
                    if (((Desk) obj2).deskId == i2) {
                        if (z) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z = true;
                        obj = obj2;
                    }
                }
                if (!z) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                desktopDisplay.activeDeskId = Integer.valueOf(((Desk) obj).deskId);
                break;
                break;
        }
        Desk desk = multiDesktopData.getDesk(i2);
        if (desk == null || !desk.transientDesk) {
            for (Map.Entry entry : this.deskChangeListeners.entrySet()) {
                DeskChangeListener deskChangeListener = (DeskChangeListener) entry.getKey();
                Executor executor = (Executor) entry.getValue();
                DesktopRepository$setActiveDesk$1$1 desktopRepository$setActiveDesk$1$1 = new DesktopRepository$setActiveDesk$1$1();
                desktopRepository$setActiveDesk$1$1.$listener = deskChangeListener;
                desktopRepository$setActiveDesk$1$1.$displayId = i;
                desktopRepository$setActiveDesk$1$1.$deskId = i2;
                desktopRepository$setActiveDesk$1$1.$oldActiveDeskId = i3;
                VarHandle.storeStoreFence();
                executor.execute(desktopRepository$setActiveDesk$1$1);
            }
        }
    }

    public final void setDeskInactive(int i) {
        MultiDesktopData multiDesktopData = this.desktopData;
        int displayForDesk = multiDesktopData.getDisplayForDesk(i);
        Desk activeDesk = multiDesktopData.getActiveDesk(displayForDesk);
        int i2 = activeDesk != null ? activeDesk.deskId : -1;
        if (i2 == -1 || i2 != i) {
            return;
        }
        multiDesktopData.setDeskInactive(i);
        for (Map.Entry entry : this.deskChangeListeners.entrySet()) {
            DeskChangeListener deskChangeListener = (DeskChangeListener) entry.getKey();
            Executor executor = (Executor) entry.getValue();
            DesktopRepository$setDeskInactive$1$1 desktopRepository$setDeskInactive$1$1 = new DesktopRepository$setDeskInactive$1$1(0);
            desktopRepository$setDeskInactive$1$1.$listener = deskChangeListener;
            desktopRepository$setDeskInactive$1$1.$displayId = displayForDesk;
            desktopRepository$setDeskInactive$1$1.$deskId = i;
            VarHandle.storeStoreFence();
            executor.execute(desktopRepository$setDeskInactive$1$1);
        }
    }

    public final void setTaskInFullImmersiveStateInDesk(int i, int i2, boolean z) {
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null) {
            return;
        }
        if (z) {
            desk.fullImmersiveTaskId = Integer.valueOf(i2);
            return;
        }
        Integer num = desk.fullImmersiveTaskId;
        if (num != null && num.intValue() == i2) {
            desk.fullImmersiveTaskId = null;
        }
    }

    public final void setTopTransparentFullscreenTaskData(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        logD("Top transparent fullscreen task set for desk: taskId=%d, deskId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(i));
        Desk desk = this.desktopData.getDesk(i);
        if (desk != null) {
            int i2 = runningTaskInfo.taskId;
            WindowContainerToken windowContainerToken = runningTaskInfo.token;
            TopTransparentFullscreenTaskData topTransparentFullscreenTaskData = new TopTransparentFullscreenTaskData();
            topTransparentFullscreenTaskData.taskId = i2;
            topTransparentFullscreenTaskData.token = windowContainerToken;
            VarHandle.storeStoreFence();
            desk.topTransparentFullscreenTaskData = topTransparentFullscreenTaskData;
        }
    }

    public final void unminimizeTaskFromDesk(int i, int i2) {
        ArraySet arraySet;
        logD("Unminimize Task from desk: deskId=%d, taskId=%d", Integer.valueOf(i), Integer.valueOf(i2));
        Desk desk = this.desktopData.getDesk(i);
        if (desk == null || (arraySet = desk.minimizedTasks) == null || !arraySet.remove(Integer.valueOf(i2))) {
            logW("Unminimize Task: deskId=%d, taskId=%d, no task data", Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public final void updateActiveTasksListeners(int i) {
        Iterator it = this.activeTasksListeners.iterator();
        while (it.hasNext()) {
            ((ActiveTasksListener) it.next()).onActiveTasksChanged(i);
        }
    }

    public final void updatePersistentRepository(int i) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "DesktopRepository#updatePersistentRepository");
        }
        try {
            logD("updatePersistentRepository: displayId=%d", Integer.valueOf(i));
            if (i == -1) {
                if (zIsTagEnabled) {
                    return;
                } else {
                    return;
                }
            }
            List list = SequencesKt.toList(new TransformingSequence(this.desktopData.desksSequence(i), new DesktopRepository$$ExternalSyntheticLambda1(1)));
            if (list.isEmpty()) {
                logD("updatePersistentRepository: no desks found for displayId=%d, skipping", Integer.valueOf(i));
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            if (DesktopExperienceFlags.REPOSITORY_BASED_PERSISTENCE.isTrue()) {
                Object objMo2676trySendJP2dKIU = this.persistentUpdateQueue.channel.mo2676trySendJP2dKIU(new DesktopRepository$updatePersistentRepository$1$1(this, i, list, null));
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL;
                    Throwable thM2678exceptionOrNullimpl = ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU);
                    ProtoLog.w(shellProtoLogGroup, "Failed to post work to WorkSerializer %s", new Object[]{thM2678exceptionOrNullimpl != null ? ExceptionsKt.stackTraceToString(thM2678exceptionOrNullimpl) : null});
                }
                ChannelResult.m2677boximpl(objMo2676trySendJP2dKIU);
            } else {
                BuildersKt.launch$default(this.mainCoroutineScope, null, null, new DesktopRepository$updatePersistentRepository$1$2(list, this, null), 3);
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void updatePersistentRepositoryForDesk(int i) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "DesktopRepository#updatePersistentRepositoryForDeskId");
        }
        try {
            Desk desk = this.desktopData.getDesk(i);
            if (desk != null) {
                BuildersKt.launch$default(this.mainCoroutineScope, null, null, new DesktopRepository$updatePersistentRepositoryForDesk$1$1(this, desk.deepCopy(), null), 3);
            } else if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void updateTask(Rect rect, int i, int i2, boolean z) {
        Integer displayIdForTask = i == -1 ? getDisplayIdForTask(i2) : Integer.valueOf(i);
        if (displayIdForTask == null) {
            logW("No display id found for task: taskId=%d", Integer.valueOf(i2));
            return;
        }
        Desk defaultDesk = this.desktopData.getDefaultDesk(displayIdForTask.intValue());
        if (defaultDesk != null) {
            updateTaskInDesk(displayIdForTask.intValue(), defaultDesk.deskId, i2, z, rect);
        } else {
            throw new IllegalStateException(("Expected a desk in display: " + displayIdForTask).toString());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void updateTaskInDesk(int i, int i2, int i3, boolean z, Rect rect) {
        ArraySet arraySet;
        ArraySet arraySet2;
        MultiDesktopData multiDesktopData = this.desktopData;
        if (i == -1) {
            throw new IllegalStateException("Display must be valid");
        }
        logD("updateTaskInDesk taskId=%d, deskId=%d, displayId=%d, isVisible=%b, taskBounds=%s", Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(i), Boolean.valueOf(z), rect);
        if (z) {
            Integer numValueOf = Integer.valueOf(i2);
            DesktopRepository$$ExternalSyntheticLambda7 desktopRepository$$ExternalSyntheticLambda7 = new DesktopRepository$$ExternalSyntheticLambda7();
            desktopRepository$$ExternalSyntheticLambda7.f$0 = numValueOf;
            desktopRepository$$ExternalSyntheticLambda7.f$1 = this;
            desktopRepository$$ExternalSyntheticLambda7.f$2 = i3;
            VarHandle.storeStoreFence();
            multiDesktopData.forAllDesks(desktopRepository$$ExternalSyntheticLambda7);
        }
        Desk desk = multiDesktopData.getDesk(i2);
        if (desk == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "Did not find desk: ").toString());
        }
        Desk desk2 = multiDesktopData.getDesk(i2);
        int size = 0;
        int size2 = (desk2 == null || (arraySet2 = desk2.visibleTasks) == null) ? 0 : arraySet2.size();
        if (z) {
            desk.visibleTasks.add(Integer.valueOf(i3));
            DesktopRepository$$ExternalSyntheticLambda2 desktopRepository$$ExternalSyntheticLambda2 = new DesktopRepository$$ExternalSyntheticLambda2(2);
            desktopRepository$$ExternalSyntheticLambda2.f$0 = this;
            desktopRepository$$ExternalSyntheticLambda2.f$1 = i3;
            VarHandle.storeStoreFence();
            multiDesktopData.forAllDesks(i, desktopRepository$$ExternalSyntheticLambda2);
        } else {
            desk.visibleTasks.remove(Integer.valueOf(i3));
        }
        if (rect != null) {
            desk.boundsByTaskId.put(Integer.valueOf(i3), rect);
        }
        if (desk.transientDesk) {
            return;
        }
        Desk desk3 = multiDesktopData.getDesk(i2);
        if (desk3 != null && (arraySet = desk3.visibleTasks) != null) {
            size = arraySet.size();
        }
        if (size2 != size) {
            logD("VisibleTaskCount in deskId=%d has changed from %d to %d, visible tasks=%s", Integer.valueOf(i2), Integer.valueOf(size2), Integer.valueOf(size), desk.visibleTasks);
            notifyVisibleTaskListeners(i, size);
            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue()) {
                updatePersistentRepository(i);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MultiDesktopData {
        public final /* synthetic */ int $r8$classId;
        public Object desktopDisplays;

        public /* synthetic */ MultiDesktopData(int i) {
            this.$r8$classId = i;
        }

        public final Sequence desksSequence() {
            switch (this.$r8$classId) {
                case 0:
                    return SequencesKt.flatMap(SequencesKt.asSequence(SparseArrayKt.valueIterator((SparseArray) this.desktopDisplays)), new DesktopRepository$$ExternalSyntheticLambda1(5));
                default:
                    return SequencesKt.asSequence(SparseArrayKt.valueIterator((DesktopRepository$SingleDesktopData$deskByDisplayId$1) this.desktopDisplays));
            }
        }

        public final void forAllDesks(Function2 function2) {
            switch (this.$r8$classId) {
                case 0:
                    SparseArray sparseArray = (SparseArray) this.desktopDisplays;
                    int size = sparseArray.size();
                    for (int i = 0; i < size; i++) {
                        sparseArray.keyAt(i);
                        DesktopDisplay desktopDisplay = (DesktopDisplay) sparseArray.valueAt(i);
                        Iterator it = desktopDisplay.orderedDesks.iterator();
                        while (it.hasNext()) {
                            function2.invoke(Integer.valueOf(desktopDisplay.displayId), (Desk) it.next());
                        }
                    }
                    break;
                default:
                    DesktopRepository$SingleDesktopData$deskByDisplayId$1 desktopRepository$SingleDesktopData$deskByDisplayId$1 = (DesktopRepository$SingleDesktopData$deskByDisplayId$1) this.desktopDisplays;
                    int size2 = desktopRepository$SingleDesktopData$deskByDisplayId$1.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        int iKeyAt = desktopRepository$SingleDesktopData$deskByDisplayId$1.keyAt(i2);
                        function2.invoke(Integer.valueOf(iKeyAt), (Desk) desktopRepository$SingleDesktopData$deskByDisplayId$1.valueAt(i2));
                    }
                    break;
            }
        }

        public final Desk getActiveDesk(int i) {
            switch (this.$r8$classId) {
                case 0:
                    DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) this.desktopDisplays).get(i);
                    Object obj = null;
                    if (desktopDisplay == null || desktopDisplay.activeDeskId == null) {
                        return null;
                    }
                    Iterator it = desktopDisplay.orderedDesks.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i2 = ((Desk) next).deskId;
                            Integer num = desktopDisplay.activeDeskId;
                            if (num != null && i2 == num.intValue()) {
                                obj = next;
                            }
                        }
                    }
                    return (Desk) obj;
                default:
                    DesktopRepository$SingleDesktopData$deskByDisplayId$1 desktopRepository$SingleDesktopData$deskByDisplayId$1 = (DesktopRepository$SingleDesktopData$deskByDisplayId$1) this.desktopDisplays;
                    int i3 = DesktopRepository$SingleDesktopData$deskByDisplayId$1.$r8$clinit;
                    Desk desk = (Desk) desktopRepository$SingleDesktopData$deskByDisplayId$1.get(i);
                    if (desk != null) {
                        return desk;
                    }
                    Desk desk2 = new Desk(i, i, null, null, null, null, null, null, null, null, null, null, false, 2044);
                    desktopRepository$SingleDesktopData$deskByDisplayId$1.set(i, desk2);
                    return desk2;
            }
        }

        public final Set getAllActiveDesks() {
            switch (this.$r8$classId) {
                case 0:
                    return SequencesKt.toSet(new TransformingSequence(SequencesKt.filter(SequencesKt.asSequence(SparseArrayKt.valueIterator((SparseArray) this.desktopDisplays)), new DesktopRepository$$ExternalSyntheticLambda1(3)), new DesktopRepository$$ExternalSyntheticLambda1(4)));
                default:
                    return SequencesKt.toSet(SequencesKt.asSequence(SparseArrayKt.valueIterator((DesktopRepository$SingleDesktopData$deskByDisplayId$1) this.desktopDisplays)));
            }
        }

        public final Desk getDefaultDesk(int i) {
            switch (this.$r8$classId) {
                case 0:
                    DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) this.desktopDisplays).get(i);
                    Object obj = null;
                    if (desktopDisplay == null) {
                        return null;
                    }
                    Iterator it = desktopDisplay.orderedDesks.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i2 = ((Desk) next).deskId;
                            Integer num = desktopDisplay.activeDeskId;
                            if (num != null && i2 == num.intValue()) {
                                obj = next;
                            }
                        }
                    }
                    Desk desk = (Desk) obj;
                    return desk == null ? (Desk) CollectionsKt.firstOrNull(desktopDisplay.orderedDesks) : desk;
                default:
                    return getDesk(i);
            }
        }

        public final Desk getDesk(int i) {
            Desk desk;
            switch (this.$r8$classId) {
                case 0:
                    SparseArray sparseArray = (SparseArray) this.desktopDisplays;
                    int size = sparseArray.size();
                    int i2 = 0;
                    while (true) {
                        desk = null;
                        Object obj = null;
                        if (i2 < size) {
                            sparseArray.keyAt(i2);
                            Iterator it = ((DesktopDisplay) sparseArray.valueAt(i2)).orderedDesks.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    if (((Desk) next).deskId == i) {
                                        obj = next;
                                    }
                                }
                            }
                            desk = (Desk) obj;
                            if (desk == null) {
                                i2++;
                            }
                        }
                    }
                    return desk;
                default:
                    DesktopRepository$SingleDesktopData$deskByDisplayId$1 desktopRepository$SingleDesktopData$deskByDisplayId$1 = (DesktopRepository$SingleDesktopData$deskByDisplayId$1) this.desktopDisplays;
                    int i3 = DesktopRepository$SingleDesktopData$deskByDisplayId$1.$r8$clinit;
                    Desk desk2 = (Desk) desktopRepository$SingleDesktopData$deskByDisplayId$1.get(i);
                    if (desk2 != null) {
                        return desk2;
                    }
                    Desk desk3 = new Desk(i, i, null, null, null, null, null, null, null, null, null, null, false, 2044);
                    desktopRepository$SingleDesktopData$deskByDisplayId$1.set(i, desk3);
                    return desk3;
            }
        }

        public final int getDisplayForDesk(int i) {
            Object next;
            switch (this.$r8$classId) {
                case 0:
                    Iterator it = ((FlatteningSequence) desksSequence()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((Desk) next).deskId == i) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    Desk desk = (Desk) next;
                    if (desk != null) {
                        return desk.displayId;
                    }
                    throw new IllegalStateException(("Display for desk=" + i + " not found").toString());
                default:
                    return i;
            }
        }

        public final int getNumberOfDesks() {
            switch (this.$r8$classId) {
                case 0:
                    Iterator it = SequencesKt.asSequence(SparseArrayKt.valueIterator((SparseArray) this.desktopDisplays)).iterator();
                    int size = 0;
                    while (it.hasNext()) {
                        size += ((DesktopDisplay) it.next()).orderedDesks.size();
                    }
                    return size;
                default:
                    return 1;
            }
        }

        public final List getOrderedDesks(int i) {
            Set set;
            List list;
            switch (this.$r8$classId) {
                case 0:
                    DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) this.desktopDisplays).get(i);
                    return (desktopDisplay == null || (set = desktopDisplay.orderedDesks) == null || (list = CollectionsKt.toList(set)) == null) ? EmptyList.INSTANCE : list;
                default:
                    return Collections.singletonList(getDesk(i));
            }
        }

        public final void setDeskInactive(int i) {
            switch (this.$r8$classId) {
                case 0:
                    SparseArray sparseArray = (SparseArray) this.desktopDisplays;
                    int size = sparseArray.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        sparseArray.keyAt(i2);
                        DesktopDisplay desktopDisplay = (DesktopDisplay) sparseArray.valueAt(i2);
                        Integer num = desktopDisplay.activeDeskId;
                        if (num != null && num.intValue() == i) {
                            desktopDisplay.activeDeskId = null;
                        }
                    }
                    break;
            }
        }

        public final Sequence desksSequence(int i) {
            Set set;
            int i2 = this.$r8$classId;
            EmptySequence emptySequence = EmptySequence.INSTANCE;
            switch (i2) {
                case 0:
                    DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) this.desktopDisplays).get(i);
                    return (desktopDisplay == null || (set = desktopDisplay.orderedDesks) == null) ? emptySequence : CollectionsKt.asSequence(set);
                default:
                    Desk desk = (Desk) ((DesktopRepository$SingleDesktopData$deskByDisplayId$1) this.desktopDisplays).get(i);
                    if (desk == null) {
                        return emptySequence;
                    }
                    SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 = new SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1(1);
                    sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = desk;
                    VarHandle.storeStoreFence();
                    return sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1;
            }
        }

        public final int getNumberOfDesks(int i) {
            Set set;
            switch (this.$r8$classId) {
                case 0:
                    DesktopDisplay desktopDisplay = (DesktopDisplay) ((SparseArray) this.desktopDisplays).get(i);
                    if (desktopDisplay == null || (set = desktopDisplay.orderedDesks) == null) {
                        return 0;
                    }
                    return set.size();
                default:
                    return 1;
            }
        }

        public final void forAllDesks(int i, Function1 function1) {
            switch (this.$r8$classId) {
                case 0:
                    ConstrainedOnceSequence constrainedOnceSequenceAsSequence = SequencesKt.asSequence(SparseArrayKt.valueIterator((SparseArray) this.desktopDisplays));
                    DesktopRepository$MultiDesktopData$$ExternalSyntheticLambda3 desktopRepository$MultiDesktopData$$ExternalSyntheticLambda3 = new DesktopRepository$MultiDesktopData$$ExternalSyntheticLambda3();
                    desktopRepository$MultiDesktopData$$ExternalSyntheticLambda3.f$0 = i;
                    VarHandle.storeStoreFence();
                    Iterator it = SequencesKt.flatMap(SequencesKt.filter(constrainedOnceSequenceAsSequence, desktopRepository$MultiDesktopData$$ExternalSyntheticLambda3), new DesktopRepository$$ExternalSyntheticLambda1(6)).iterator();
                    while (true) {
                        FlatteningSequence.AnonymousClass1 anonymousClass1 = (FlatteningSequence.AnonymousClass1) it;
                        if (anonymousClass1.hasNext()) {
                            function1.invoke((Desk) anonymousClass1.next());
                        }
                        break;
                    }
                    break;
                default:
                    function1.invoke(getDesk(i));
                    break;
            }
        }

        private final void setDeskInactive$com$android$wm$shell$desktopmode$data$DesktopRepository$SingleDesktopData(int i) {
        }

        private final void addDesk$com$android$wm$shell$desktopmode$data$DesktopRepository$SingleDesktopData(int i, Desk desk) {
        }

        private final void setActiveDesk$com$android$wm$shell$desktopmode$data$DesktopRepository$SingleDesktopData(int i, int i2) {
        }
    }
}
