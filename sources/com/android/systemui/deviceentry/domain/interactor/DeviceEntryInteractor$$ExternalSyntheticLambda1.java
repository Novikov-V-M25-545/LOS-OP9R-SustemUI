package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.deviceentry.data.repository.DeviceEntryRepositoryImpl;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceEntryInteractor$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeviceEntryInteractor f$0;

    public /* synthetic */ DeviceEntryInteractor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        int i2 = 1;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        int i3 = 0;
        DeviceEntryInteractor deviceEntryInteractor = this.f$0;
        switch (i) {
            case 0:
                StateFlow stateFlow = ((SceneInteractor) deviceEntryInteractor.sceneInteractor.get()).currentScene;
                DeviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1 deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1 = new DeviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1(i2);
                deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(LatestConflatedKt.mapLatestConflated(deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1, new DeviceEntryInteractor$isDeviceEnteredDirectly$2$2(deviceEntryInteractor, null)), deviceEntryInteractor.applicationScope, startedEagerly, Boolean.FALSE);
            case 1:
                StateFlow stateFlow2 = (StateFlow) deviceEntryInteractor.isDeviceEnteredDirectly$delegate.getValue();
                ReadonlyStateFlow readonlyStateFlow = ((SceneBackInteractor) deviceEntryInteractor.sceneBackInteractor.get()).backStack;
                DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 = new DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1(i2);
                deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(FlowKt.distinctUntilChanged(deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1), null);
                DeviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1 deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$12 = new DeviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1(2);
                deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$12.$this_unsafeTransform$inlined = safeFlowPairwise;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.flowCombine(stateFlow2, deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$12, new DeviceEntryInteractor$isDeviceEntered$2$3(3, null)), (TableLogBuffer) deviceEntryInteractor.tableLogBuffer.get(), "", "isDeviceEntered", false), deviceEntryInteractor.applicationScope, startedEagerly, Boolean.FALSE);
            case 2:
                return FlowKt.onStart(((DeviceEntryRepositoryImpl) deviceEntryInteractor.repository.get()).isLockscreenEnabled, new DeviceEntryInteractor$isLockscreenEnabled$2$1(deviceEntryInteractor, null));
            case 3:
                SafeFlow safeFlow = ((AuthenticationInteractor) deviceEntryInteractor.authenticationInteractor.get()).authenticationMethod;
                DeviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1 deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$13 = new DeviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$1(i3);
                deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$13.$this_unsafeTransform$inlined = safeFlow;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.combine(deviceEntryInteractor$canSwipeToEnter_delegate$lambda$9$$inlined$map$13, (Flow) deviceEntryInteractor.isLockscreenEnabled$delegate.getValue(), ((DeviceUnlockedInteractor) deviceEntryInteractor.deviceUnlockedInteractor.get()).deviceUnlockStatus, deviceEntryInteractor.isDeviceEntered(), new DeviceEntryInteractor$canSwipeToEnter$2$2(5, null)), (TableLogBuffer) deviceEntryInteractor.tableLogBuffer.get(), "", "canSwipeToEnter", false), deviceEntryInteractor.applicationScope, startedEagerly, null);
            default:
                Lazy lazy = deviceEntryInteractor.deviceUnlockedInteractor;
                ReadonlyStateFlow readonlyStateFlow2 = ((DeviceUnlockedInteractor) lazy.get()).deviceUnlockStatus;
                DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1 deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$12 = new DeviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$1(i3);
                deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(deviceEntryInteractor$isUnlocked_delegate$lambda$1$$inlined$map$12, deviceEntryInteractor.applicationScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((DeviceUnlockStatus) ((DeviceUnlockedInteractor) lazy.get()).deviceUnlockStatus.$$delegate_0.getValue()).isUnlocked));
        }
    }
}
