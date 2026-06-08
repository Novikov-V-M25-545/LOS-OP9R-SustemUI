package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.FoldStateProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FoldStateRepositoryImpl$foldUpdate$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FoldStateRepositoryImpl f$0;
    public /* synthetic */ FoldStateProvider.FoldUpdatesListener f$1;

    public /* synthetic */ FoldStateRepositoryImpl$foldUpdate$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                FoldStateRepositoryImpl foldStateRepositoryImpl = this.f$0;
                ((DeviceFoldStateProvider) foldStateRepositoryImpl.foldStateProvider).removeCallback((FoldStateRepositoryImpl$foldUpdate$1$callback$1) this.f$1);
                break;
            default:
                FoldStateRepositoryImpl foldStateRepositoryImpl2 = this.f$0;
                ((DeviceFoldStateProvider) foldStateRepositoryImpl2.foldStateProvider).removeCallback((FoldStateRepositoryImpl$hingeAngle$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
