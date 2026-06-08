package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import android.media.RouteListingPreference;
import java.util.HashMap;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RouterInfoMediaManager$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RouterInfoMediaManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) obj;
                boolean z = RouterInfoMediaManager.DEBUG;
                ((HashMap) obj2).put(mediaRoute2Info.getId(), mediaRoute2Info);
                break;
            case 1:
                MediaRoute2Info mediaRoute2Info2 = (MediaRoute2Info) obj;
                boolean z2 = RouterInfoMediaManager.DEBUG;
                ((HashMap) obj2).put(mediaRoute2Info2.getId(), mediaRoute2Info2);
                break;
            case 2:
                MediaRoute2Info mediaRoute2Info3 = (MediaRoute2Info) obj;
                boolean z3 = RouterInfoMediaManager.DEBUG;
                ((HashMap) obj2).put(mediaRoute2Info3.getId(), mediaRoute2Info3);
                break;
            default:
                RouterInfoMediaManager.m904$r8$lambda$bdUge6a33rUpw_zfcHZzIAeTs((RouterInfoMediaManager) obj2, (RouteListingPreference) obj);
                break;
        }
    }
}
