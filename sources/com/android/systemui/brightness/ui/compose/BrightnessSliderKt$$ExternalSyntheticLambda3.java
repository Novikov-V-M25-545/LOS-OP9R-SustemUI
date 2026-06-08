package com.android.systemui.brightness.ui.compose;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import androidx.compose.runtime.MutableState;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ MutableState f$2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.database.ContentObserver, com.android.systemui.brightness.ui.compose.BrightnessSliderKt$BrightnessSlider$2$1$observer$1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                final ContentResolver contentResolver = (ContentResolver) this.f$0;
                final Context context = (Context) this.f$1;
                final MutableState mutableState = this.f$2;
                ?? r12 = new ContentObserver() { // from class: com.android.systemui.brightness.ui.compose.BrightnessSliderKt$BrightnessSlider$2$1$observer$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null);
                    }

                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z) {
                        Executor mainExecutor = context.getMainExecutor();
                        ContentResolver contentResolver2 = contentResolver;
                        MutableState mutableState2 = mutableState;
                        BrightnessSliderKt$BrightnessSlider$2$1$observer$1$onChange$1 brightnessSliderKt$BrightnessSlider$2$1$observer$1$onChange$1 = new BrightnessSliderKt$BrightnessSlider$2$1$observer$1$onChange$1();
                        brightnessSliderKt$BrightnessSlider$2$1$observer$1$onChange$1.$cr = contentResolver2;
                        brightnessSliderKt$BrightnessSlider$2$1$observer$1$onChange$1.$showAutoBrightness$delegate = mutableState2;
                        VarHandle.storeStoreFence();
                        mainExecutor.execute(brightnessSliderKt$BrightnessSlider$2$1$observer$1$onChange$1);
                    }
                };
                contentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.Secure.CONTENT_URI, "qs_show_auto_brightness"), false, r12, -1);
                BrightnessSliderKt$BrightnessSlider$lambda$20$lambda$19$$inlined$onDispose$1 brightnessSliderKt$BrightnessSlider$lambda$20$lambda$19$$inlined$onDispose$1 = new BrightnessSliderKt$BrightnessSlider$lambda$20$lambda$19$$inlined$onDispose$1();
                brightnessSliderKt$BrightnessSlider$lambda$20$lambda$19$$inlined$onDispose$1.$cr$inlined = contentResolver;
                brightnessSliderKt$BrightnessSlider$lambda$20$lambda$19$$inlined$onDispose$1.$observer$inlined = r12;
                VarHandle.storeStoreFence();
                break;
            case 1:
                BrightnessSliderViewModel brightnessSliderViewModel = (BrightnessSliderViewModel) this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                MutableState mutableState2 = this.f$2;
                int iIntValue = ((Integer) obj).intValue();
                if (brightnessSliderViewModel.supportsMirroring) {
                    ((BrightnessMirrorShowingInteractor) brightnessSliderViewModel.brightnessMirrorShowingInteractorLazy.get()).setMirrorShowing(true);
                }
                mutableState2.setValue(Boolean.TRUE);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new BrightnessSliderKt$BrightnessSliderContainer$4$5$1$1(brightnessSliderViewModel, iIntValue, null), 7);
                break;
            default:
                BrightnessSliderViewModel brightnessSliderViewModel2 = (BrightnessSliderViewModel) this.f$0;
                CoroutineScope coroutineScope2 = (CoroutineScope) this.f$1;
                MutableState mutableState3 = this.f$2;
                int iIntValue2 = ((Integer) obj).intValue();
                if (brightnessSliderViewModel2.supportsMirroring) {
                    ((BrightnessMirrorShowingInteractor) brightnessSliderViewModel2.brightnessMirrorShowingInteractorLazy.get()).setMirrorShowing(false);
                }
                mutableState3.setValue(Boolean.FALSE);
                CoroutineTracingKt.launchTraced$default(coroutineScope2, null, null, null, new BrightnessSliderKt$BrightnessSliderContainer$4$6$1$1(brightnessSliderViewModel2, iIntValue2, null), 7);
                break;
        }
        return unit;
    }
}
