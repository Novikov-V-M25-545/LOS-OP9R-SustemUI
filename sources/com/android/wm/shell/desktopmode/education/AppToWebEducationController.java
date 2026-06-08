package com.android.wm.shell.desktopmode.education;

import android.content.Context;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebEducationController {
    public final AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository;
    public final AppToWebEducationFilter appToWebEducationFilter;
    public final HandlerContext backgroundDispatcher;
    public final Context context;
    public final DecorThemeUtil decorThemeUtil;
    public final WindowDecorCaptionRepository windowDecorCaptionRepository;
    public final DesktopWindowingEducationPromoController windowingEducationViewController;

    public AppToWebEducationController(Context context, AppToWebEducationFilter appToWebEducationFilter, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationPromoController desktopWindowingEducationPromoController, CoroutineScope coroutineScope, HandlerContext handlerContext, DesktopState desktopState) {
        this.context = context;
        this.appToWebEducationFilter = appToWebEducationFilter;
        this.appToWebEducationDatastoreRepository = appToWebEducationDatastoreRepository;
        this.windowDecorCaptionRepository = windowDecorCaptionRepository;
        this.windowingEducationViewController = desktopWindowingEducationPromoController;
        this.backgroundDispatcher = handlerContext;
        this.decorThemeUtil = new DecorThemeUtil(context);
        if (desktopState.canEnterDesktopMode() && DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_APP_TO_WEB_EDUCATION_INTEGRATION.isTrue() && DesktopExperienceFlags.ENABLE_APP_TO_WEB_EDUCATION_ANIMATION.isTrue()) {
            BuildersKt.launch$default(coroutineScope, null, null, new AppToWebEducationController$1$1(this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AppToWebEducationController$1$2(this, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$isFeatureUsed(com.android.wm.shell.desktopmode.education.AppToWebEducationController r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1
            if (r0 == 0) goto L16
            r0 = r5
            com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1 r0 = (com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1 r0 = new com.android.wm.shell.desktopmode.education.AppToWebEducationController$isFeatureUsed$1
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L42
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository r4 = r4.appToWebEducationDatastoreRepository
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 r4 = r4.dataStoreFlow
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r0, r4)
            if (r5 != r1) goto L42
            return r1
        L42:
            com.android.wm.shell.desktopmode.education.data.WindowingEducationProto r5 = (com.android.wm.shell.desktopmode.education.data.WindowingEducationProto) r5
            boolean r4 = r5.hasFeatureUsedTimestampMillis()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationController.access$isFeatureUsed(com.android.wm.shell.desktopmode.education.AppToWebEducationController, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
