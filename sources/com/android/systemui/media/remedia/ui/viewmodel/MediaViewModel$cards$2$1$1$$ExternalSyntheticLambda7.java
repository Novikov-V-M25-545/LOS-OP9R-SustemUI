package com.android.systemui.media.remedia.ui.viewmodel;

import androidx.compose.ui.geometry.Offset;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0;
import com.android.systemui.media.remedia.domain.model.MediaOutputDeviceModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                MediaViewModel mediaViewModel = this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) this.f$1;
                long j = ((Offset) obj).packedValue;
                if (Math.abs(Float.intBitsToFloat((int) (j >> 32))) >= Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) && !mediaViewModel.falsingSystem.falsingManager.isFalseTouch(18)) {
                    mediaViewModel.interactor.repository.seek(mediaInteractorImpl$toMediaSessionModel$1.$dataModel.instanceId, MathKt.roundToLong(mediaViewModel.seekProgress$delegate.getFloatValue() * mediaInteractorImpl$toMediaSessionModel$1.$dataModel.durationMs));
                }
                mediaViewModel.isScrubbing$delegate.setValue(Boolean.FALSE);
                break;
            case 1:
                MediaViewModel mediaViewModel2 = this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$12 = (MediaInteractorImpl$toMediaSessionModel$1) this.f$1;
                Expandable expandable = (Expandable) obj;
                int i2 = 1;
                if (!mediaViewModel2.falsingSystem.falsingManager.isFalseTap(1)) {
                    MediaDataModel mediaDataModel = mediaInteractorImpl$toMediaSessionModel$12.$dataModel;
                    MediaInteractorImpl mediaInteractorImpl = mediaInteractorImpl$toMediaSessionModel$12.this$0;
                    MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0 = new MediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0(i2);
                    mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$1 = mediaDataModel;
                    mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.f$0 = mediaInteractorImpl;
                    VarHandle.storeStoreFence();
                    mediaInteractorImpl$toMediaSessionModel$1$$ExternalSyntheticLambda0.invoke(expandable);
                }
                break;
            case 2:
                MediaViewModel mediaViewModel3 = this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$13 = (MediaInteractorImpl$toMediaSessionModel$1) this.f$1;
                Expandable expandable2 = (Expandable) obj;
                if (!mediaViewModel3.falsingSystem.falsingManager.isFalseTap(2)) {
                    mediaInteractorImpl$toMediaSessionModel$13.getOutputDevice().onClick.invoke(expandable2);
                }
                break;
            default:
                MediaViewModel mediaViewModel4 = this.f$0;
                MediaOutputDeviceModel mediaOutputDeviceModel = (MediaOutputDeviceModel) this.f$1;
                Expandable expandable3 = (Expandable) obj;
                if (!mediaViewModel4.falsingSystem.falsingManager.isFalseTap(2)) {
                    mediaOutputDeviceModel.onClick.invoke(expandable3);
                }
                break;
        }
        return unit;
    }
}
