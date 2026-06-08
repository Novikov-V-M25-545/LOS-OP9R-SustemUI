package com.android.systemui.bluetooth.qsdialog;

import android.content.Intent;
import android.os.Bundle;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceItemActionInteractorImpl implements DeviceItemActionInteractor {
    public final CoroutineDispatcher backgroundDispatcher;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl$onActionIconClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        final /* synthetic */ Function1 $onIntent;
        int label;
        final /* synthetic */ DeviceItemActionInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceItem deviceItem, DeviceItemActionInteractorImpl deviceItemActionInteractorImpl, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.this$0 = deviceItemActionInteractorImpl;
            this.$onIntent = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$deviceItem, this.this$0, this.$onIntent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceItem deviceItem = this.$deviceItem;
            CachedBluetoothDevice cachedBluetoothDevice = deviceItem.cachedBluetoothDevice;
            DeviceItemActionInteractorImpl deviceItemActionInteractorImpl = this.this$0;
            Function1 function1 = this.$onIntent;
            int iOrdinal = deviceItem.type.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1 || iOrdinal == 2) {
                    throw new IllegalArgumentException("Invalid device type: " + deviceItem.type);
                }
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.DEVICE_GEAR_CLICKED);
            Intent intent = new Intent("com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS");
            Bundle bundle = new Bundle();
            bundle.putString("device_address", deviceItem.cachedBluetoothDevice.mDevice.getAddress());
            intent.putExtra(":settings:show_fragment_args", bundle);
            function1.invoke(intent);
            return cachedBluetoothDevice;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl$onClick$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06032 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        int label;
        final /* synthetic */ DeviceItemActionInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06032(DeviceItem deviceItem, DeviceItemActionInteractorImpl deviceItemActionInteractorImpl, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.this$0 = deviceItemActionInteractorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C06032(this.$deviceItem, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06032) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceItem deviceItem = this.$deviceItem;
            CachedBluetoothDevice cachedBluetoothDevice = deviceItem.cachedBluetoothDevice;
            DeviceItemActionInteractorImpl deviceItemActionInteractorImpl = this.this$0;
            int iOrdinal = deviceItem.type.ordinal();
            if (iOrdinal == 0) {
                cachedBluetoothDevice.disconnect();
                deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.ACTIVE_DEVICE_DISCONNECT);
                return cachedBluetoothDevice;
            }
            if (iOrdinal != 1 && iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        cachedBluetoothDevice.disconnect();
                        deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.CONNECTED_OTHER_DEVICE_DISCONNECT);
                        return cachedBluetoothDevice;
                    }
                    if (iOrdinal != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cachedBluetoothDevice.connect$1();
                    deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.SAVED_DEVICE_CONNECT);
                    return cachedBluetoothDevice;
                }
                cachedBluetoothDevice.setActive();
                deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.CONNECTED_DEVICE_SET_ACTIVE);
            }
            return cachedBluetoothDevice;
        }
    }

    public DeviceItemActionInteractorImpl(CoroutineDispatcher coroutineDispatcher, UiEventLogger uiEventLogger) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.uiEventLogger = uiEventLogger;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public final Object onActionIconClick(DeviceItem deviceItem, Function1 function1, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(deviceItem, this, function1, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public final Object onClick(DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C06032(deviceItem, this, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
