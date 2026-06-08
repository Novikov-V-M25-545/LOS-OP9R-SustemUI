package com.android.systemui.wallpapers.domain.interactor;

import android.util.Log;
import android.view.Display;
import android.view.DisplayInfo;
import com.android.keyguard.KeyguardDisplayManager;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ DisplayWallpaperPresentationInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1(DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = displayWallpaperPresentationInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1 displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1 = new DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1(this.this$0, (Continuation) obj3);
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.Z$0 = zBooleanValue;
        displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.Z$1 = zBooleanValue2;
        return displayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsLoggable = Log.isLoggable("WallpaperPresentation", 3);
        DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl = this.this$0;
        if (zIsLoggable) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Display ", displayWallpaperPresentationInteractorImpl.display.getDisplayId(), " - isKeyguardShowing: ", z, ", isDeviceProvisioned: ");
            sbM.append(z2);
            Log.println(3, "WallpaperPresentation", sbM.toString());
        }
        if (z2) {
            return z ? ((KeyguardDisplayManager) this.this$0.keyguardDisplayManager.get()).isKeyguardShowable(this.this$0.display) ? DisplayWallpaperPresentationInteractor.WallpaperPresentationType.KEYGUARD : DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE : DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE;
        }
        Display display = this.this$0.display;
        if (display.getDisplayId() != 0) {
            DisplayInfo displayInfo = new DisplayInfo();
            display.getDisplayInfo(displayInfo);
            if ((displayInfo.flags & 4) != 4) {
                return DisplayWallpaperPresentationInteractor.WallpaperPresentationType.PROVISIONING;
            }
        }
        return DisplayWallpaperPresentationInteractor.WallpaperPresentationType.NONE;
    }
}
