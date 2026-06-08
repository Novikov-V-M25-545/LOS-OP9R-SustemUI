package com.android.systemui.statusbar.ui.viewmodel;

import com.android.internal.view.AppearanceRegion;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ProducerScope producerScope = this.f$0;
        AppearanceRegion appearanceRegion = (AppearanceRegion) obj;
        switch (i) {
            case 0:
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(appearanceRegion);
                break;
            default:
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(appearanceRegion);
                break;
        }
        return Unit.INSTANCE;
    }
}
