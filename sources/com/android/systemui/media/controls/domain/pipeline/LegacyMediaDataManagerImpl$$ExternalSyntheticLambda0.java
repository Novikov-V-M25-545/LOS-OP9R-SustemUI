package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.PlaybackState;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LegacyMediaDataManagerImpl f$0;

    public /* synthetic */ LegacyMediaDataManagerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                legacyMediaDataManagerImpl.setInactive(((Boolean) obj2).booleanValue(), str, false);
                break;
            default:
                PlaybackState playbackState = (PlaybackState) obj2;
                MediaData mediaData = (MediaData) legacyMediaDataManagerImpl.mediaEntries.get(str);
                if (mediaData != null) {
                    ExecutorImpl executorImpl = legacyMediaDataManagerImpl.backgroundExecutor;
                    LegacyMediaDataManagerImpl$updateState$1$1 legacyMediaDataManagerImpl$updateState$1$1 = new LegacyMediaDataManagerImpl$updateState$1$1();
                    legacyMediaDataManagerImpl$updateState$1$1.$it = mediaData;
                    legacyMediaDataManagerImpl$updateState$1$1.this$0 = legacyMediaDataManagerImpl;
                    legacyMediaDataManagerImpl$updateState$1$1.$state = playbackState;
                    legacyMediaDataManagerImpl$updateState$1$1.$key = str;
                    VarHandle.storeStoreFence();
                    executorImpl.execute(legacyMediaDataManagerImpl$updateState$1$1);
                }
                break;
        }
        return unit;
    }
}
