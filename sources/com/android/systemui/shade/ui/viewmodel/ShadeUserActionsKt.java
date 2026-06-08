package com.android.systemui.shade.ui.viewmodel;

import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.scene.ui.viewmodel.SceneContainerArea;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeUserActionsKt {
    public static final Pair[] dualShadeActions() {
        UserActionResult.ShowOverlay.HideCurrentOverlays.Some some = null;
        int i = 14;
        Pair pair = new Pair(Swipe.Down, new UserActionResult.ShowOverlay(Overlays.NotificationsShade, some, i));
        Swipe swipeM839DownloWS4t8$default = Swipe.Companion.m839DownloWS4t8$default(0, SceneContainerArea.EndHalf.INSTANCE, 3);
        OverlayKey overlayKey = Overlays.QuickSettingsShade;
        return new Pair[]{pair, new Pair(swipeM839DownloWS4t8$default, new UserActionResult.ShowOverlay(overlayKey, some, i)), new Pair(Swipe.Companion.m839DownloWS4t8$default(0, SceneContainerArea.TopEdgeEndHalf.INSTANCE, 3), new UserActionResult.ShowOverlay(overlayKey, some, i))};
    }

    public static Pair[] singleShadeActions$default(int i) {
        boolean z = (i & 2) == 0;
        UserActionResult.ChangeScene changeSceneInvoke$default = UserActionResult.Companion.invoke$default(Scenes.Shade, null, 6);
        UserActionResult.ChangeScene changeSceneInvoke$default2 = UserActionResult.Companion.invoke$default(Scenes.QuickSettings, null, 6);
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listBuilderCreateListBuilder.add(new Pair(Swipe.Down, changeSceneInvoke$default));
        listBuilderCreateListBuilder.add(new Pair(Swipe.Companion.m839DownloWS4t8$default(2, null, 6), changeSceneInvoke$default));
        Edge edge = Edge.Top;
        Swipe swipeM839DownloWS4t8$default = Swipe.Companion.m839DownloWS4t8$default(1, edge, 2);
        if (!z) {
            changeSceneInvoke$default = changeSceneInvoke$default2;
        }
        listBuilderCreateListBuilder.add(new Pair(swipeM839DownloWS4t8$default, changeSceneInvoke$default));
        listBuilderCreateListBuilder.add(new Pair(Swipe.Companion.m839DownloWS4t8$default(2, edge, 2), changeSceneInvoke$default2));
        return (Pair[]) listBuilderCreateListBuilder.build().toArray(new Pair[0]);
    }

    public static final Pair[] splitShadeActions() {
        UserActionResult.ChangeScene changeSceneInvoke$default = UserActionResult.Companion.invoke$default(Scenes.Shade, TransitionKeys.ToSplitShade, 4);
        Pair pair = new Pair(Swipe.Down, changeSceneInvoke$default);
        Pair pair2 = new Pair(Swipe.Companion.m839DownloWS4t8$default(2, null, 6), changeSceneInvoke$default);
        Edge edge = Edge.Top;
        return new Pair[]{pair, pair2, new Pair(Swipe.Companion.m839DownloWS4t8$default(1, edge, 2), changeSceneInvoke$default), new Pair(Swipe.Companion.m839DownloWS4t8$default(2, edge, 2), changeSceneInvoke$default)};
    }
}
