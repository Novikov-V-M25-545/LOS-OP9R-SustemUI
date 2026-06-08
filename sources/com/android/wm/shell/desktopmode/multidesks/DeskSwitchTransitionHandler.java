package com.android.wm.shell.desktopmode.multidesks;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils;
import com.android.wm.shell.desktopmode.multidesks.animation.DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeskSwitchTransitionHandler implements Transitions.TransitionHandler {
    public Context context;
    public DesktopState desktopState;
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public Map pendingTransitions;
    public DeskSwitchTransitionHandler$$ExternalSyntheticLambda0 transactionProvider;
    public Transitions transitions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeskSwitchChanges {
        public Direction direction;
        public int displayId;
        public TransitionInfo.Change fromDesk;
        public int fromDeskPosition;
        public List fromDeskTasks;
        public TransitionInfo.Change toDesk;
        public int toDeskPosition;
        public List toDeskTasks;
        public int totalDesks;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Direction {
            public static final /* synthetic */ Direction[] $VALUES;
            public static final Direction LEFT;
            public static final Direction RIGHT;

            static {
                Direction direction = new Direction("LEFT", 0);
                LEFT = direction;
                Direction direction2 = new Direction("RIGHT", 1);
                RIGHT = direction2;
                Direction[] directionArr = {direction, direction2};
                $VALUES = directionArr;
                EnumEntriesKt.enumEntries(directionArr);
            }

            public static Direction valueOf(String str) {
                return (Direction) Enum.valueOf(Direction.class, str);
            }

            public static Direction[] values() {
                return (Direction[]) $VALUES.clone();
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeskSwitchChanges)) {
                return false;
            }
            DeskSwitchChanges deskSwitchChanges = (DeskSwitchChanges) obj;
            return this.displayId == deskSwitchChanges.displayId && Intrinsics.areEqual(this.fromDesk, deskSwitchChanges.fromDesk) && Intrinsics.areEqual(this.fromDeskTasks, deskSwitchChanges.fromDeskTasks) && Intrinsics.areEqual(this.toDesk, deskSwitchChanges.toDesk) && Intrinsics.areEqual(this.toDeskTasks, deskSwitchChanges.toDeskTasks) && this.direction == deskSwitchChanges.direction && this.fromDeskPosition == deskSwitchChanges.fromDeskPosition && this.toDeskPosition == deskSwitchChanges.toDeskPosition && this.totalDesks == deskSwitchChanges.totalDesks;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.displayId) * 31;
            TransitionInfo.Change change = this.fromDesk;
            int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.fromDeskTasks, (iHashCode + (change == null ? 0 : change.hashCode())) * 31, 31);
            TransitionInfo.Change change2 = this.toDesk;
            return Integer.hashCode(this.totalDesks) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.toDeskPosition, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.fromDeskPosition, (this.direction.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.toDeskTasks, (iM + (change2 != null ? change2.hashCode() : 0)) * 31, 31)) * 31, 31), 31);
        }

        public final String toString() {
            ActivityManager.RunningTaskInfo taskInfo;
            ActivityManager.RunningTaskInfo taskInfo2;
            TransitionInfo.Change change = this.fromDesk;
            Integer numValueOf = (change == null || (taskInfo2 = change.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo2.taskId);
            List list = this.fromDeskTasks;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ActivityManager.RunningTaskInfo taskInfo3 = ((TransitionInfo.Change) it.next()).getTaskInfo();
                Integer numValueOf2 = taskInfo3 != null ? Integer.valueOf(taskInfo3.taskId) : null;
                if (numValueOf2 != null) {
                    arrayList.add(numValueOf2);
                }
            }
            TransitionInfo.Change change2 = this.toDesk;
            Integer numValueOf3 = (change2 == null || (taskInfo = change2.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo.taskId);
            List list2 = this.toDeskTasks;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ActivityManager.RunningTaskInfo taskInfo4 = ((TransitionInfo.Change) it2.next()).getTaskInfo();
                Integer numValueOf4 = taskInfo4 != null ? Integer.valueOf(taskInfo4.taskId) : null;
                if (numValueOf4 != null) {
                    arrayList2.add(numValueOf4);
                }
            }
            int i = this.displayId;
            Direction direction = this.direction;
            int i2 = this.fromDeskPosition;
            int i3 = this.toDeskPosition;
            int i4 = this.totalDesks;
            StringBuilder sb = new StringBuilder("DeskSwitchChanges(displayId=");
            sb.append(i);
            sb.append(", fromDesk=");
            sb.append(numValueOf);
            sb.append(" with tasks=");
            sb.append(arrayList);
            sb.append(", toDesk=");
            sb.append(numValueOf3);
            sb.append(" with tasks=");
            sb.append(arrayList2);
            sb.append(", direction=");
            sb.append(direction);
            sb.append(", fromDeskPosition=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, i2, ", toDeskPosition=", i3, ", totalDesks=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i4, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PendingSwitch {
        public final int displayId;
        public final int fromDeskId;
        public final int toDeskId;
        public final int userId;

        public PendingSwitch(int i, int i2, int i3, int i4) {
            this.displayId = i;
            this.userId = i2;
            this.fromDeskId = i3;
            this.toDeskId = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingSwitch)) {
                return false;
            }
            PendingSwitch pendingSwitch = (PendingSwitch) obj;
            return this.displayId == pendingSwitch.displayId && this.userId == pendingSwitch.userId && this.fromDeskId == pendingSwitch.fromDeskId && this.toDeskId == pendingSwitch.toDeskId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.toDeskId) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.fromDeskId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, Integer.hashCode(this.displayId) * 31, 31), 31);
        }

        public final String toString() {
            return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.displayId, this.userId, "PendingSwitch(displayId=", ", userId=", ", fromDeskId="), this.fromDeskId, ", toDeskId=", this.toDeskId, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler$startAnimation$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements PhysicsAnimator.UpdateListener {
        public /* synthetic */ DeskSwitchChanges $changes;
        public /* synthetic */ Rect $fromDeskEndBounds;
        public /* synthetic */ Rect $fromDeskStartBounds;
        public /* synthetic */ Ref$BooleanRef $isFadeInStarted;
        public /* synthetic */ Ref$BooleanRef $isFadeOutStarted;
        public /* synthetic */ DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 $onAnimationEnd;
        public /* synthetic */ Ref$IntRef $runningAnimationCount;
        public /* synthetic */ SurfaceControl.Transaction $tx;
        public /* synthetic */ DeskSwitchTransitionHandler this$0;

        @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
        public final void onAnimationUpdateForProperty(Object obj) {
            SurfaceControl leash;
            SurfaceControl leash2;
            SurfaceControl leash3;
            DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange = (DeskSwitchAnimationUtils.DeskBoundsChange) obj;
            Ref$IntRef ref$IntRef = this.$runningAnimationCount;
            DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 deskSwitchTransitionHandler$$ExternalSyntheticLambda1 = this.$onAnimationEnd;
            DeskSwitchChanges deskSwitchChanges = this.$changes;
            Rect rect = deskBoundsChange.fromDeskBounds;
            Rect rect2 = deskBoundsChange.toDeskBounds;
            DeskSwitchTransitionHandler deskSwitchTransitionHandler = this.this$0;
            Rect rect3 = this.$fromDeskStartBounds;
            float f = this.$fromDeskEndBounds.left - rect3.left;
            float fAbs = f == 0.0f ? 0.0f : Math.abs((rect.left - r7) / f);
            float f2 = DeskSwitchAnimationUtils.FADE_OUT_START_FRACTION;
            float fCoerceIn = RangesKt.coerceIn((fAbs - f2) / (1.0f - f2), 0.0f, 1.0f);
            float f3 = DeskSwitchAnimationUtils.FADE_IN_START_FRACTION;
            float fCoerceIn2 = RangesKt.coerceIn((fAbs - f3) / (1.0f - f3), 0.0f, 1.0f);
            if (fAbs >= f2) {
                Ref$BooleanRef ref$BooleanRef = this.$isFadeOutStarted;
                if (!ref$BooleanRef.element) {
                    ref$BooleanRef.element = true;
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    List list = deskSwitchChanges.fromDeskTasks;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((TransitionInfo.Change) it.next()).getLeash());
                    }
                    PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(new DeskSwitchAnimationUtils.DeskOpacityChange(arrayList, 1.0f));
                    companion.spring(new DeskSwitchAnimationUtils.DeskAlphaProperty(transaction), 0.0f, 0.0f, DeskSwitchAnimationUtils.FADE_OUT_SPRING_CONFIG);
                    DeskSwitchTransitionHandler$$ExternalSyntheticLambda2 deskSwitchTransitionHandler$$ExternalSyntheticLambda2 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda2(1);
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda2.f$0 = deskSwitchTransitionHandler;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda2.f$1 = deskSwitchTransitionHandler$$ExternalSyntheticLambda1;
                    VarHandle.storeStoreFence();
                    companion.withEndActions(deskSwitchTransitionHandler$$ExternalSyntheticLambda2);
                    ref$IntRef.element++;
                    DeskSwitchTransitionHandler.logD$7("fade out animation starting", new Object[0]);
                    companion.start();
                }
            }
            if (fAbs >= DeskSwitchAnimationUtils.FADE_IN_START_FRACTION) {
                Ref$BooleanRef ref$BooleanRef2 = this.$isFadeInStarted;
                if (!ref$BooleanRef2.element) {
                    ref$BooleanRef2.element = true;
                    SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
                    TransitionInfo.Change change = deskSwitchChanges.toDesk;
                    if (change != null && (leash3 = change.getLeash()) != null) {
                        transaction2.setAlpha(leash3, 1.0f);
                    }
                    transaction2.apply();
                    List list2 = deskSwitchChanges.toDeskTasks;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((TransitionInfo.Change) it2.next()).getLeash());
                    }
                    PhysicsAnimator companion2 = PhysicsAnimator.Companion.getInstance(new DeskSwitchAnimationUtils.DeskOpacityChange(arrayList2, 0.0f));
                    companion2.spring(new DeskSwitchAnimationUtils.DeskAlphaProperty(transaction2), 1.0f, 0.0f, DeskSwitchAnimationUtils.FADE_IN_SPRING_CONFIG);
                    DeskSwitchTransitionHandler$$ExternalSyntheticLambda2 deskSwitchTransitionHandler$$ExternalSyntheticLambda22 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda2(2);
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda22.f$0 = deskSwitchTransitionHandler;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda22.f$1 = deskSwitchTransitionHandler$$ExternalSyntheticLambda1;
                    VarHandle.storeStoreFence();
                    companion2.withEndActions(deskSwitchTransitionHandler$$ExternalSyntheticLambda22);
                    ref$IntRef.element++;
                    DeskSwitchTransitionHandler.logD$7("fade in animation starting", new Object[0]);
                    companion2.start();
                }
            }
            if (DeskSwitchAnimationUtils.DEBUG_ANIMATION) {
                DeskSwitchTransitionHandler.logD$7("tick(%d): fromAnimBounds=%s toAnimBounds=%s fadeOut=%d fadeIn=%d", Float.valueOf(fAbs), rect, rect2, Float.valueOf(fCoerceIn), Float.valueOf(fCoerceIn2));
            }
            SurfaceControl.Transaction transaction3 = this.$tx;
            TransitionInfo.Change change2 = deskSwitchChanges.fromDesk;
            if (change2 != null && (leash2 = change2.getLeash()) != null) {
                transaction3.setPosition(leash2, rect.left, rect.top);
            }
            TransitionInfo.Change change3 = deskSwitchChanges.toDesk;
            if (change3 != null && (leash = change3.getLeash()) != null) {
                transaction3.setPosition(leash, rect2.left, rect2.top);
            }
            transaction3.setFrameTimeline(Choreographer.getInstance().getVsyncId());
            transaction3.apply();
        }
    }

    public static void logD$7(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DeskSwitchTransitionHandler", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        PendingSwitch pendingSwitch;
        DesktopRepository profile;
        Integer deskPosition;
        if (!z || (pendingSwitch = (PendingSwitch) this.pendingTransitions.remove(iBinder)) == null || (deskPosition = (profile = this.desktopUserRepositories.getProfile(pendingSwitch.userId)).getDeskPosition(pendingSwitch.fromDeskId)) == null) {
            return;
        }
        int iIntValue = deskPosition.intValue();
        Integer deskPosition2 = profile.getDeskPosition(pendingSwitch.toDeskId);
        if (deskPosition2 != null) {
            int iIntValue2 = deskPosition2.intValue();
            int i = pendingSwitch.displayId;
            startWallpaperAnimation(i, profile.desktopData.getNumberOfDesks(i), iIntValue, iIntValue2);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        DeskSwitchChanges deskSwitchChanges;
        Object next;
        Object next2;
        Rect rect;
        Rect rect2;
        SurfaceControl leash;
        SurfaceControl leash2;
        int iIntValue;
        PendingSwitch pendingSwitch = (PendingSwitch) this.pendingTransitions.get(iBinder);
        if (pendingSwitch != null) {
            int i = pendingSwitch.displayId;
            int i2 = pendingSwitch.userId;
            int i3 = pendingSwitch.fromDeskId;
            int i4 = pendingSwitch.toDeskId;
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                deskSwitchChanges = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
                if (taskInfo != null && taskInfo.taskId == i3) {
                    break;
                }
            }
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            Iterator it2 = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                ActivityManager.RunningTaskInfo taskInfo2 = ((TransitionInfo.Change) next2).getTaskInfo();
                if (taskInfo2 != null && taskInfo2.taskId == i4) {
                    break;
                }
            }
            TransitionInfo.Change change2 = (TransitionInfo.Change) next2;
            DesktopRepository profile = this.desktopUserRepositories.getProfile(i2);
            Integer deskPosition = profile.getDeskPosition(i3);
            if (deskPosition != null) {
                int iIntValue2 = deskPosition.intValue();
                Integer deskPosition2 = profile.getDeskPosition(i4);
                if (deskPosition2 != null && iIntValue2 != (iIntValue = deskPosition2.intValue())) {
                    DeskSwitchChanges.Direction direction = iIntValue2 < iIntValue ? DeskSwitchChanges.Direction.RIGHT : DeskSwitchChanges.Direction.LEFT;
                    List changes = transitionInfo.getChanges();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : changes) {
                        ActivityManager.RunningTaskInfo taskInfo3 = ((TransitionInfo.Change) obj).getTaskInfo();
                        if (taskInfo3 != null && taskInfo3.parentTaskId == i3) {
                            arrayList.add(obj);
                        }
                    }
                    List changes2 = transitionInfo.getChanges();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : changes2) {
                        ActivityManager.RunningTaskInfo taskInfo4 = ((TransitionInfo.Change) obj2).getTaskInfo();
                        if (taskInfo4 != null && taskInfo4.parentTaskId == i4) {
                            arrayList2.add(obj2);
                        }
                    }
                    int numberOfDesks = profile.desktopData.getNumberOfDesks(i);
                    DeskSwitchChanges deskSwitchChanges2 = new DeskSwitchChanges();
                    deskSwitchChanges2.displayId = i;
                    deskSwitchChanges2.fromDesk = change;
                    deskSwitchChanges2.fromDeskTasks = arrayList;
                    deskSwitchChanges2.toDesk = change2;
                    deskSwitchChanges2.toDeskTasks = arrayList2;
                    deskSwitchChanges2.direction = direction;
                    deskSwitchChanges2.fromDeskPosition = iIntValue2;
                    deskSwitchChanges2.toDeskPosition = iIntValue;
                    deskSwitchChanges2.totalDesks = numberOfDesks;
                    VarHandle.storeStoreFence();
                    deskSwitchChanges = deskSwitchChanges2;
                }
            }
            if (deskSwitchChanges != null) {
                DeskSwitchChanges.Direction direction2 = deskSwitchChanges.direction;
                int i5 = deskSwitchChanges.displayId;
                DisplayLayout displayLayout = this.displayController.getDisplayLayout(i5);
                if (displayLayout != null) {
                    Rect rect3 = new Rect(0, 0, displayLayout.mWidth, displayLayout.mHeight);
                    int iWidth = (int) (rect3.width() * 0.25f);
                    Rect rect4 = new Rect(rect3);
                    int iOrdinal = direction2.ordinal();
                    if (iOrdinal == 0) {
                        rect = new Rect(rect4);
                        rect.offset(iWidth, 0);
                    } else {
                        if (iOrdinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        rect = new Rect(rect4);
                        rect.offset(-iWidth, 0);
                    }
                    int iOrdinal2 = direction2.ordinal();
                    if (iOrdinal2 == 0) {
                        rect2 = new Rect(rect3);
                        rect2.offset(-iWidth, 0);
                    } else {
                        if (iOrdinal2 != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        rect2 = new Rect(rect3);
                        rect2.offset(iWidth, 0);
                    }
                    Rect rect5 = new Rect(rect3);
                    Iterator it3 = deskSwitchChanges.fromDeskTasks.iterator();
                    while (it3.hasNext()) {
                        transaction.setAlpha(((TransitionInfo.Change) it3.next()).getLeash(), 1.0f);
                    }
                    TransitionInfo.Change change3 = deskSwitchChanges.fromDesk;
                    if (change3 != null && (leash2 = change3.getLeash()) != null) {
                        transaction.setPosition(leash2, rect4.left, rect4.top);
                    }
                    Iterator it4 = deskSwitchChanges.toDeskTasks.iterator();
                    while (it4.hasNext()) {
                        transaction.setAlpha(((TransitionInfo.Change) it4.next()).getLeash(), 0.0f);
                    }
                    TransitionInfo.Change change4 = deskSwitchChanges.toDesk;
                    if (change4 != null && (leash = change4.getLeash()) != null) {
                        transaction.setPosition(leash, rect2.left, rect2.top);
                    }
                    transaction.apply();
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    DeskSwitchTransitionHandler$$ExternalSyntheticLambda1 deskSwitchTransitionHandler$$ExternalSyntheticLambda1 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda1();
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$0 = ref$IntRef;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$1 = this;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$2 = transaction2;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$3 = transitionFinishCallback;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda1.f$4 = deskSwitchChanges;
                    VarHandle.storeStoreFence();
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                    logD$7("startAnimation: changes=%s", deskSwitchChanges);
                    SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction();
                    startWallpaperAnimation(i5, deskSwitchChanges.totalDesks, deskSwitchChanges.fromDeskPosition, deskSwitchChanges.toDeskPosition);
                    Rect rect6 = new Rect(rect4);
                    Rect rect7 = new Rect(rect2);
                    DeskSwitchAnimationUtils.DeskBoundsChange deskBoundsChange = new DeskSwitchAnimationUtils.DeskBoundsChange();
                    deskBoundsChange.fromDeskBounds = rect6;
                    deskBoundsChange.toDeskBounds = rect7;
                    VarHandle.storeStoreFence();
                    PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(deskBoundsChange);
                    DeskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1 deskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1 = DeskSwitchAnimationUtils.DESK_BOUNDS_FROM_X;
                    float f = rect.left;
                    PhysicsAnimator.SpringConfig springConfig = DeskSwitchAnimationUtils.LATERAL_MOVEMENT_SPRING_CONFIG;
                    companion.spring(deskSwitchAnimationUtils$DESK_BOUNDS_TO_X$1, f, 0.0f, springConfig);
                    companion.spring(DeskSwitchAnimationUtils.DESK_BOUNDS_TO_X, rect5.left, 0.0f, springConfig);
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = this;
                    anonymousClass2.$fromDeskStartBounds = rect4;
                    anonymousClass2.$fromDeskEndBounds = rect;
                    anonymousClass2.$isFadeOutStarted = ref$BooleanRef;
                    anonymousClass2.$changes = deskSwitchChanges;
                    anonymousClass2.$isFadeInStarted = ref$BooleanRef2;
                    anonymousClass2.$tx = transaction3;
                    anonymousClass2.$onAnimationEnd = deskSwitchTransitionHandler$$ExternalSyntheticLambda1;
                    anonymousClass2.$runningAnimationCount = ref$IntRef;
                    VarHandle.storeStoreFence();
                    companion.updateListeners.add(anonymousClass2);
                    DeskSwitchTransitionHandler$$ExternalSyntheticLambda2 deskSwitchTransitionHandler$$ExternalSyntheticLambda2 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda2(0);
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda2.f$0 = this;
                    deskSwitchTransitionHandler$$ExternalSyntheticLambda2.f$1 = deskSwitchTransitionHandler$$ExternalSyntheticLambda1;
                    VarHandle.storeStoreFence();
                    companion.withEndActions(deskSwitchTransitionHandler$$ExternalSyntheticLambda2);
                    ref$IntRef.element++;
                    companion.start();
                    return true;
                }
            }
        }
        return false;
    }

    public final void startWallpaperAnimation(int i, int i2, int i3, int i4) {
        if (this.desktopState.getShouldShowHomeBehindDesktop()) {
            return;
        }
        logD$7("startWallpaperAnimation: sending broadcast", new Object[0]);
        Context context = this.context;
        ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
        Intent intent = new Intent("com.android.wm.shell.desktop.action.ANIMATE_WALLPAPER");
        intent.putExtra("animation_type", 1);
        intent.putExtra("display_id", i);
        intent.putExtra("num_of_desks", i2);
        intent.putExtra("from_desk_index", i3);
        intent.putExtra("to_desk_index", i4);
        context.sendBroadcast(intent);
    }
}
