package com.android.systemui.statusbar.notification.collection.render;

import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.notifications.ui.composable.row.BundleHeader$Scenes;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.android.systemui.util.time.impl.SystemClockImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleBarnKt$HeaderComposeViewContent$1$1$1$1 implements View.OnClickListener {
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ BundleHeaderViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SceneKey sceneKey;
        BundleHeaderViewModel bundleHeaderViewModel = this.$viewModel;
        BundleInteractor bundleInteractor = bundleHeaderViewModel.interactor;
        BundleInteractor bundleInteractor2 = bundleHeaderViewModel.interactor;
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = (MutableSceneTransitionLayoutState) bundleInteractor.repository.state$delegate.getValue();
        SceneKey currentScene = mutableSceneTransitionLayoutState != null ? ((MutableSceneTransitionLayoutStateImpl) mutableSceneTransitionLayoutState).getCurrentScene() : null;
        SceneKey sceneKey2 = BundleHeader$Scenes.Collapsed;
        if (Intrinsics.areEqual(currentScene, sceneKey2)) {
            sceneKey = BundleHeader$Scenes.Expanded;
        } else {
            if (!Intrinsics.areEqual(currentScene, BundleHeader$Scenes.Expanded)) {
                if (currentScene != null) {
                    throw new IllegalStateException("Unknown Scene.");
                }
                MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState2 = (MutableSceneTransitionLayoutState) bundleInteractor2.repository.state$delegate.getValue();
                Log.e("BundleHeaderViewModel", "Unexpected scene: " + (mutableSceneTransitionLayoutState2 != null ? ((MutableSceneTransitionLayoutStateImpl) mutableSceneTransitionLayoutState2).getCurrentScene() : null));
                ExpandableNotificationRow expandableNotificationRow = this.$row;
                expandableNotificationRow.mExpandClickListener.onClick(expandableNotificationRow);
            }
            sceneKey = sceneKey2;
        }
        BundleRepository bundleRepository = bundleInteractor2.repository;
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState3 = (MutableSceneTransitionLayoutState) bundleRepository.state$delegate.getValue();
        if (mutableSceneTransitionLayoutState3 != null) {
            CoroutineScope coroutineScope = bundleInteractor2.composeScope;
            coroutineScope.getClass();
            MutableSceneTransitionLayoutState.setTargetScene$default(mutableSceneTransitionLayoutState3, sceneKey, coroutineScope);
        }
        if (Intrinsics.areEqual(sceneKey, sceneKey2)) {
            ((SystemClockImpl) bundleInteractor2.systemClock).getClass();
            bundleRepository.lastCollapseTime$delegate.setValue(Long.valueOf(SystemClock.uptimeMillis()));
        }
        ExpandableNotificationRow expandableNotificationRow2 = this.$row;
        expandableNotificationRow2.mExpandClickListener.onClick(expandableNotificationRow2);
    }
}
