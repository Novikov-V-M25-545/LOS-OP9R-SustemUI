package com.android.systemui.screencapture.record.smallscreen.ui;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.screencapture.record.smallscreen.player.ui.compose.VideoPlayer;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmallScreenPostRecordingActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final PostRecordSnackbarDialogs postRecordSnackbarDialogs;
    public final SystemUIDialogFactory systemUIDialogFactory;
    public final VideoPlayer videoPlayer;
    public final PostRecordingViewModel.Factory viewModelFactory;

    public SmallScreenPostRecordingActivity(VideoPlayer videoPlayer, PostRecordingViewModel.Factory factory, PostRecordSnackbarDialogs postRecordSnackbarDialogs, SystemUIDialogFactory systemUIDialogFactory) {
        this.videoPlayer = videoPlayer;
        this.viewModelFactory = factory;
        this.postRecordSnackbarDialogs = postRecordSnackbarDialogs;
        this.systemUIDialogFactory = systemUIDialogFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0335  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Content(androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instruction units count: 1324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.Content(androidx.compose.runtime.Composer, int):void");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable$default(this);
        SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0 smallScreenPostRecordingActivity$$ExternalSyntheticLambda0 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0(0);
        smallScreenPostRecordingActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent$default(this, ComposableLambdaKt.composableLambdaInstance(-561472439, true, smallScreenPostRecordingActivity$$ExternalSyntheticLambda0));
    }
}
