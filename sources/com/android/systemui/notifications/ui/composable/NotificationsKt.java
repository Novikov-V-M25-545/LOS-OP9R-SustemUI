package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationsKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DEBUG_STACK_COLOR = ColorKt.Color(1.0f, 0.0f, 0.0f, 0.2f, ColorSpaces.Srgb);
    public static final long DEBUG_HUN_COLOR = ColorKt.Color(0.0f, 0.0f, 1.0f, 0.2f, ColorSpaces.Srgb);

    static {
        ColorKt.Color(0.0f, 1.0f, 0.0f, 0.2f, ColorSpaces.Srgb);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ConstrainedNotificationStack(com.android.compose.animation.scene.ContentScope r18, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r19, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsKt.ConstrainedNotificationStack(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void HeadsUpNotificationSpace(com.android.compose.animation.scene.ContentScope r16, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r17, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r18, kotlin.jvm.functions.Function0 r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsKt.HeadsUpNotificationSpace(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void NotificationPlaceholder(com.android.compose.animation.scene.ContentScope r16, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r17, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r18, kotlin.jvm.functions.Function0 r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.NotificationsKt.NotificationPlaceholder(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final boolean shouldUseLockscreenStackBounds(TransitionState transitionState) {
        if (transitionState instanceof TransitionState.Idle) {
            TransitionState.Idle idle = (TransitionState.Idle) transitionState;
            return Intrinsics.areEqual(idle.getCurrentScene(), Scenes.Lockscreen) && idle.getCurrentOverlays().isEmpty();
        }
        if (!(transitionState instanceof TransitionState.Transition)) {
            throw new NoWhenBranchMatchedException();
        }
        TransitionState.Transition transition = (TransitionState.Transition) transitionState;
        ContentKey contentKey = transition.fromContent;
        SceneKey sceneKey = Scenes.Lockscreen;
        if (!Intrinsics.areEqual(contentKey, sceneKey) || Intrinsics.areEqual(transition.toContent, Scenes.Shade)) {
            OverlayKey overlayKey = Overlays.Bouncer;
            if (!transition.isTransitioning(sceneKey, overlayKey) && !transition.isTransitioning(overlayKey, sceneKey)) {
                return false;
            }
        }
        return true;
    }
}
