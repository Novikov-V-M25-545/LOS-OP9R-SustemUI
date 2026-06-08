package com.android.systemui.volume.panel.component.mediaoutput.data.repository;

import android.content.Context;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.InfoMediaManager;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.volume.data.repository.LocalMediaRepositoryImpl;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl;
import com.android.systemui.media.controls.util.LocalMediaManagerFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalMediaRepositoryFactoryImpl {
    public CoroutineContext backgroundCoroutineContext;
    public AudioManagerEventsReceiverImpl eventsReceiver;
    public LocalMediaManagerFactory localMediaManagerFactory;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.mediaoutput.data.repository.LocalMediaRepositoryFactoryImpl$create$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineScope $coroutineScope;
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, CoroutineScope coroutineScope, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$coroutineScope = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LocalMediaRepositoryFactoryImpl.this.new AnonymousClass2(this.$packageName, this.$coroutineScope, continuation);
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
            LocalMediaRepositoryFactoryImpl localMediaRepositoryFactoryImpl = LocalMediaRepositoryFactoryImpl.this;
            AudioManagerEventsReceiverImpl audioManagerEventsReceiverImpl = localMediaRepositoryFactoryImpl.eventsReceiver;
            LocalMediaManagerFactory localMediaManagerFactory = localMediaRepositoryFactoryImpl.localMediaManagerFactory;
            String str = this.$packageName;
            Context context = localMediaManagerFactory.context;
            LocalBluetoothManager localBluetoothManager = localMediaManagerFactory.localBluetoothManager;
            return new LocalMediaRepositoryImpl(audioManagerEventsReceiverImpl, new LocalMediaManager(localMediaManagerFactory.context, localBluetoothManager, InfoMediaManager.createInstance(context, str, null, localBluetoothManager, null)), this.$coroutineScope);
        }
    }

    public final Object create(String str, CoroutineScope coroutineScope, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(str, coroutineScope, null), continuation);
    }
}
