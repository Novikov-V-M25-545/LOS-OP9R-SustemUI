package com.android.systemui.qs.composefragment.viewmodel;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.controls.ui.view.MediaHost$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentComposeViewModel$hydrateMediaSquishiness$3 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentComposeViewModel this$0;

    public /* synthetic */ QSFragmentComposeViewModel$hydrateMediaSquishiness$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                MediaHost.MediaHostStateHolder mediaHostStateHolder = this.this$0.qsMediaHost.state;
                if (!Float.valueOf(fFloatValue).equals(Float.valueOf(mediaHostStateHolder.squishFraction))) {
                    mediaHostStateHolder.squishFraction = fFloatValue;
                    MediaHost$$ExternalSyntheticLambda0 mediaHost$$ExternalSyntheticLambda0 = mediaHostStateHolder.changedListener;
                    if (mediaHost$$ExternalSyntheticLambda0 != null) {
                        mediaHost$$ExternalSyntheticLambda0.invoke();
                    }
                }
                break;
            case 1:
                QSFragmentComposeViewModelKt.access$applyDisappearParameters(this.this$0.qqsMediaHost, ((Boolean) obj).booleanValue());
                break;
            case 2:
                QSFragmentComposeViewModelKt.access$applyDisappearParameters(this.this$0.qsMediaHost, ((Boolean) obj).booleanValue());
                break;
            case 3:
                this.this$0.qqsMediaHost.setExpansion(((Number) obj).floatValue());
                break;
            default:
                ClockEventController$$ExternalSyntheticOutline0.m(((Number) obj).floatValue(), this.this$0.squishinessInteractor.repository._squishiness, (Object) null);
                break;
        }
        return Unit.INSTANCE;
    }
}
