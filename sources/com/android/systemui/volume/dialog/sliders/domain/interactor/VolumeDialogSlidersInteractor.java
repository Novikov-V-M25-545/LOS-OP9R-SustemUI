package com.android.systemui.volume.dialog.sliders.domain.interactor;

import android.content.pm.PackageManager;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSlidersInteractor {
    public final PackageManager packageManager;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 sliders;
    public final StreamsSorter streamsSorter;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StreamsSorter implements Comparator {
        public List priorityPredicates;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return getPriority((VolumeDialogStreamModel) obj) - getPriority((VolumeDialogStreamModel) obj2);
        }

        public final int getPriority(VolumeDialogStreamModel volumeDialogStreamModel) {
            Iterator it = this.priorityPredicates.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((Boolean) ((Function1) it.next()).invoke(volumeDialogStreamModel)).booleanValue()) {
                    break;
                }
                i++;
            }
            return i >= 0 ? i : volumeDialogStreamModel.stream;
        }
    }

    public VolumeDialogSlidersInteractor(VolumeDialogStateInteractor volumeDialogStateInteractor, PackageManager packageManager, CoroutineScope coroutineScope) {
        this.packageManager = packageManager;
        StreamsSorter streamsSorter = new StreamsSorter();
        final int i = 0;
        final int i2 = 1;
        final int i3 = 2;
        final int i4 = 3;
        final int i5 = 4;
        final int i6 = 5;
        final int i7 = 6;
        final int i8 = 7;
        streamsSorter.priorityPredicates = Arrays.asList(new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i2) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i3) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i4) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i5) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i6) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i7) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }, new Function1() { // from class: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor$StreamsSorter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
                switch (i8) {
                    case 0:
                        z = volumeDialogStreamModel.isActive;
                        break;
                    case 1:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 3);
                    case 2:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 10);
                    case 3:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 2);
                    case 4:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 5);
                    case 5:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 0);
                    case 6:
                        return Boolean.valueOf(volumeDialogStreamModel.stream == 1);
                    default:
                        z = volumeDialogStreamModel.isDynamic;
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        VarHandle.storeStoreFence();
        this.streamsSorter = streamsSorter;
        ReadonlyStateFlow readonlyStateFlow = volumeDialogStateInteractor.volumeDialogState;
        VolumeDialogSlidersInteractor$special$$inlined$map$2 volumeDialogSlidersInteractor$special$$inlined$map$2 = new VolumeDialogSlidersInteractor$special$$inlined$map$2(i2);
        volumeDialogSlidersInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        VolumeDialogSlidersInteractor$special$$inlined$map$1 volumeDialogSlidersInteractor$special$$inlined$map$1 = new VolumeDialogSlidersInteractor$special$$inlined$map$1();
        volumeDialogSlidersInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = volumeDialogSlidersInteractor$special$$inlined$map$2;
        volumeDialogSlidersInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        VolumeDialogSlidersInteractor$sliders$3 volumeDialogSlidersInteractor$sliders$3 = new VolumeDialogSlidersInteractor$sliders$3(3, null);
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1(i3);
        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.$this_unsafeTransform$inlined = volumeDialogSlidersInteractor$special$$inlined$map$1;
        flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.$action$inlined = volumeDialogSlidersInteractor$sliders$3;
        VarHandle.storeStoreFence();
        VolumeDialogSlidersInteractor$special$$inlined$map$2 volumeDialogSlidersInteractor$special$$inlined$map$22 = new VolumeDialogSlidersInteractor$special$$inlined$map$2(i);
        volumeDialogSlidersInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
        VarHandle.storeStoreFence();
        this.sliders = FlowKt.filterNotNull(FlowKt.stateIn(volumeDialogSlidersInteractor$special$$inlined$map$22, coroutineScope, SharingStarted.Companion.Eagerly, null));
    }
}
