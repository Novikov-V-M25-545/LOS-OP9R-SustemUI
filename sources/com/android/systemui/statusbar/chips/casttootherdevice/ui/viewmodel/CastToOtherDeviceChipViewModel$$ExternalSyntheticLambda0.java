package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import android.content.Context;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.view.EndCastScreenToOtherDeviceDialogDelegate;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.view.EndGenericCastToOtherDeviceDialogDelegate;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CastToOtherDeviceChipViewModel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel = this.f$0;
                ProjectionChipModel.Projecting projecting = (ProjectionChipModel.Projecting) this.f$1;
                EndMediaProjectionDialogHelper endMediaProjectionDialogHelper = castToOtherDeviceChipViewModel.endMediaProjectionDialogHelper;
                CastToOtherDeviceChipViewModel$createCastScreenToOtherDeviceDialogDelegate$1 castToOtherDeviceChipViewModel$createCastScreenToOtherDeviceDialogDelegate$1 = new CastToOtherDeviceChipViewModel$createCastScreenToOtherDeviceDialogDelegate$1(0, castToOtherDeviceChipViewModel, CastToOtherDeviceChipViewModel.class, "stopProjectingFromDialog", "stopProjectingFromDialog()V", 0);
                EndCastScreenToOtherDeviceDialogDelegate endCastScreenToOtherDeviceDialogDelegate = new EndCastScreenToOtherDeviceDialogDelegate();
                endCastScreenToOtherDeviceDialogDelegate.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
                endCastScreenToOtherDeviceDialogDelegate.context = (Context) obj;
                endCastScreenToOtherDeviceDialogDelegate.stopAction = castToOtherDeviceChipViewModel$createCastScreenToOtherDeviceDialogDelegate$1;
                endCastScreenToOtherDeviceDialogDelegate.state = projecting;
                VarHandle.storeStoreFence();
                return endCastScreenToOtherDeviceDialogDelegate;
            default:
                CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel2 = this.f$0;
                String str = (String) this.f$1;
                EndMediaProjectionDialogHelper endMediaProjectionDialogHelper2 = castToOtherDeviceChipViewModel2.endMediaProjectionDialogHelper;
                CastToOtherDeviceChipViewModel$createGenericCastToOtherDeviceDialogDelegate$1 castToOtherDeviceChipViewModel$createGenericCastToOtherDeviceDialogDelegate$1 = new CastToOtherDeviceChipViewModel$createGenericCastToOtherDeviceDialogDelegate$1(0, castToOtherDeviceChipViewModel2, CastToOtherDeviceChipViewModel.class, "stopMediaRouterCastingFromDialog", "stopMediaRouterCastingFromDialog()V", 0);
                EndGenericCastToOtherDeviceDialogDelegate endGenericCastToOtherDeviceDialogDelegate = new EndGenericCastToOtherDeviceDialogDelegate();
                endGenericCastToOtherDeviceDialogDelegate.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper2;
                endGenericCastToOtherDeviceDialogDelegate.context = (Context) obj;
                endGenericCastToOtherDeviceDialogDelegate.deviceName = str;
                endGenericCastToOtherDeviceDialogDelegate.stopAction = castToOtherDeviceChipViewModel$createGenericCastToOtherDeviceDialogDelegate$1;
                VarHandle.storeStoreFence();
                return endGenericCastToOtherDeviceDialogDelegate;
        }
    }
}
