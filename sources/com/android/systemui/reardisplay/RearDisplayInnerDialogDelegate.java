package com.android.systemui.reardisplay;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import com.android.systemui.haptics.slider.HapticSlider$SeekBar;
import com.android.systemui.haptics.slider.HapticSliderPlugin;
import com.android.systemui.haptics.slider.HapticSliderViewBinder;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RearDisplayInnerDialogDelegate implements SystemUIDialog.Delegate {
    public MSDLPlayer msdlPlayer;
    public Runnable onCanceledRunnable;
    public Context rearDisplayContext;
    public SliderHapticFeedbackConfig sliderHapticFeedbackConfig;
    public SeekableSliderTrackerConfig sliderTrackerConfig;
    public SystemClock systemClock;
    public SystemUIDialog.Factory systemUIDialogFactory;
    public boolean touchExplorationEnabled;
    public VibratorHelper vibratorHelper;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SeekBarListener implements SeekBar.OnSeekBarChangeListener {
        public HapticSliderPlugin hapticSliderPlugin;
        public int lastProgress;
        public Runnable onCanceledRunnable;
        public int secondLastProgress;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.hapticSliderPlugin.onProgressChanged(i, z);
            if (i == 100 && this.lastProgress != 0) {
                this.onCanceledRunnable.run();
            }
            this.secondLastProgress = this.lastProgress;
            this.lastProgress = i;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            HapticSliderPlugin hapticSliderPlugin = this.hapticSliderPlugin;
            if (hapticSliderPlugin.isTracking()) {
                hapticSliderPlugin.sliderEventProducer.onStartTracking(true);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            HapticSliderPlugin hapticSliderPlugin = this.hapticSliderPlugin;
            if (hapticSliderPlugin.isTracking()) {
                hapticSliderPlugin.sliderEventProducer.onStopTracking(true);
            }
            if (this.lastProgress < 100 || this.secondLastProgress == 0) {
                this.lastProgress = 0;
                this.secondLastProgress = 0;
                if (seekBar != null) {
                    seekBar.setProgress(0);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.systemUIDialogFactory;
        Context context = this.rearDisplayContext;
        factory.getClass();
        int i = SystemUIDialog.$r8$clinit;
        return factory.create(this, context, R.style.Theme_SystemUI_Dialog, false);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setContentView(R.layout.activity_rear_display_enabled);
        systemUIDialog.setCanceledOnTouchOutside(false);
        Button button = (Button) systemUIDialog.requireViewById(R.id.cancel_button);
        boolean z = this.touchExplorationEnabled;
        if (z) {
            button.setVisibility(0);
            RearDisplayInnerDialogDelegate$onCreate$1$1$1 rearDisplayInnerDialogDelegate$onCreate$1$1$1 = new RearDisplayInnerDialogDelegate$onCreate$1$1$1();
            rearDisplayInnerDialogDelegate$onCreate$1$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(rearDisplayInnerDialogDelegate$onCreate$1$1$1);
        }
        TextView textView = (TextView) systemUIDialog.requireViewById(R.id.seekbar_instructions);
        if (z) {
            textView.setVisibility(8);
        }
        SeekBar seekBar = (SeekBar) systemUIDialog.requireViewById(R.id.seekbar);
        if (z) {
            seekBar.setVisibility(8);
            return;
        }
        VibratorHelper vibratorHelper = this.vibratorHelper;
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        SystemClock systemClock = this.systemClock;
        seekBar.getClass();
        HapticSliderPlugin hapticSliderPlugin = new HapticSliderPlugin(vibratorHelper, mSDLPlayer, systemClock, new HapticSlider$SeekBar(seekBar), this.sliderHapticFeedbackConfig, this.sliderTrackerConfig);
        HapticSliderViewBinder.bind(seekBar, hapticSliderPlugin);
        RearDisplayInnerDialogDelegate$onCreate$1$3$1 rearDisplayInnerDialogDelegate$onCreate$1$3$1 = new RearDisplayInnerDialogDelegate$onCreate$1$3$1();
        rearDisplayInnerDialogDelegate$onCreate$1$3$1.$hapticSliderPlugin = hapticSliderPlugin;
        VarHandle.storeStoreFence();
        seekBar.setOnTouchListener(rearDisplayInnerDialogDelegate$onCreate$1$3$1);
        Runnable runnable = this.onCanceledRunnable;
        SeekBarListener seekBarListener = new SeekBarListener();
        seekBarListener.hapticSliderPlugin = hapticSliderPlugin;
        seekBarListener.onCanceledRunnable = runnable;
        VarHandle.storeStoreFence();
        seekBar.setOnSeekBarChangeListener(seekBarListener);
    }
}
