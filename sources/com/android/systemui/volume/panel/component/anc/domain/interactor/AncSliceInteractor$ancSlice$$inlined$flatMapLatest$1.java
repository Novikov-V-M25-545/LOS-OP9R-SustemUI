package com.android.systemui.volume.panel.component.anc.domain.interactor;

import android.bluetooth.BluetoothDevice;
import android.net.Uri;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.systemui.slice.SliceViewManagerExtKt;
import com.android.systemui.volume.domain.model.AudioOutputDevice;
import com.android.systemui.volume.panel.component.anc.data.repository.AncSliceRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AncSliceInteractor$ancSlice$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ boolean $hideLabel$inlined;
    final /* synthetic */ boolean $isCollapsed$inlined;
    final /* synthetic */ int $width$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AncSliceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AncSliceInteractor$ancSlice$$inlined$flatMapLatest$1(Continuation continuation, AncSliceInteractor ancSliceInteractor, int i, boolean z, boolean z2) {
        super(3, continuation);
        this.this$0 = ancSliceInteractor;
        this.$width$inlined = i;
        this.$isCollapsed$inlined = z;
        this.$hideLabel$inlined = z2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AncSliceInteractor$ancSlice$$inlined$flatMapLatest$1 ancSliceInteractor$ancSlice$$inlined$flatMapLatest$1 = new AncSliceInteractor$ancSlice$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$width$inlined, this.$isCollapsed$inlined, this.$hideLabel$inlined);
        ancSliceInteractor$ancSlice$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        ancSliceInteractor$ancSlice$$inlined$flatMapLatest$1.L$1 = obj2;
        return ancSliceInteractor$ancSlice$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        Uri uri;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AudioOutputDevice audioOutputDevice = (AudioOutputDevice) obj2;
            if (audioOutputDevice instanceof AudioOutputDevice.Bluetooth) {
                AncSliceRepositoryImpl ancSliceRepositoryImpl = this.this$0.ancSliceRepository;
                BluetoothDevice bluetoothDevice = ((AudioOutputDevice.Bluetooth) audioOutputDevice).cachedBluetoothDevice.mDevice;
                int i2 = this.$width$inlined;
                boolean z = this.$isCollapsed$inlined;
                boolean z2 = this.$hideLabel$inlined;
                ancSliceRepositoryImpl.getClass();
                String fastPairCustomizedField = BluetoothUtils.getFastPairCustomizedField(bluetoothDevice, "HEARABLE_CONTROL_SLICE_WITH_WIDTH");
                if (fastPairCustomizedField == null || fastPairCustomizedField.length() == 0) {
                    uri = null;
                } else {
                    uri = Uri.parse(fastPairCustomizedField + i2 + "&version=2&is_collapsed=" + z + "&hide_label=" + z2);
                }
                Flow flowFlowOf2 = uri == null ? FlowKt.flowOf(null) : FlowKt.flowOn(SliceViewManagerExtKt.sliceForUri(ancSliceRepositoryImpl.sliceViewManager, uri), ancSliceRepositoryImpl.mainCoroutineContext);
                AncSliceInteractor ancSliceInteractor = this.this$0;
                AncSliceInteractor$ancSlice$lambda$3$$inlined$filter$1 ancSliceInteractor$ancSlice$lambda$3$$inlined$filter$1 = new AncSliceInteractor$ancSlice$lambda$3$$inlined$filter$1();
                ancSliceInteractor$ancSlice$lambda$3$$inlined$filter$1.$this_unsafeTransform$inlined = flowFlowOf2;
                ancSliceInteractor$ancSlice$lambda$3$$inlined$filter$1.this$0 = ancSliceInteractor;
                VarHandle.storeStoreFence();
                flowFlowOf = ancSliceInteractor$ancSlice$lambda$3$$inlined$filter$1;
            } else {
                flowFlowOf = FlowKt.flowOf(null);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
