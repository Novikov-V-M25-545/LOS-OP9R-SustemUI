package com.android.settingslib.widget;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BannerMessagePreferenceGroup$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BannerMessagePreferenceGroup f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BannerMessagePreferenceGroup bannerMessagePreferenceGroup = this.f$0;
        bannerMessagePreferenceGroup.isExpanded = !bannerMessagePreferenceGroup.isExpanded;
        bannerMessagePreferenceGroup.updateExpandCollapsePreference();
        bannerMessagePreferenceGroup.updateChildrenVisibility$1();
        return Unit.INSTANCE;
    }
}
