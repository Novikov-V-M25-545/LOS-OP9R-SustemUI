package com.android.settingslib.media;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SuggestedDeviceManager$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SuggestedDeviceManager f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SuggestedDeviceManager suggestedDeviceManager = this.f$0;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        suggestedDeviceManager.getClass();
        if (!suggestedDeviceManager.isCurrentSuggestion(((SuggestedDeviceState) obj).suggestedDeviceInfo)) {
            Log.w("SuggestedDeviceManager", "onSuggestedDeviceConnectionFinished. Suggestion got changed.");
        } else if (!zBooleanValue) {
            suggestedDeviceManager.overrideSuggestedStateWithExpiration(3, 10000L);
        }
        return Unit.INSTANCE;
    }
}
