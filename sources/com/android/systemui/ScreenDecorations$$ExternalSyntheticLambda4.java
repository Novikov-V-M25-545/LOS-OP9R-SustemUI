package com.android.systemui;

import android.util.Size;
import com.android.systemui.decor.DebugRoundedCornerDelegate;
import com.android.systemui.decor.DebugRoundedCornerModel;
import com.android.systemui.decor.RoundedCornerSubCommand;
import com.android.systemui.decor.ScreenDecorCommand;
import com.android.systemui.statusbar.commandline.OptionalSubCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda4 {
    public /* synthetic */ ScreenDecorations f$0;

    public final void onExecute(ScreenDecorCommand screenDecorCommand) {
        DebugRoundedCornerModel roundedCornerDebugModel;
        OptionalSubCommand optionalSubCommand = screenDecorCommand.roundedBottom$delegate;
        OptionalSubCommand optionalSubCommand2 = screenDecorCommand.roundedTop$delegate;
        ScreenDecorations screenDecorations = this.f$0;
        DelayableExecutor delayableExecutor = screenDecorations.mExecutor;
        SingleArgParamOptional singleArgParamOptional = screenDecorCommand.debug$delegate;
        KProperty[] kPropertyArr = ScreenDecorCommand.$$delegatedProperties;
        int i = 0;
        if (((Boolean) singleArgParamOptional.getValue(screenDecorCommand, kPropertyArr[0])) != null && !((Boolean) singleArgParamOptional.getValue(screenDecorCommand, kPropertyArr[0])).booleanValue()) {
            screenDecorations.setDebug(false);
            return;
        }
        int i2 = 1;
        screenDecorations.setDebug(true);
        if (screenDecorCommand.getColor() != null) {
            screenDecorations.mDebugColor = screenDecorCommand.getColor().intValue();
            ScreenDecorations$$ExternalSyntheticLambda11 screenDecorations$$ExternalSyntheticLambda11 = new ScreenDecorations$$ExternalSyntheticLambda11(i);
            screenDecorations$$ExternalSyntheticLambda11.f$0 = screenDecorations;
            screenDecorations$$ExternalSyntheticLambda11.f$1 = screenDecorCommand;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda11);
        }
        KProperty kProperty = kPropertyArr[2];
        DebugRoundedCornerModel roundedCornerDebugModel2 = null;
        if (((RoundedCornerSubCommand) optionalSubCommand2.getValue()) != null) {
            KProperty kProperty2 = kPropertyArr[2];
            roundedCornerDebugModel = ((RoundedCornerSubCommand) optionalSubCommand2.getValue()).toRoundedCornerDebugModel();
        } else {
            roundedCornerDebugModel = null;
        }
        KProperty kProperty3 = kPropertyArr[3];
        if (((RoundedCornerSubCommand) optionalSubCommand.getValue()) != null) {
            KProperty kProperty4 = kPropertyArr[3];
            roundedCornerDebugModel2 = ((RoundedCornerSubCommand) optionalSubCommand.getValue()).toRoundedCornerDebugModel();
        }
        if (roundedCornerDebugModel != null || roundedCornerDebugModel2 != null) {
            DebugRoundedCornerDelegate debugRoundedCornerDelegate = screenDecorations.mDebugRoundedCornerDelegate;
            if (roundedCornerDebugModel != null) {
                debugRoundedCornerDelegate.hasTop = true;
                debugRoundedCornerDelegate.topRoundedDrawable = roundedCornerDebugModel.toPathDrawable(debugRoundedCornerDelegate.paint);
                debugRoundedCornerDelegate.topRoundedSize = new Size(roundedCornerDebugModel.width, roundedCornerDebugModel.height);
            }
            if (roundedCornerDebugModel2 != null) {
                debugRoundedCornerDelegate.hasBottom = true;
                debugRoundedCornerDelegate.bottomRoundedDrawable = roundedCornerDebugModel2.toPathDrawable(debugRoundedCornerDelegate.paint);
                debugRoundedCornerDelegate.bottomRoundedSize = new Size(roundedCornerDebugModel2.width, roundedCornerDebugModel2.height);
            } else {
                debugRoundedCornerDelegate.getClass();
            }
            ScreenDecorations$$ExternalSyntheticLambda1 screenDecorations$$ExternalSyntheticLambda1 = new ScreenDecorations$$ExternalSyntheticLambda1(1);
            screenDecorations$$ExternalSyntheticLambda1.f$0 = screenDecorations;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda1);
        }
        if (((Integer) screenDecorCommand.faceAuthScreen$delegate.getValue(screenDecorCommand, kPropertyArr[4])) != null) {
            ScreenDecorations$$ExternalSyntheticLambda11 screenDecorations$$ExternalSyntheticLambda112 = new ScreenDecorations$$ExternalSyntheticLambda11(i2);
            screenDecorations$$ExternalSyntheticLambda112.f$0 = screenDecorations;
            screenDecorations$$ExternalSyntheticLambda112.f$1 = screenDecorCommand;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(screenDecorations$$ExternalSyntheticLambda112);
        }
    }
}
