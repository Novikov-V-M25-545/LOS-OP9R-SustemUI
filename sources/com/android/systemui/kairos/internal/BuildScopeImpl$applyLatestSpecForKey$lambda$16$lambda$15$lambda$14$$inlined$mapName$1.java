package com.android.systemui.kairos.internal;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1 implements Function0 {
    public /* synthetic */ Object $k$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData $this_mapName;
    public /* synthetic */ BuildScopeImpl $this_run$inlined;

    public /* synthetic */ BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) ((FullNameTag) this.$this_mapName).name.getValue();
                Object obj = this.$k$inlined;
                long epoch = this.$this_run$inlined.getEpoch();
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("[key=");
                sb.append(obj);
                sb.append(", epoch=");
                return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(epoch, ", init=true]", sb);
            default:
                String str2 = (String) ((FullNameTag) this.$this_mapName).name.getValue();
                Object obj2 = this.$k$inlined;
                long epoch2 = this.$this_run$inlined.getEpoch();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append("[key=");
                sb2.append(obj2);
                sb2.append(", epoch=");
                return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(epoch2, ", init = false]", sb2);
        }
    }
}
