package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioSystem;
import android.util.Log;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AudioStreamSliderViewModel$toState$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $disabledMessage;
    final /* synthetic */ boolean $inAudioSharing;
    final /* synthetic */ boolean $isEnabled;
    final /* synthetic */ CachedBluetoothDevice $primaryDevice;
    final /* synthetic */ int $ringerMode;
    final /* synthetic */ AudioStreamModel $this_toState;
    int label;
    final /* synthetic */ AudioStreamSliderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioStreamSliderViewModel$toState$2(AudioStreamSliderViewModel audioStreamSliderViewModel, AudioStreamModel audioStreamModel, boolean z, CachedBluetoothDevice cachedBluetoothDevice, int i, boolean z2, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioStreamSliderViewModel;
        this.$this_toState = audioStreamModel;
        this.$inAudioSharing = z;
        this.$primaryDevice = cachedBluetoothDevice;
        this.$ringerMode = i;
        this.$isEnabled = z2;
        this.$disabledMessage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioStreamSliderViewModel$toState$2(this.this$0, this.$this_toState, this.$inAudioSharing, this.$primaryDevice, this.$ringerMode, this.$isEnabled, this.$disabledMessage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioStreamSliderViewModel$toState$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        String string2;
        SliderHapticFeedbackFilter sliderHapticFeedbackFilter;
        int i;
        int i2;
        String string3;
        String string4;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AudioStreamSliderViewModel audioStreamSliderViewModel = this.this$0;
        AudioStreamModel audioStreamModel = this.$this_toState;
        boolean z = this.$inAudioSharing;
        CachedBluetoothDevice cachedBluetoothDevice = this.$primaryDevice;
        audioStreamSliderViewModel.getClass();
        int i3 = audioStreamModel.audioStream;
        if (i3 != 3 || !z) {
            Integer num = (Integer) audioStreamSliderViewModel.labelsByStream.get(AudioStream.m919boximpl(i3));
            if (num == null || (string = audioStreamSliderViewModel.context.getString(num.intValue())) == null) {
                throw new IllegalStateException(("No label for the stream: " + AudioSystem.streamToString(audioStreamModel.audioStream)).toString());
            }
            string2 = string;
        } else if (cachedBluetoothDevice == null || (string2 = cachedBluetoothDevice.getName()) == null) {
            string2 = audioStreamSliderViewModel.context.getString(R.string.stream_music);
        }
        AudioStreamModel audioStreamModel2 = this.$this_toState;
        float f = audioStreamModel2.volume;
        this.this$0.getClass();
        int i4 = audioStreamModel2.minVolume;
        new IntRange(i4, audioStreamModel2.maxVolume, 1);
        float f2 = i4;
        AudioStreamSliderViewModel audioStreamSliderViewModel2 = this.this$0;
        AudioStreamModel audioStreamModel3 = this.$this_toState;
        audioStreamSliderViewModel2.getClass();
        ClosedFloatRange closedFloatRangeRangeTo = RangesKt.rangeTo(f2, new IntRange(audioStreamModel3.minVolume, audioStreamModel3.maxVolume, 1).last);
        AudioStreamSliderViewModel audioStreamSliderViewModel3 = this.this$0;
        AudioStreamModel audioStreamModel4 = this.$this_toState;
        int i5 = this.$ringerMode;
        audioStreamSliderViewModel3.getClass();
        int i6 = audioStreamModel4.audioStream;
        if (i6 == 2) {
            sliderHapticFeedbackFilter = new SliderHapticFeedbackFilter(1, false);
        } else if (i6 != 5) {
            sliderHapticFeedbackFilter = new SliderHapticFeedbackFilter(3, false);
        } else {
            sliderHapticFeedbackFilter = new SliderHapticFeedbackFilter(1, i5 != 1);
        }
        AudioStreamSliderViewModel audioStreamSliderViewModel4 = this.this$0;
        AudioStreamModel audioStreamModel5 = this.$this_toState;
        int i7 = this.$ringerMode;
        boolean z2 = this.$inAudioSharing;
        audioStreamSliderViewModel4.getClass();
        boolean z3 = audioStreamModel5.isMuted;
        int i8 = audioStreamModel5.audioStream;
        if (z3) {
            boolean z4 = audioStreamModel5.isAffectedByRingerMode;
            i2 = R.drawable.ic_volume_off;
            if (z4) {
                if (i7 == 1) {
                    i2 = R.drawable.ic_volume_ringer_vibrate;
                }
            } else if (i8 == 3 && z2) {
                i2 = R.drawable.ic_volume_media_bt_mute;
            }
        } else {
            if (i8 == 0) {
                i = R.drawable.ic_call;
            } else if (i8 != 2) {
                i2 = R.drawable.ic_music_note;
                if (i8 != 3) {
                    if (i8 == 4) {
                        i = R.drawable.ic_volume_alarm;
                    } else if (i8 != 5) {
                        Set set = AudioStream.supportedStreamTypes;
                        Log.wtf("AudioStreamSliderViewModel", "No icon for the stream: " + AudioSystem.streamToString(i8));
                    } else {
                        i = R.drawable.ic_volume_ringer;
                    }
                } else if (z2) {
                    i = R.drawable.ic_volume_media_bt;
                }
            } else {
                i = R.drawable.ic_ring_volume;
            }
            i2 = i;
        }
        Drawable drawable = audioStreamSliderViewModel4.context.getDrawable(i2);
        drawable.getClass();
        String string5 = null;
        Icon.Loaded loaded = new Icon.Loaded(drawable, (ContentDescription) null, Integer.valueOf(i2), 8);
        AudioStreamSliderViewModel audioStreamSliderViewModel5 = this.this$0;
        AudioStreamModel audioStreamModel6 = this.$this_toState;
        audioStreamSliderViewModel5.getClass();
        float f3 = new IntRange(audioStreamModel6.minVolume, audioStreamModel6.maxVolume, 1).step;
        if (this.$isEnabled || (str = this.$disabledMessage) == null || (string3 = this.this$0.context.getString(R.string.volume_slider_disabled_message_template, string2, str)) == null) {
            string3 = string2;
        }
        AudioStreamModel audioStreamModel7 = this.$this_toState;
        if (audioStreamModel7.isAffectedByMute) {
            string4 = this.this$0.context.getString(audioStreamModel7.isMuted ? R.string.volume_panel_hint_unmute : R.string.volume_panel_hint_mute, string2);
        } else {
            string4 = null;
        }
        AudioStreamModel audioStreamModel8 = this.$this_toState;
        if (audioStreamModel8.isMuted) {
            Context context = this.this$0.context;
            boolean z5 = audioStreamModel8.isAffectedByRingerMode;
            int i9 = R.string.volume_panel_hint_muted;
            if (z5 && this.$ringerMode == 1) {
                i9 = R.string.volume_panel_hint_vibrate;
            }
            string5 = context.getString(i9);
        }
        AudioStreamModel audioStreamModel9 = this.$this_toState;
        boolean z6 = audioStreamModel9.isAffectedByMute;
        String str2 = this.$disabledMessage;
        boolean z7 = this.$isEnabled;
        AudioStreamSliderViewModel.State state = new AudioStreamSliderViewModel.State();
        state.value = f;
        state.valueRange = closedFloatRangeRangeTo;
        state.step = f3;
        state.hapticFilter = sliderHapticFeedbackFilter;
        state.icon = loaded;
        state.label = string2;
        state.disabledMessage = str2;
        state.isEnabled = z7;
        state.a11yClickDescription = string4;
        state.a11yStateDescription = string5;
        state.a11yContentDescription = string3;
        state.isMutable = z6;
        state.audioStreamModel = audioStreamModel9;
        VarHandle.storeStoreFence();
        return state;
    }
}
