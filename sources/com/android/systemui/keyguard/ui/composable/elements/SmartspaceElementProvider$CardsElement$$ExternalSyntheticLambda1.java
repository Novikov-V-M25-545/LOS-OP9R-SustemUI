package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmartspaceElementProvider f$0;

    public /* synthetic */ SmartspaceElementProvider$CardsElement$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SmartspaceElementProvider smartspaceElementProvider = this.f$0;
        switch (i) {
            case 0:
                View viewBuildAndConnectView = smartspaceElementProvider.smartspaceController.buildAndConnectView((Context) obj);
                viewBuildAndConnectView.getClass();
                smartspaceElementProvider.keyguardUnlockAnimationController.lockscreenSmartspace = viewBuildAndConnectView;
                return viewBuildAndConnectView;
            default:
                if (Intrinsics.areEqual(smartspaceElementProvider.keyguardUnlockAnimationController.lockscreenSmartspace, (View) obj)) {
                    smartspaceElementProvider.keyguardUnlockAnimationController.lockscreenSmartspace = null;
                }
                return Unit.INSTANCE;
        }
    }
}
