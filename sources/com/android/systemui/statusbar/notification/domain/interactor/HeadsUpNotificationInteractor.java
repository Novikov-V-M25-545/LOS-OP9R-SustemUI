package com.android.systemui.statusbar.notification.domain.interactor;

import android.os.Build;
import android.util.Log;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpNotificationInteractor {
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 canShowHeadsUp;
    public final HeadsUpNotificationInteractor$special$$inlined$map$1 hasPinnedRows;
    public final HeadsUpManagerImpl headsUpRepository;
    public final Lazy isHeadsUpOrAnimatingAway$delegate;
    public final Flow statusBarHeadsUpState;
    public final HeadsUpNotificationInteractor$special$$inlined$map$1 statusBarHeadsUpStatus;
    public final StateFlowImpl topHeadsUpRow;
    public final Flow topHeadsUpRowIfPinned;
    public final ChannelFlowTransformLatest topPinnedState;

    public HeadsUpNotificationInteractor(HeadsUpManagerImpl headsUpManagerImpl, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, NotificationsKeyguardInteractor notificationsKeyguardInteractor, ShadeInteractor shadeInteractor) {
        this.headsUpRepository = headsUpManagerImpl;
        StateFlowImpl stateFlowImpl = headsUpManagerImpl.mTopHeadsUpRow;
        this.topHeadsUpRow = stateFlowImpl;
        final int i = 3;
        this.topHeadsUpRowIfPinned = FlowKt.distinctUntilChanged(FlowKt.transformLatest(stateFlowImpl, new HeadsUpNotificationInteractor$special$$inlined$flatMapLatest$1(3, null)));
        final int i2 = 0;
        Function0 function0 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        LazyKt__LazyJVMKt.lazy(function0);
        final int i3 = 1;
        Function0 function02 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        LazyKt__LazyJVMKt.lazy(function02);
        final int i4 = 2;
        Function0 function03 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        LazyKt__LazyJVMKt.lazy(function03);
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(headsUpManagerImpl.mHeadsUpNotificationRows, new HeadsUpNotificationInteractor$special$$inlined$flatMapLatest$2(3, null));
        this.topPinnedState = channelFlowTransformLatestTransformLatest;
        HeadsUpNotificationInteractor$special$$inlined$map$1 headsUpNotificationInteractor$special$$inlined$map$1 = new HeadsUpNotificationInteractor$special$$inlined$map$1(i2);
        headsUpNotificationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        this.hasPinnedRows = headsUpNotificationInteractor$special$$inlined$map$1;
        Function0 function04 = new Function0() { // from class: com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 1:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    case 2:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(EmptySet.INSTANCE);
                    default:
                        if (Log.isLoggable("RefactorFlagAssert", 7)) {
                            Log.wtf("RefactorFlagAssert", "New code path expects SceneContainerFlag to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects SceneContainerFlag to be enabled.") : null);
                        } else if (Log.isLoggable("RefactorFlag", 5)) {
                            Log.w("RefactorFlag", "New code path expects SceneContainerFlag to be enabled.");
                        }
                        return FlowKt.flowOf(Boolean.FALSE);
                }
            }
        };
        VarHandle.storeStoreFence();
        this.isHeadsUpOrAnimatingAway$delegate = LazyKt__LazyJVMKt.lazy(function04);
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(deviceEntryFaceAuthInteractor.isBypassEnabled(), ((ShadeInteractorImpl) shadeInteractor).isShadeFullyCollapsed, keyguardTransitionInteractor.currentKeyguardState, notificationsKeyguardInteractor.areNotificationsFullyHidden, new HeadsUpNotificationInteractor$canShowHeadsUp$1(5, null));
        this.canShowHeadsUp = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowCombine(channelFlowTransformLatestTransformLatest, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, new HeadsUpNotificationInteractor$statusBarHeadsUpState$1(3, null)));
        this.statusBarHeadsUpState = flowDistinctUntilChanged;
        HeadsUpNotificationInteractor$special$$inlined$map$1 headsUpNotificationInteractor$special$$inlined$map$12 = new HeadsUpNotificationInteractor$special$$inlined$map$1(i3);
        headsUpNotificationInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.statusBarHeadsUpStatus = headsUpNotificationInteractor$special$$inlined$map$12;
    }
}
