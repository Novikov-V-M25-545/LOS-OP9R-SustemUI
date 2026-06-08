package com.android.systemui.animation;

import android.app.ActivityManager;
import android.os.IBinder;
import android.util.Log;
import android.util.RotationUtils;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.systemui.animation.RemoteTransitionHelper;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.TransitionUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultTransitionHelper implements RemoteTransitionHelper {
    public Map launcherRotators;
    public Map wallpaperRotators;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Launcher {
        public TransitionInfo.Change change;
        public boolean isOpening;
        public int layer;
        public TransitionInfo.Change parent;
    }

    public final void setUpAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        SurfaceControl.Transaction transaction2;
        float f;
        Object next;
        ActivityManager.RunningTaskInfo taskInfo;
        CounterRotator counterRotator = new CounterRotator();
        this.launcherRotators.put(iBinder, counterRotator);
        CounterRotator counterRotator2 = new CounterRotator();
        this.wallpaperRotators.put(iBinder, counterRotator2);
        Iterator it = transitionInfo.getChanges().iterator();
        int i = 0;
        int i2 = 0;
        int iDeltaRotation = 0;
        float fHeight = 0.0f;
        float fWidth = 0.0f;
        Launcher launcher = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            RemoteTransitionHelper.Companion companion = RemoteTransitionHelper.Companion;
            if (!zHasNext) {
                if ((launcher != null ? launcher.parent : null) == null || iDeltaRotation == 0) {
                    transaction2 = transaction;
                    f = fWidth;
                } else {
                    launcher.getClass();
                    TransitionInfo.Change change = launcher.parent;
                    change.getClass();
                    float f2 = fHeight;
                    counterRotator.setup(transaction, change.getLeash(), iDeltaRotation, fWidth, f2);
                    transaction2 = transaction;
                    f = fWidth;
                    fHeight = f2;
                    transaction2.setLayer(counterRotator.mSurface, launcher.layer);
                }
                if (launcher == null || !launcher.isOpening) {
                    if (launcher != null) {
                        counterRotator.addChild(transaction2, launcher.change.getLeash());
                    }
                    Iterator it2 = transitionInfo.getChanges().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if ((((TransitionInfo.Change) next).getFlags() & 2) != 0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    TransitionInfo.Change change2 = (TransitionInfo.Change) next;
                    WindowContainerToken parent = change2 != null ? change2.getParent() : null;
                    if (parent != null && iDeltaRotation != 0) {
                        TransitionInfo.Change change3 = transitionInfo.getChange(parent);
                        if (change3 != null) {
                            counterRotator2.setup(transaction2, change3.getLeash(), iDeltaRotation, f, fHeight);
                            transaction2.setLayer(counterRotator2.mSurface, -1);
                            counterRotator2.addChild(transaction2, change2.getLeash());
                        } else {
                            Log.e("DefaultTransitionHelper", "Malformed: " + change2 + " has parent=" + parent + ", which is not part of the transition info=" + transitionInfo + ".");
                        }
                    }
                } else {
                    for (Object obj : transitionInfo.getChanges()) {
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                            throw null;
                        }
                        TransitionInfo.Change change4 = (TransitionInfo.Change) obj;
                        if (TransitionInfo.isIndependent(change4, transitionInfo)) {
                            companion.getClass();
                            if (RemoteTransitionHelper.Companion.CLOSING_MODES.contains(Integer.valueOf(change4.getMode()))) {
                                transaction2.setLayer(change4.getLeash(), (transitionInfo.getChanges().size() * 3) - i);
                                counterRotator.addChild(transaction2, change4.getLeash());
                            }
                            if ((change4.getFlags() & 2) != 0) {
                                transaction2.show(change4.getLeash());
                                transaction2.setAlpha(change4.getLeash(), 1.0f);
                            }
                            if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_TRANSITIONS_BUGFIX.isTrue() && ((TransitionUtil.isClosingType(transitionInfo.getType()) || DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_BY_MINIMIZE_TRANSITION_BUGFIX.isTrue()) && TransitionUtil.isClosingMode(change4.getMode()) && (((taskInfo = change4.getTaskInfo()) != null && taskInfo.isFreeform()) || (change4.getFlags() & 67108864) != 0))) {
                                transaction2.setAlpha(launcher.change.getLeash(), 0.0f);
                            }
                        }
                        i = i3;
                    }
                }
                transaction2.apply();
                return;
            }
            Object next2 = it.next();
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            TransitionInfo.Change change5 = (TransitionInfo.Change) next2;
            if (launcher != null && iDeltaRotation != 0) {
                return;
            }
            ActivityManager.RunningTaskInfo taskInfo2 = change5.getTaskInfo();
            if (taskInfo2 != null && taskInfo2.getActivityType() == 2) {
                companion.getClass();
                boolean zContains = RemoteTransitionHelper.Companion.OPENING_MODES.contains(Integer.valueOf(change5.getMode()));
                int size = zContains ? transitionInfo.getChanges().size() * 3 : DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, i2);
                WindowContainerToken parent2 = change5.getParent();
                Launcher launcher2 = new Launcher();
                launcher2.change = change5;
                launcher2.layer = size;
                launcher2.isOpening = zContains;
                launcher2.parent = parent2 != null ? transitionInfo.getChange(parent2) : null;
                VarHandle.storeStoreFence();
                launcher = launcher2;
            }
            if (change5.getParent() == null && iDeltaRotation == 0) {
                iDeltaRotation = RotationUtils.deltaRotation(change5.getStartRotation(), change5.getEndRotation());
                fWidth = change5.getEndAbsBounds().width();
                fHeight = change5.getEndAbsBounds().height();
            }
            i2 = i4;
        }
    }
}
