package com.android.systemui.screenshot.appclips;

import com.google.common.base.Function;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda4 implements Function {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ Set f$1;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        AppClipsViewModel appClipsViewModel = this.f$0;
        Set set = this.f$1;
        appClipsViewModel.getClass();
        Stream stream = ((List) obj).stream();
        AppClipsViewModel$$ExternalSyntheticLambda7 appClipsViewModel$$ExternalSyntheticLambda7 = new AppClipsViewModel$$ExternalSyntheticLambda7();
        appClipsViewModel$$ExternalSyntheticLambda7.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda7.f$1 = set;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream.filter(appClipsViewModel$$ExternalSyntheticLambda7);
        AppClipsViewModel$$ExternalSyntheticLambda8 appClipsViewModel$$ExternalSyntheticLambda8 = new AppClipsViewModel$$ExternalSyntheticLambda8(0);
        appClipsViewModel$$ExternalSyntheticLambda8.f$0 = appClipsViewModel;
        VarHandle.storeStoreFence();
        Stream map = streamFilter.map(appClipsViewModel$$ExternalSyntheticLambda8);
        AppClipsViewModel$$ExternalSyntheticLambda8 appClipsViewModel$$ExternalSyntheticLambda82 = new AppClipsViewModel$$ExternalSyntheticLambda8(1);
        appClipsViewModel$$ExternalSyntheticLambda82.f$0 = appClipsViewModel;
        VarHandle.storeStoreFence();
        return map.map(appClipsViewModel$$ExternalSyntheticLambda82).toList();
    }
}
