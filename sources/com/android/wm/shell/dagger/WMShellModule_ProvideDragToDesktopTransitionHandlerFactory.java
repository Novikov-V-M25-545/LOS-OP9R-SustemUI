package com.android.wm.shell.dagger;

import android.content.Context;
import android.window.DesktopModeFlags;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.desktopmode.DefaultDragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDragToDesktopTransitionHandlerFactory implements Provider {
    public static DragToDesktopTransitionHandler provideDragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional optional, DesktopState desktopState) {
        if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_ENTER_TRANSITIONS_BUGFIX.isTrue()) {
            return new DefaultDragToDesktopTransitionHandler(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, DefaultDragToDesktopTransitionHandler.AnonymousClass1.INSTANCE, desktopState);
        }
        SpringDragToDesktopTransitionHandler springDragToDesktopTransitionHandler = new SpringDragToDesktopTransitionHandler(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, SpringDragToDesktopTransitionHandler.AnonymousClass1.INSTANCE, desktopState);
        springDragToDesktopTransitionHandler.positionSpringConfig = new PhysicsAnimator.SpringConfig(SpringDragToDesktopTransitionHandler.POSITION_SPRING_STIFFNESS, SpringDragToDesktopTransitionHandler.POSITION_SPRING_DAMPING_RATIO);
        springDragToDesktopTransitionHandler.sizeSpringConfig = new PhysicsAnimator.SpringConfig(SpringDragToDesktopTransitionHandler.SIZE_SPRING_STIFFNESS, SpringDragToDesktopTransitionHandler.SIZE_SPRING_DAMPING_RATIO);
        VarHandle.storeStoreFence();
        return springDragToDesktopTransitionHandler;
    }
}
