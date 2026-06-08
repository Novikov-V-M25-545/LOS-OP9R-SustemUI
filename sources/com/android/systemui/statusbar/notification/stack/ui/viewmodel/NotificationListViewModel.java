package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.os.Build;
import android.util.Log;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeStatusBarComponentsInteractor;
import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.UserSetupInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationListViewModel extends FlowDumperImpl {
    public final Lazy activeHeadsUpRowKeys$delegate;
    public final BundleOnboardingViewModel bundleOnboarding;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass145 emptyShadeViewModelFactory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass144 footerViewModelFactory;
    public final SafeFlow hasClearableAlertingNotifications;
    public final SafeFlow hasNonClearableSilentNotifications;
    public final Lazy hasPinnedHeadsUpRow$delegate;
    public final Lazy headsUpAnimationsEnabled$delegate;
    public final HeadsUpNotificationInteractor headsUpNotificationInteractor;
    public final HideListViewModel hideListViewModel;
    public final Flow isImportantForAccessibility;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isQsOverlayVisible;
    public final NotificationLoggerViewModel logger;
    public final MediaCarouselInteractor mediaCarouselInteractor;
    public final Lazy pinnedHeadsUpRowKeys$delegate;
    public final NotificationShelfViewModel shelf;
    public final Lazy shouldHideFooterView$delegate;
    public final Lazy shouldIncludeFooterView$delegate;
    public final Lazy shouldShowEmptyShadeView$delegate;
    public final Lazy shouldShowFooterView$delegate;
    public final SummarizationOnboardingViewModel summarizationOnboarding;
    public final Lazy topHeadsUpRow$delegate;
    public final ChannelFlowTransformLatest visibleStatusBarChips;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VisibilityChange {
        public static final /* synthetic */ VisibilityChange[] $VALUES;
        public static final VisibilityChange APPEAR_WITH_ANIMATION;
        public static final VisibilityChange DISAPPEAR_WITHOUT_ANIMATION;
        public static final VisibilityChange DISAPPEAR_WITH_ANIMATION;
        private final boolean canAnimate;
        private final boolean visible;

        static {
            VisibilityChange visibilityChange = new VisibilityChange(0, "DISAPPEAR_WITHOUT_ANIMATION", false, false);
            DISAPPEAR_WITHOUT_ANIMATION = visibilityChange;
            VisibilityChange visibilityChange2 = new VisibilityChange(1, "DISAPPEAR_WITH_ANIMATION", false, true);
            DISAPPEAR_WITH_ANIMATION = visibilityChange2;
            VisibilityChange visibilityChange3 = new VisibilityChange(2, "APPEAR_WITH_ANIMATION", true, true);
            APPEAR_WITH_ANIMATION = visibilityChange3;
            VisibilityChange[] visibilityChangeArr = {visibilityChange, visibilityChange2, visibilityChange3};
            $VALUES = visibilityChangeArr;
            EnumEntriesKt.enumEntries(visibilityChangeArr);
        }

        public VisibilityChange(int i, String str, boolean z, boolean z2) {
            this.visible = z;
            this.canAnimate = z2;
        }

        public static VisibilityChange valueOf(String str) {
            return (VisibilityChange) Enum.valueOf(VisibilityChange.class, str);
        }

        public static VisibilityChange[] values() {
            return (VisibilityChange[]) $VALUES.clone();
        }

        public final boolean getCanAnimate() {
            return this.canAnimate;
        }

        public final boolean getVisible() {
            return this.visible;
        }
    }

    public NotificationListViewModel(NotificationShelfViewModel notificationShelfViewModel, HideListViewModel hideListViewModel, ShadeStatusBarComponentsInteractor shadeStatusBarComponentsInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass144 anonymousClass144, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass145 anonymousClass145, BundleOnboardingViewModel bundleOnboardingViewModel, SummarizationOnboardingViewModel summarizationOnboardingViewModel, NotificationLoggerViewModel notificationLoggerViewModel, SceneInteractor sceneInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, NotificationStackInteractor notificationStackInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, MediaCarouselInteractor mediaCarouselInteractor, RemoteInputInteractor remoteInputInteractor, ShadeInteractor shadeInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, UserSetupInteractor userSetupInteractor, CoroutineDispatcher coroutineDispatcher, DumpManager dumpManager) {
        super(dumpManager);
        this.shelf = notificationShelfViewModel;
        this.hideListViewModel = hideListViewModel;
        this.footerViewModelFactory = anonymousClass144;
        this.emptyShadeViewModelFactory = anonymousClass145;
        this.bundleOnboarding = bundleOnboardingViewModel;
        this.summarizationOnboarding = summarizationOnboardingViewModel;
        this.logger = notificationLoggerViewModel;
        this.headsUpNotificationInteractor = headsUpNotificationInteractor;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        final int i = 3;
        this.isImportantForAccessibility = FlowKt.flowOn(dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.flowCombine(activeNotificationsInteractor.areAnyNotificationsPresent, notificationStackInteractor.isShowingOnLockscreen, new NotificationListViewModel$isImportantForAccessibility$1(3, null))), "isImportantForAccessibility"), coroutineDispatcher);
        this.isQsOverlayVisible = FlowKt.flowOf(Boolean.FALSE);
        NotificationListViewModel$$ExternalSyntheticLambda0 notificationListViewModel$$ExternalSyntheticLambda0 = new NotificationListViewModel$$ExternalSyntheticLambda0();
        notificationListViewModel$$ExternalSyntheticLambda0.f$0 = this;
        notificationListViewModel$$ExternalSyntheticLambda0.f$1 = activeNotificationsInteractor;
        notificationListViewModel$$ExternalSyntheticLambda0.f$2 = shadeInteractor;
        notificationListViewModel$$ExternalSyntheticLambda0.f$3 = shadeModeInteractorImpl;
        notificationListViewModel$$ExternalSyntheticLambda0.f$4 = notificationStackInteractor;
        notificationListViewModel$$ExternalSyntheticLambda0.f$5 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.shouldShowEmptyShadeView$delegate = LazyKt__LazyJVMKt.lazy(notificationListViewModel$$ExternalSyntheticLambda0);
        NotificationListViewModel$$ExternalSyntheticLambda1 notificationListViewModel$$ExternalSyntheticLambda1 = new NotificationListViewModel$$ExternalSyntheticLambda1();
        notificationListViewModel$$ExternalSyntheticLambda1.f$0 = this;
        notificationListViewModel$$ExternalSyntheticLambda1.f$1 = shadeInteractor;
        notificationListViewModel$$ExternalSyntheticLambda1.f$2 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.shouldHideFooterView$delegate = LazyKt__LazyJVMKt.lazy(notificationListViewModel$$ExternalSyntheticLambda1);
        NotificationListViewModel$$ExternalSyntheticLambda2 notificationListViewModel$$ExternalSyntheticLambda2 = new NotificationListViewModel$$ExternalSyntheticLambda2();
        notificationListViewModel$$ExternalSyntheticLambda2.f$0 = this;
        notificationListViewModel$$ExternalSyntheticLambda2.f$1 = activeNotificationsInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$2 = userSetupInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$3 = notificationStackInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$4 = shadeInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$5 = remoteInputInteractor;
        notificationListViewModel$$ExternalSyntheticLambda2.f$6 = coroutineDispatcher;
        VarHandle.storeStoreFence();
        this.shouldIncludeFooterView$delegate = LazyKt__LazyJVMKt.lazy(notificationListViewModel$$ExternalSyntheticLambda2);
        final int i2 = 0;
        Function0 function0 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 3:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 4:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.shouldShowFooterView$delegate = LazyKt__LazyJVMKt.lazy(function0);
        this.hasClearableAlertingNotifications = (SafeFlow) dumpWhileCollecting(activeNotificationsInteractor.hasClearableAlertingNotifications, "hasClearableAlertingNotifications");
        this.hasNonClearableSilentNotifications = (SafeFlow) dumpWhileCollecting(activeNotificationsInteractor.hasNonClearableSilentNotifications, "hasNonClearableSilentNotifications");
        final int i3 = 1;
        Function0 function02 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 3:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 4:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.topHeadsUpRow$delegate = LazyKt__LazyJVMKt.lazy(function02);
        final int i4 = 2;
        Function0 function03 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 3:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 4:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.activeHeadsUpRowKeys$delegate = LazyKt__LazyJVMKt.lazy(function03);
        Function0 function04 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 3:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 4:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.pinnedHeadsUpRowKeys$delegate = LazyKt__LazyJVMKt.lazy(function04);
        final int i5 = 4;
        Function0 function05 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 3:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 4:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.headsUpAnimationsEnabled$delegate = LazyKt__LazyJVMKt.lazy(function05);
        final int i6 = 5;
        Function0 function06 = new Function0() { // from class: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 3:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    case 4:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        break;
                }
                return FlowKt.flowOf(Boolean.FALSE);
            }
        };
        VarHandle.storeStoreFence();
        this.hasPinnedHeadsUpRow$delegate = LazyKt__LazyJVMKt.lazy(function06);
        this.visibleStatusBarChips = FlowKt.transformLatest(shadeStatusBarComponentsInteractor.ongoingActivityChipsViewModel, new NotificationListViewModel$special$$inlined$flatMapLatest$1(3, null));
    }
}
