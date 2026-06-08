package com.android.systemui.screenshot;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultScreenshotActionsProvider f$0;

    public /* synthetic */ DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DefaultScreenshotActionsProvider defaultScreenshotActionsProvider = this.f$0;
        switch (i) {
            case 0:
                Reflection.getOrCreateKotlinClass(defaultScreenshotActionsProvider.getClass()).getSimpleName();
                defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_PREVIEW_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
                defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$1$2(defaultScreenshotActionsProvider, null));
                break;
            case 1:
                Reflection.getOrCreateKotlinClass(defaultScreenshotActionsProvider.getClass()).getSimpleName();
                defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SHARE_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
                defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$2$2(defaultScreenshotActionsProvider, null));
                break;
            case 2:
                Reflection.getOrCreateKotlinClass(defaultScreenshotActionsProvider.getClass()).getSimpleName();
                defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_EDIT_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
                defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$3$2(defaultScreenshotActionsProvider, null));
                break;
            case 3:
                Reflection.getOrCreateKotlinClass(defaultScreenshotActionsProvider.getClass()).getSimpleName();
                defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_DELETE_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
                defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$4$2(defaultScreenshotActionsProvider, null));
                break;
            default:
                ScreenshotController$onScrollButtonClicked$1 screenshotController$onScrollButtonClicked$1 = defaultScreenshotActionsProvider.onScrollClick;
                if (screenshotController$onScrollButtonClicked$1 != null) {
                    screenshotController$onScrollButtonClicked$1.run();
                }
                return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
