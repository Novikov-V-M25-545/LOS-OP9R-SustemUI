package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ MediaInteractorImpl$toMediaSessionModel$1 f$1;

    public /* synthetic */ MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        switch (i) {
            case 0:
                MediaViewModel mediaViewModel = this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = this.f$1;
                MediaFalsingSystemImpl mediaFalsingSystemImpl = mediaViewModel.falsingSystem;
                MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0 = new MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0(i2);
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$0 = mediaViewModel;
                mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.f$1 = mediaInteractorImpl$toMediaSessionModel$1;
                VarHandle.storeStoreFence();
                if (!mediaFalsingSystemImpl.falsingManager.isFalseTap(1)) {
                    mediaViewModel$cards$2$1$1$$ExternalSyntheticLambda0.invoke();
                }
                break;
            default:
                MediaViewModel mediaViewModel2 = this.f$0;
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$12 = this.f$1;
                MediaInteractorImpl mediaInteractorImpl = mediaViewModel2.interactor;
                InstanceId instanceId = mediaInteractorImpl$toMediaSessionModel$12.$dataModel.instanceId;
                MediaDataProcessor mediaDataProcessor = mediaInteractorImpl.mediaDataProcessor;
                Map map = (Map) mediaDataProcessor.mediaDataRepository.mediaEntries.$$delegate_0.getValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (Intrinsics.areEqual(((MediaData) entry.getValue()).instanceId, instanceId)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    mediaDataProcessor.dismissMediaData((String) CollectionsKt.first(linkedHashMap.keySet()), 334L, true);
                }
                mediaViewModel2.isGutsVisible$delegate.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
