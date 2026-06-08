package com.android.systemui.accessibility.fontscaling;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.view.SeekBarWithIconButtonsView;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontScalingDialogDelegate implements SystemUIDialog.Delegate {
    public static boolean fontSizeHasBeenChangedFromTile;
    public final DelayableExecutor backgroundDelayableExecutor;
    public ExecutorImpl.ExecutionToken cancelUpdateFontScaleRunnable;
    public final Configuration configuration;
    public final Context context;
    public Button doneButton;
    public final FontScalingDialogDelegate$fontSizeObserver$1 fontSizeObserver;
    public final AtomicInteger lastProgress = new AtomicInteger(-1);
    public long lastUpdateTime;
    public final LayoutInflater layoutInflater;
    public final SecureSettings secureSettings;
    public SeekBarWithIconButtonsView seekBarWithIconButtonsView;
    public final ShadeDialogContextInteractorImpl shadeDialogContextInteractor;
    public final String[] strEntryValues;
    public final SystemClock systemClock;
    public final SystemSettingsImpl systemSettings;
    public final SystemUIDialog.Factory systemUIDialogFactory;
    public TextView title;
    public final UserTracker userTracker;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ SystemUIDialog $dialog;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$dialog.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$fontSizeObserver$1] */
    public FontScalingDialogDelegate(Context context, SystemUIDialog.Factory factory, LayoutInflater layoutInflater, SystemSettingsImpl systemSettingsImpl, SecureSettings secureSettings, SystemClock systemClock, UserTracker userTracker, final Handler handler, DelayableExecutor delayableExecutor, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        this.context = context;
        this.systemUIDialogFactory = factory;
        this.layoutInflater = layoutInflater;
        this.systemSettings = systemSettingsImpl;
        this.secureSettings = secureSettings;
        this.systemClock = systemClock;
        this.userTracker = userTracker;
        this.backgroundDelayableExecutor = delayableExecutor;
        this.shadeDialogContextInteractor = shadeDialogContextInteractorImpl;
        this.strEntryValues = context.getResources().getStringArray(R.array.entryvalues_font_size);
        this.configuration = new Configuration(context.getResources().getConfiguration());
        this.fontSizeObserver = new ContentObserver(handler) { // from class: com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$fontSizeObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                FontScalingDialogDelegate fontScalingDialogDelegate = this;
                ((SystemClockImpl) fontScalingDialogDelegate.systemClock).getClass();
                fontScalingDialogDelegate.lastUpdateTime = android.os.SystemClock.elapsedRealtime();
            }
        };
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void access$changeFontSize(FontScalingDialogDelegate fontScalingDialogDelegate, int i, long j) {
        DelayableExecutor delayableExecutor = fontScalingDialogDelegate.backgroundDelayableExecutor;
        if (i != fontScalingDialogDelegate.lastProgress.get()) {
            fontScalingDialogDelegate.lastProgress.set(i);
            int i2 = 0;
            if (!fontSizeHasBeenChangedFromTile) {
                FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$1 = new FontScalingDialogDelegate$changeFontSize$1(i2);
                fontScalingDialogDelegate$changeFontSize$1.this$0 = fontScalingDialogDelegate;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(fontScalingDialogDelegate$changeFontSize$1);
                fontSizeHasBeenChangedFromTile = true;
            }
            Button button = fontScalingDialogDelegate.doneButton;
            if (button == null) {
                button = null;
            }
            button.setEnabled(false);
            ((SystemClockImpl) fontScalingDialogDelegate.systemClock).getClass();
            if (android.os.SystemClock.elapsedRealtime() - fontScalingDialogDelegate.lastUpdateTime < 800) {
                j += 800;
            }
            ExecutorImpl.ExecutionToken executionToken = fontScalingDialogDelegate.cancelUpdateFontScaleRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$12 = new FontScalingDialogDelegate$changeFontSize$1(3);
            fontScalingDialogDelegate$changeFontSize$12.this$0 = fontScalingDialogDelegate;
            VarHandle.storeStoreFence();
            fontScalingDialogDelegate.cancelUpdateFontScaleRunnable = delayableExecutor.executeDelayed(fontScalingDialogDelegate$changeFontSize$12, j);
        }
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setTitle(R.string.font_scaling_dialog_title);
        systemUIDialog.setView(this.layoutInflater.inflate(R.layout.font_scaling_dialog, (ViewGroup) null));
        systemUIDialog.setButton(-1, R.string.quick_settings_done, null, true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        return this.systemUIDialogFactory.create(this.shadeDialogContextInteractor.getContext(), this);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        int iDiff = configuration.diff(this.configuration);
        this.configuration.setTo(configuration);
        if ((iDiff & 1073741824) != 0) {
            TextView textView = this.title;
            if (textView == null) {
                textView = null;
            }
            FontScalingDialogDelegate$changeFontSize$1 fontScalingDialogDelegate$changeFontSize$1 = new FontScalingDialogDelegate$changeFontSize$1(1);
            fontScalingDialogDelegate$changeFontSize$1.this$0 = this;
            VarHandle.storeStoreFence();
            textView.post(fontScalingDialogDelegate$changeFontSize$1);
        }
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        int length;
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        this.title = (TextView) systemUIDialog.requireViewById(android.R.id.aerr_restart);
        this.doneButton = (Button) systemUIDialog.requireViewById(android.R.id.button1);
        this.seekBarWithIconButtonsView = (SeekBarWithIconButtonsView) systemUIDialog.requireViewById(R.id.font_scaling_slider);
        String[] strArr = this.strEntryValues;
        String[] strArr2 = new String[strArr.length];
        int length2 = strArr.length;
        for (int i = 0; i < length2; i++) {
            strArr2[i] = this.context.getResources().getString(R.string.font_scale_percentage, Integer.valueOf(MathKt.roundToInt(Float.parseFloat(strArr[i]) * 100)));
        }
        SeekBarWithIconButtonsView seekBarWithIconButtonsView = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView == null) {
            seekBarWithIconButtonsView = null;
        }
        seekBarWithIconButtonsView.mStateLabels = strArr2;
        SeekBar seekBar = seekBarWithIconButtonsView.mSeekbar;
        int progress = seekBar.getProgress();
        String[] strArr3 = seekBarWithIconButtonsView.mStateLabels;
        seekBar.setStateDescription(progress < strArr3.length ? strArr3[seekBarWithIconButtonsView.mSeekbar.getProgress()] : "");
        SeekBarWithIconButtonsView seekBarWithIconButtonsView2 = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView2 == null) {
            seekBarWithIconButtonsView2 = null;
        }
        seekBarWithIconButtonsView2.mSeekbar.setMax(strArr.length - 1);
        int userId = ((UserTrackerImpl) this.userTracker).getUserId();
        SystemSettingsImpl systemSettingsImpl = this.systemSettings;
        String stringForUser = systemSettingsImpl.getStringForUser(userId, "font_scale");
        float f = 1.0f;
        if (stringForUser != null) {
            try {
                f = Float.parseFloat(stringForUser);
            } catch (NumberFormatException unused) {
            }
        }
        AtomicInteger atomicInteger = this.lastProgress;
        float f2 = Float.parseFloat(strArr[0]);
        int length3 = strArr.length;
        int i2 = 1;
        while (true) {
            if (i2 >= length3) {
                length = strArr.length - 1;
                break;
            }
            float f3 = Float.parseFloat(strArr[i2]);
            if (f < AndroidFlingSpline$$ExternalSyntheticOutline0.m(f3, f2, 0.5f, f2)) {
                length = i2 - 1;
                break;
            } else {
                i2++;
                f2 = f3;
            }
        }
        atomicInteger.set(length);
        SeekBarWithIconButtonsView seekBarWithIconButtonsView3 = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView3 == null) {
            seekBarWithIconButtonsView3 = null;
        }
        seekBarWithIconButtonsView3.setProgress(this.lastProgress.get());
        SeekBarWithIconButtonsView seekBarWithIconButtonsView4 = this.seekBarWithIconButtonsView;
        if (seekBarWithIconButtonsView4 == null) {
            seekBarWithIconButtonsView4 = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        seekBarWithIconButtonsView4.mSeekBarListener.mOnSeekBarChangeListener = anonymousClass1;
        Button button = this.doneButton;
        Button button2 = button != null ? button : null;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(anonymousClass2);
        systemSettingsImpl.registerContentObserverSync(systemSettingsImpl.getUriFor("font_scale"), this.fontSizeObserver);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        ExecutorImpl.ExecutionToken executionToken = this.cancelUpdateFontScaleRunnable;
        if (executionToken != null) {
            executionToken.run();
        }
        this.cancelUpdateFontScaleRunnable = null;
        this.systemSettings.unregisterContentObserverSync(this.fontSizeObserver);
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.fontscaling.FontScalingDialogDelegate$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener {
        public /* synthetic */ FontScalingDialogDelegate this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            FontScalingDialogDelegate fontScalingDialogDelegate = this.this$0;
            fontScalingDialogDelegate.getClass();
            Configuration configuration = new Configuration(fontScalingDialogDelegate.configuration);
            configuration.fontScale = Float.parseFloat(fontScalingDialogDelegate.strEntryValues[i]);
            Context contextCreateConfigurationContext = fontScalingDialogDelegate.context.createConfigurationContext(configuration);
            contextCreateConfigurationContext.getTheme().setTo(fontScalingDialogDelegate.context.getTheme());
            TextView textView = fontScalingDialogDelegate.title;
            if (textView == null) {
                textView = null;
            }
            textView.setTextSize(0, contextCreateConfigurationContext.getResources().getDimension(R.dimen.dialog_title_text_size));
        }

        @Override // com.android.systemui.common.ui.view.SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener
        public final void onUserInteractionFinalized(SeekBar seekBar, int i) {
            if (i == 1) {
                FontScalingDialogDelegate.access$changeFontSize(this.this$0, seekBar.getProgress(), 300L);
            } else {
                FontScalingDialogDelegate.access$changeFontSize(this.this$0, seekBar.getProgress(), 100L);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
