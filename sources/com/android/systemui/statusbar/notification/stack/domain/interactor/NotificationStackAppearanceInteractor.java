package com.android.systemui.statusbar.notification.stack.domain.interactor;

import androidx.compose.ui.Alignment;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.stack.data.repository.NotificationPlaceholderRepository;
import com.android.systemui.statusbar.notification.stack.data.repository.NotificationViewHeightRepository;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationStackAppearanceInteractor {
    public final ReadonlyStateFlow alphaForBrightnessMirror;
    public final ReadonlyStateFlow alphaForLockscreenFadeIn;
    public final ReadonlyStateFlow constrainedAvailableSpace;
    public final ReadonlyStateFlow isCurrentGestureExpandingNotif;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isExpandingFromHeadsUp;
    public final ReadonlyStateFlow notificationShadeScrimBounds;
    public final ReadonlyStateFlow notificationStackHorizontalAlignment;
    public final NotificationPlaceholderRepository placeholderRepository;
    public final Flow shadeScrimRounding;
    public final ReadonlyStateFlow shadeScrollState;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 shouldCloseGuts;
    public final ReadonlyStateFlow syntheticScroll;
    public final NotificationViewHeightRepository viewHeightRepository;

    public NotificationStackAppearanceInteractor(CoroutineScope coroutineScope, NotificationViewHeightRepository notificationViewHeightRepository, NotificationPlaceholderRepository notificationPlaceholderRepository, SceneInteractor sceneInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, DesktopInteractor desktopInteractor) {
        this.viewHeightRepository = notificationViewHeightRepository;
        this.placeholderRepository = notificationPlaceholderRepository;
        this.notificationShadeScrimBounds = new ReadonlyStateFlow(notificationPlaceholderRepository.notificationShadeScrimBounds);
        this.notificationStackHorizontalAlignment = FlowKt.stateIn(FlowKt.flowCombine(shadeModeInteractorImpl.shadeMode, shadeModeInteractorImpl.isFullWidthShade, new NotificationStackAppearanceInteractor$notificationStackHorizontalAlignment$1(desktopInteractor, null)), coroutineScope, SharingStarted.Companion.Eagerly, Alignment.Companion.getCenterHorizontally());
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Boolean.FALSE);
        this.isExpandingFromHeadsUp = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        this.shadeScrimRounding = FlowKt.distinctUntilChanged(FlowKt.flowCombine(shadeModeInteractorImpl.shadeMode, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, new NotificationStackAppearanceInteractor$shadeScrimRounding$1(3, null)));
        this.alphaForBrightnessMirror = new ReadonlyStateFlow(notificationPlaceholderRepository.alphaForBrightnessMirror);
        this.alphaForLockscreenFadeIn = new ReadonlyStateFlow(notificationPlaceholderRepository.alphaForLockscreenFadeIn);
        this.constrainedAvailableSpace = new ReadonlyStateFlow(notificationPlaceholderRepository.constrainedAvailableSpace);
        this.shadeScrollState = new ReadonlyStateFlow(notificationPlaceholderRepository.shadeScrollState);
        this.syntheticScroll = new ReadonlyStateFlow(notificationViewHeightRepository.syntheticScroll);
        this.isCurrentGestureExpandingNotif = new ReadonlyStateFlow(notificationViewHeightRepository.isCurrentGestureExpandingNotification);
        this.shouldCloseGuts = FlowKt.flowCombine(sceneInteractor.isSceneContainerUserInputOngoing, notificationViewHeightRepository.isCurrentGestureInGuts, new NotificationStackAppearanceInteractor$shouldCloseGuts$1(3, null));
    }
}
