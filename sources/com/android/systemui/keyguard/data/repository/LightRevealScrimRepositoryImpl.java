package com.android.systemui.keyguard.data.repository;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import androidx.core.animation.ValueAnimator;
import com.android.keyguard.logging.ScrimLogger;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.statusbar.CircleReveal;
import com.android.systemui.statusbar.PowerButtonReveal;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LightRevealScrimRepositoryImpl {
    public static final String TAG;
    public final SysuiColorExtractor colorExtractor;
    public final Context context;
    public final LightRevealScrimRepositoryImpl$special$$inlined$map$1 faceRevealEffect;
    public final LightRevealScrimRepositoryImpl$special$$inlined$map$1 fingerprintRevealEffect;
    public final ChannelFlowTransformLatest nonBiometricRevealEffect;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 powerButtonRevealEffect;
    public final CallbackFlowBuilder revealAmount;
    public final ValueAnimator revealAmountAnimator;
    public final Flow revealEffect;
    public final ScrimLogger scrimLogger;
    public final LightRevealScrimRepositoryImpl$special$$inlined$map$1 tapRevealEffect;
    public final ReadonlyStateFlow useDarkWallpaperScrim;
    public final StateFlowImpl wallpaperSupportsAmbientMode;
    public Boolean willBeOrIsRevealed;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(LightRevealScrimRepositoryImpl.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public LightRevealScrimRepositoryImpl(KeyguardRepositoryImpl keyguardRepositoryImpl, Context context, PowerRepositoryImpl powerRepositoryImpl, ScrimLogger scrimLogger, SysuiColorExtractor sysuiColorExtractor, CoroutineScope coroutineScope) {
        this.context = context;
        this.scrimLogger = scrimLogger;
        this.colorExtractor = sysuiColorExtractor;
        this.powerButtonRevealEffect = FlowKt.flowOf(new PowerButtonReveal(context.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y)));
        ReadonlyStateFlow readonlyStateFlow = keyguardRepositoryImpl.lastDozeTapToWakePosition;
        LightRevealScrimRepositoryImpl$special$$inlined$map$1 lightRevealScrimRepositoryImpl$special$$inlined$map$1 = new LightRevealScrimRepositoryImpl$special$$inlined$map$1(0);
        lightRevealScrimRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        lightRevealScrimRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.tapRevealEffect = lightRevealScrimRepositoryImpl$special$$inlined$map$1;
        Flow flow = keyguardRepositoryImpl.fingerprintSensorLocation;
        LightRevealScrimRepositoryImpl$special$$inlined$map$1 lightRevealScrimRepositoryImpl$special$$inlined$map$12 = new LightRevealScrimRepositoryImpl$special$$inlined$map$1(2);
        lightRevealScrimRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flow;
        lightRevealScrimRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.fingerprintRevealEffect = lightRevealScrimRepositoryImpl$special$$inlined$map$12;
        ReadonlyStateFlow readonlyStateFlow2 = keyguardRepositoryImpl.faceSensorLocation;
        LightRevealScrimRepositoryImpl$special$$inlined$map$1 lightRevealScrimRepositoryImpl$special$$inlined$map$13 = new LightRevealScrimRepositoryImpl$special$$inlined$map$1(1);
        lightRevealScrimRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = readonlyStateFlow2;
        lightRevealScrimRepositoryImpl$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceRevealEffect = lightRevealScrimRepositoryImpl$special$$inlined$map$13;
        this.nonBiometricRevealEffect = FlowKt.transformLatest(powerRepositoryImpl.wakefulness, new LightRevealScrimRepositoryImpl$special$$inlined$flatMapLatest$1(this, null));
        this.revealAmountAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        Boolean bool = Boolean.FALSE;
        this.wallpaperSupportsAmbientMode = StateFlowKt.MutableStateFlow(bool);
        this.useDarkWallpaperScrim = FlowKt.stateIn(FlowKt.callbackFlow(new LightRevealScrimRepositoryImpl$useDarkWallpaperScrim$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, bool);
        this.revealAmount = FlowKt.callbackFlow(new LightRevealScrimRepositoryImpl$revealAmount$1(this, null));
        this.revealEffect = FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardRepositoryImpl.biometricUnlockState, new LightRevealScrimRepositoryImpl$special$$inlined$flatMapLatest$2(this, null)));
    }

    public static final CircleReveal access$constructCircleRevealFromPoint(LightRevealScrimRepositoryImpl lightRevealScrimRepositoryImpl, Point point) {
        Display display = lightRevealScrimRepositoryImpl.context.getDisplay();
        if (display == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i = point.x;
        return new CircleReveal(i, point.y, Math.max(Math.max(i, display.getWidth() - point.x), Math.max(point.y, display.getHeight() - point.y)));
    }
}
