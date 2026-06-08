package com.android.settingslib.volume.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AudioRepositoryImpl$mode$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AudioRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AudioRepositoryImpl$mode$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AudioRepositoryImpl audioRepositoryImpl = this.f$0;
                audioRepositoryImpl.audioManager.removeOnModeChangedListener((AudioRepositoryImpl$mode$1$listener$1) this.f$1);
                break;
            case 1:
                AudioRepositoryImpl audioRepositoryImpl2 = this.f$0;
                audioRepositoryImpl2.audioManager.removeOnCommunicationDeviceChangedListener((AudioRepositoryImpl$communicationDevice$1$listener$1) this.f$1);
                break;
            default:
                AudioRepositoryImpl audioRepositoryImpl3 = this.f$0;
                audioRepositoryImpl3.contentResolver.unregisterContentObserver((AudioRepositoryImpl$volumeSettingChanges$1$observer$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
