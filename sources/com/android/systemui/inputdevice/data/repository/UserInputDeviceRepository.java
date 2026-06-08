package com.android.systemui.inputdevice.data.repository;

import com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl;
import com.android.systemui.touchpad.data.repository.TouchpadRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserInputDeviceRepository {
    public final Flow isAnyKeyboardConnectedForUser;
    public final Flow isAnyTouchpadConnectedForUser;
    public final UserInputDeviceRepository$special$$inlined$map$1 selectedUserId;

    public UserInputDeviceRepository(CoroutineDispatcher coroutineDispatcher, KeyboardRepositoryImpl keyboardRepositoryImpl, TouchpadRepositoryImpl touchpadRepositoryImpl, UserRepositoryImpl userRepositoryImpl) {
        ReadonlyStateFlow readonlyStateFlow = userRepositoryImpl.selectedUser;
        UserInputDeviceRepository$special$$inlined$map$1 userInputDeviceRepository$special$$inlined$map$1 = new UserInputDeviceRepository$special$$inlined$map$1(1);
        userInputDeviceRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        UserInputDeviceRepository$special$$inlined$map$1 userInputDeviceRepository$special$$inlined$map$12 = new UserInputDeviceRepository$special$$inlined$map$1(0);
        userInputDeviceRepository$special$$inlined$map$12.$this_unsafeTransform$inlined = userInputDeviceRepository$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.selectedUserId = userInputDeviceRepository$special$$inlined$map$12;
        this.isAnyKeyboardConnectedForUser = FlowKt.flowOn(FlowKt.flowCombine(keyboardRepositoryImpl.isAnyKeyboardConnected, userInputDeviceRepository$special$$inlined$map$12, new UserInputDeviceRepository$isAnyKeyboardConnectedForUser$1(3, null)), coroutineDispatcher);
        this.isAnyTouchpadConnectedForUser = FlowKt.flowOn(FlowKt.flowCombine(touchpadRepositoryImpl.isAnyTouchpadConnected, userInputDeviceRepository$special$$inlined$map$12, new UserInputDeviceRepository$isAnyTouchpadConnectedForUser$1(3, null)), coroutineDispatcher);
    }
}
