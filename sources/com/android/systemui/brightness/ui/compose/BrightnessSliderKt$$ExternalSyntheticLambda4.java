package com.android.systemui.brightness.ui.compose;

import android.view.MotionEvent;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.AnnotatedString;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BrightnessSliderKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                AnnotatedString annotatedString = new AnnotatedString((String) obj2);
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                ((SemanticsConfiguration) obj).set(SemanticsProperties.Text, Collections.singletonList(annotatedString));
                return Unit.INSTANCE;
            case 1:
                BrightnessSliderKt$BrightnessSliderContainer$lambda$61$lambda$60$$inlined$onDispose$1 brightnessSliderKt$BrightnessSliderContainer$lambda$61$lambda$60$$inlined$onDispose$1 = new BrightnessSliderKt$BrightnessSliderContainer$lambda$61$lambda$60$$inlined$onDispose$1();
                brightnessSliderKt$BrightnessSliderContainer$lambda$61$lambda$60$$inlined$onDispose$1.$viewModel$inlined = (BrightnessSliderViewModel) obj2;
                VarHandle.storeStoreFence();
                return brightnessSliderKt$BrightnessSliderContainer$lambda$61$lambda$60$$inlined$onDispose$1;
            default:
                BrightnessSliderViewModel brightnessSliderViewModel = (BrightnessSliderViewModel) obj2;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    brightnessSliderViewModel.falsingInteractor.manager.isFalseTouch(10);
                }
                return Boolean.FALSE;
        }
    }
}
