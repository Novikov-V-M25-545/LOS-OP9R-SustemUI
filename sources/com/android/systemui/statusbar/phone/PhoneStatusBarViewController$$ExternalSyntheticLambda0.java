package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.ShadeController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarViewController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PhoneStatusBarViewController f$0;

    public /* synthetic */ PhoneStatusBarViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PhoneStatusBarViewController phoneStatusBarViewController = this.f$0;
        switch (i) {
            case 0:
                ShadeController shadeController = phoneStatusBarViewController.shadeController;
                if (phoneStatusBarViewController.shadeModeInteractor.isDualShade()) {
                    ((BaseShadeControllerImpl) shadeController).animateExpandQs$1();
                } else {
                    ((BaseShadeControllerImpl) shadeController).animateExpandShade();
                }
                return Unit.INSTANCE;
            case 1:
                ShadeController shadeController2 = phoneStatusBarViewController.shadeController;
                if (phoneStatusBarViewController.shadeModeInteractor.isDualShade()) {
                    ((BaseShadeControllerImpl) shadeController2).animateExpandQs$1();
                } else {
                    ((BaseShadeControllerImpl) shadeController2).animateExpandShade();
                }
                return Unit.INSTANCE;
            case 2:
                ((BaseShadeControllerImpl) phoneStatusBarViewController.shadeController).animateExpandShade();
                break;
            default:
                ((BaseShadeControllerImpl) phoneStatusBarViewController.shadeController).animateExpandShade();
                break;
        }
        return Unit.INSTANCE;
    }
}
