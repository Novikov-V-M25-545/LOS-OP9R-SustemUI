package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenNotificationDisplayConfigInteractor {
    public static final Set keyguardScenes = ArraysKt.toSet(new SceneKey[]{Scenes.Lockscreen, Scenes.Communal, Scenes.Dream});
    public final NotificationStackAppearanceInteractor notificationStackAppearanceInteractor;
    public final SharedNotificationContainerInteractor sharedNotificationContainerInteractor;
    public final LockscreenNotificationDisplayConfigInteractor$special$$inlined$map$1 showOnlyFullHeightNotifications;

    public LockscreenNotificationDisplayConfigInteractor(SceneInteractor sceneInteractor, SharedNotificationContainerInteractor sharedNotificationContainerInteractor, NotificationStackAppearanceInteractor notificationStackAppearanceInteractor) {
        this.sharedNotificationContainerInteractor = sharedNotificationContainerInteractor;
        this.notificationStackAppearanceInteractor = notificationStackAppearanceInteractor;
        StateFlow stateFlow = sceneInteractor.transitionState;
        LockscreenNotificationDisplayConfigInteractor$special$$inlined$map$1 lockscreenNotificationDisplayConfigInteractor$special$$inlined$map$1 = new LockscreenNotificationDisplayConfigInteractor$special$$inlined$map$1();
        lockscreenNotificationDisplayConfigInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.showOnlyFullHeightNotifications = lockscreenNotificationDisplayConfigInteractor$special$$inlined$map$1;
    }
}
