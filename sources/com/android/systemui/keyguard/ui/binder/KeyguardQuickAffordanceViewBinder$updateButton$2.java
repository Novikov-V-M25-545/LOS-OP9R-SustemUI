package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import android.widget.ImageView;
import androidx.core.animation.CycleInterpolator;
import androidx.core.animation.ObjectAnimator;
import androidx.core.animation.PropertyValuesHolder;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceHapticViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.wm.shell.R;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.time.Duration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceViewBinder$updateButton$2 implements View.OnClickListener {
    public /* synthetic */ KeyguardQuickAffordanceHapticViewModel $hapticsViewModel;
    public /* synthetic */ Function1 $messageDisplayer;
    public /* synthetic */ ImageView $view;
    public /* synthetic */ KeyguardQuickAffordanceViewModel $viewModel;
    public /* synthetic */ KeyguardQuickAffordanceViewBinder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Pair pair;
        this.$messageDisplayer.invoke(Integer.valueOf(R.string.keyguard_affordance_press_too_short));
        float dimensionPixelSize = this.$view.getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_shake_amplitude);
        ImageView imageView = this.$view;
        float f = 2;
        float[] fArr = {(-dimensionPixelSize) / f, dimensionPixelSize / f};
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(imageView);
        PropertyValuesHolder[] propertyValuesHolderArr = objectAnimator.mValues;
        if (propertyValuesHolderArr != null) {
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArr[0];
            String str = propertyValuesHolder.mPropertyName;
            propertyValuesHolder.mPropertyName = "translationX";
            objectAnimator.mValuesMap.remove(str);
            objectAnimator.mValuesMap.put("translationX", propertyValuesHolder);
        }
        objectAnimator.mPropertyName = "translationX";
        objectAnimator.mInitialized = false;
        objectAnimator.setFloatValues(fArr);
        objectAnimator.m799setDuration(Duration.m2659getInWholeMillisecondsimpl(KeyguardBottomAreaVibrations.ShakeAnimationDuration));
        float f2 = KeyguardBottomAreaVibrations.ShakeAnimationCycles;
        CycleInterpolator cycleInterpolator = new CycleInterpolator();
        cycleInterpolator.mCycles = f2;
        objectAnimator.mInterpolator = cycleInterpolator;
        ImageView imageView2 = this.$view;
        KeyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1 keyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1 = new KeyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1();
        keyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1.$view$inlined = imageView2;
        VarHandle.storeStoreFence();
        objectAnimator.addListener(keyguardQuickAffordanceViewBinder$updateButton$2$onClick$$inlined$doOnEnd$1);
        objectAnimator.start();
        MSDLPlayer mSDLPlayer = this.$hapticsViewModel.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.FAILURE;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
        KeyguardQuickAffordancesLogger keyguardQuickAffordancesLogger = this.this$0.logger;
        String str2 = this.$viewModel.configKey;
        if (str2 != null) {
            List listSplit$default = StringsKt.split$default(str2, new String[]{"::"}, 6);
            pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
        } else {
            pair = new Pair("", "");
        }
        String str3 = (String) pair.component1();
        String str4 = (String) pair.component2();
        LogBuffer logBuffer = keyguardQuickAffordancesLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardQuickAffordancesLogger", LogLevel.DEBUG, new KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str4;
        logMessageImpl.str2 = str3;
        logBuffer.commit(logMessageObtain);
    }
}
