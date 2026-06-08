package com.android.systemui.screenrecord;

import android.content.Context;
import android.content.Intent;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.os.UserHandle;
import android.view.Display;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import com.android.systemui.Prefs;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionUtils;
import com.android.systemui.mediaprojection.permission.ScreenShareOption;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenrecord.domain.ScreenRecordingParameters;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingStartStopInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordPermissionContentManager extends BaseMediaProjectionPermissionContentManager {
    public static final List MODES = Arrays.asList(ScreenRecordingAudioSource.INTERNAL, ScreenRecordingAudioSource.MIC, ScreenRecordingAudioSource.MIC_AND_INTERNAL);
    public final ActivityStarter activityStarter;
    public Switch audioSwitch;
    public final ScreenRecordUxController controller;
    public Switch hevcSwitch;
    public final int hostUid;
    public final UserHandle hostUserHandle;
    public Switch longerDurationSwitch;
    public Switch lowQualitySwitch;
    public final Runnable onStartRecordingClicked;
    public Spinner options;
    public final ScreenRecordingStartStopInteractor screenRecordingStartStopInteractor;
    public Switch skipTimeSwitch;
    public Switch tapsSwitch;
    public View tapsView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CaptureTargetResultReceiver extends ResultReceiver {
        public CaptureTargetResultReceiver() {
            super(new Handler(Looper.getMainLooper()));
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            if (i == -1) {
                ScreenRecordPermissionContentManager.this.requestScreenCapture((MediaProjectionCaptureTarget) bundle.getParcelable("capture_region", MediaProjectionCaptureTarget.class), 0);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static List createOptionList(DisplayManager displayManager) {
            Collection<Display> collection;
            if (displayManager == null) {
                collection = EmptyList.INSTANCE;
            } else {
                Display[] displays = displayManager.getDisplays();
                ArrayList arrayList = new ArrayList();
                for (Display display : displays) {
                    if (display.getDisplayId() != 0) {
                        if (ArraysKt.indexOf(display.getType(), MediaProjectionPermissionUtils.RECORDABLE_DISPLAY_TYPES) >= 0) {
                            arrayList.add(display);
                        }
                    }
                }
                collection = arrayList;
            }
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new ScreenShareOption(0, R.string.screenrecord_permission_dialog_option_text_single_app, R.string.screenrecord_permission_dialog_warning_single_app, R.string.media_projection_entry_generic_permission_dialog_continue_single_app, 0, 112, null, null), new ScreenShareOption(1, R.string.screenrecord_permission_dialog_option_text_entire_screen, R.string.screenrecord_permission_dialog_warning_entire_screen, R.string.screenrecord_permission_dialog_continue_entire_screen, 0, 32, null, Build.MODEL));
            if (!collection.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
                for (Display display2 : collection) {
                    arrayList2.add(new ScreenShareOption(1, R.string.screenrecord_permission_dialog_option_text_entire_screen_for_display, R.string.media_projection_entry_app_permission_dialog_warning_entire_screen, R.string.media_projection_entry_app_permission_dialog_continue_entire_screen, display2.getDisplayId(), 32, null, display2.getName()));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listMutableListOf);
            }
            return CollectionsKt.toList(listMutableListOf);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ScreenRecordPermissionContentManager this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.startButtonOnClicked();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07461 implements Runnable {
        public /* synthetic */ ScreenRecordingAudioSource $audioMode;
        public /* synthetic */ MediaProjectionCaptureTarget $captureTarget;
        public /* synthetic */ int $displayId;
        public /* synthetic */ boolean $hevc;
        public /* synthetic */ boolean $longerDuration;
        public /* synthetic */ boolean $lowQuality;
        public /* synthetic */ boolean $showTaps;
        public /* synthetic */ ScreenRecordPermissionContentManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.screenRecordingStartStopInteractor.startRecording(new ScreenRecordingParameters(this.$captureTarget, this.$audioMode, this.$displayId, this.$showTaps, this.$lowQuality, this.$longerDuration, this.$hevc));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager$requestScreenCapture$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ScreenRecordPermissionContentManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.screenRecordingStartStopInteractor.stopRecording(0);
        }
    }

    public ScreenRecordPermissionContentManager(UserHandle userHandle, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, int i2, DisplayManager displayManager, ScreenRecordUxController screenRecordUxController, ActivityStarter activityStarter, Runnable runnable, ScreenRecordingStartStopInteractor screenRecordingStartStopInteractor) {
        super(Companion.createOptionList(displayManager), null, i, mediaProjectionMetricsLogger, i2);
        this.hostUserHandle = userHandle;
        this.hostUid = i;
        this.controller = screenRecordUxController;
        this.activityStarter = activityStarter;
        this.onStartRecordingClicked = runnable;
        this.screenRecordingStartStopInteractor = screenRecordingStartStopInteractor;
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager
    public final void bind(View view) {
        super.bind(view);
        View view2 = this.containerView;
        if (view2 == null) {
            view2 = null;
        }
        this.audioSwitch = (Switch) view2.requireViewById(R.id.screenrecord_audio_switch);
        View view3 = this.containerView;
        if (view3 == null) {
            view3 = null;
        }
        this.tapsSwitch = (Switch) view3.requireViewById(R.id.screenrecord_taps_switch);
        View view4 = this.containerView;
        if (view4 == null) {
            view4 = null;
        }
        this.lowQualitySwitch = (Switch) view4.requireViewById(R.id.screenrecord_lowquality_switch);
        View view5 = this.containerView;
        if (view5 == null) {
            view5 = null;
        }
        this.longerDurationSwitch = (Switch) view5.requireViewById(R.id.screenrecord_longer_timeout_switch);
        View view6 = this.containerView;
        if (view6 == null) {
            view6 = null;
        }
        this.skipTimeSwitch = (Switch) view6.requireViewById(R.id.screenrecord_skip_time_switch);
        View view7 = this.containerView;
        if (view7 == null) {
            view7 = null;
        }
        this.hevcSwitch = (Switch) view7.requireViewById(R.id.screenrecord_hevc_switch);
        View view8 = this.containerView;
        if (view8 == null) {
            view8 = null;
        }
        View viewRequireViewById = view8.requireViewById(R.id.show_taps);
        this.tapsView = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        viewRequireViewById.setVisibility(this.selectedScreenShareOption.mode == 0 ? 8 : 0);
        Switch r9 = this.audioSwitch;
        if (r9 == null) {
            r9 = null;
        }
        r9.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$1.INSTANCE);
        Switch r92 = this.tapsSwitch;
        if (r92 == null) {
            r92 = null;
        }
        r92.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$2.INSTANCE);
        Switch r93 = this.lowQualitySwitch;
        if (r93 == null) {
            r93 = null;
        }
        r93.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$3.INSTANCE);
        Switch r94 = this.longerDurationSwitch;
        if (r94 == null) {
            r94 = null;
        }
        r94.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$4.INSTANCE);
        Switch r95 = this.skipTimeSwitch;
        if (r95 == null) {
            r95 = null;
        }
        r95.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$5.INSTANCE);
        Switch r96 = this.hevcSwitch;
        if (r96 == null) {
            r96 = null;
        }
        r96.setOnTouchListener(ScreenRecordPermissionContentManager$initRecordOptionsView$6.INSTANCE);
        View view9 = this.containerView;
        if (view9 == null) {
            view9 = null;
        }
        this.options = (Spinner) view9.requireViewById(R.id.screen_recording_options);
        View view10 = this.containerView;
        if (view10 == null) {
            view10 = null;
        }
        ScreenRecordingAdapter screenRecordingAdapter = new ScreenRecordingAdapter(view10.getContext(), android.R.layout.simple_spinner_dropdown_item, MODES);
        screenRecordingAdapter.mSelectedInternal = screenRecordingAdapter.getSelected(R.string.screenrecord_device_audio_label);
        screenRecordingAdapter.mSelectedMic = screenRecordingAdapter.getSelected(R.string.screenrecord_mic_label);
        screenRecordingAdapter.mSelectedMicAndInternal = screenRecordingAdapter.getSelected(R.string.screenrecord_device_audio_and_mic_label);
        screenRecordingAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Spinner spinner = this.options;
        if (spinner == null) {
            spinner = null;
        }
        spinner.setAdapter((SpinnerAdapter) screenRecordingAdapter);
        Spinner spinner2 = this.options;
        if (spinner2 == null) {
            spinner2 = null;
        }
        ScreenRecordPermissionContentManager$initRecordOptionsView$7 screenRecordPermissionContentManager$initRecordOptionsView$7 = new ScreenRecordPermissionContentManager$initRecordOptionsView$7();
        screenRecordPermissionContentManager$initRecordOptionsView$7.this$0 = this;
        VarHandle.storeStoreFence();
        spinner2.setOnItemClickListenerInt(screenRecordPermissionContentManager$initRecordOptionsView$7);
        ArrayIterator it = ArrayIteratorKt.iterator(new MediaCodecList(0).getCodecInfos());
        loop0: while (true) {
            if (it.hasNext()) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) it.next();
                if (mediaCodecInfo.isEncoder() && mediaCodecInfo.isHardwareAccelerated()) {
                    ArrayIterator it2 = ArrayIteratorKt.iterator(mediaCodecInfo.getSupportedTypes());
                    while (it2.hasNext()) {
                        if (StringsKt__StringsJVMKt.equals((String) it2.next(), "video/hevc", true)) {
                            break loop0;
                        }
                    }
                }
            } else {
                View view11 = this.containerView;
                if (view11 == null) {
                    view11 = null;
                }
                Prefs.putInt(view11.getContext(), "screenrecord_use_hevc", 0);
                View view12 = this.containerView;
                if (view12 == null) {
                    view12 = null;
                }
                view12.requireViewById(R.id.show_hevc).setVisibility(8);
            }
        }
        Spinner spinner3 = this.options;
        if (spinner3 == null) {
            spinner3 = null;
        }
        spinner3.setAccessibilityDelegate(new ScreenRecordPermissionContentManager$initRecordOptionsView$8());
        Spinner spinner4 = this.options;
        if (spinner4 == null) {
            spinner4 = null;
        }
        spinner4.setLongClickable(false);
        View view13 = this.containerView;
        if (view13 == null) {
            view13 = null;
        }
        Context context = view13.getContext();
        Switch r1 = this.tapsSwitch;
        if (r1 == null) {
            r1 = null;
        }
        r1.setChecked(Prefs.get(context).getInt("screenrecord_show_taps", 0) == 1);
        Switch r12 = this.lowQualitySwitch;
        if (r12 == null) {
            r12 = null;
        }
        r12.setChecked(context.getSharedPreferences(context.getPackageName(), 0).getInt("screenrecord_use_low_quality", 0) == 1);
        Switch r13 = this.longerDurationSwitch;
        if (r13 == null) {
            r13 = null;
        }
        r13.setChecked(context.getSharedPreferences(context.getPackageName(), 0).getInt("screenrecord_use_longer_timeout", 0) == 1);
        Switch r14 = this.audioSwitch;
        if (r14 == null) {
            r14 = null;
        }
        r14.setChecked(context.getSharedPreferences(context.getPackageName(), 0).getInt("screenrecord_use_audio", 0) == 1);
        Spinner spinner5 = this.options;
        if (spinner5 == null) {
            spinner5 = null;
        }
        spinner5.setSelection(context.getSharedPreferences(context.getPackageName(), 0).getInt("screenrecord_audio_source", 0));
        Switch r15 = this.skipTimeSwitch;
        if (r15 == null) {
            r15 = null;
        }
        r15.setChecked(context.getSharedPreferences(context.getPackageName(), 0).getInt("screenrecord_skip_timer", 0) == 1);
        Switch r16 = this.hevcSwitch;
        if (r16 == null) {
            r16 = null;
        }
        r16.setChecked(context.getSharedPreferences(context.getPackageName(), 0).getInt("screenrecord_use_hevc", 1) == 1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        TextView textView = this.startButton;
        TextView textView2 = textView != null ? textView : null;
        BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1 baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1 = new BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1();
        baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1.this$0 = this;
        baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1.$listener = anonymousClass1;
        VarHandle.storeStoreFence();
        textView2.setOnClickListener(baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager
    public final Integer getOptionsViewLayoutId() {
        return Integer.valueOf(R.layout.screen_record_options);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager, android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        super.onItemSelected(adapterView, view, i, j);
        View view2 = this.tapsView;
        if (view2 == null) {
            view2 = null;
        }
        view2.setVisibility(this.selectedScreenShareOption.mode == 0 ? 8 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void requestScreenCapture(com.android.systemui.mediaprojection.MediaProjectionCaptureTarget r18, int r19) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.ScreenRecordPermissionContentManager.requestScreenCapture(com.android.systemui.mediaprojection.MediaProjectionCaptureTarget, int):void");
    }

    public final void startButtonOnClicked() {
        Runnable runnable = this.onStartRecordingClicked;
        if (runnable != null) {
            runnable.run();
        }
        ScreenShareOption screenShareOption = this.selectedScreenShareOption;
        if (screenShareOption.mode == 1) {
            requestScreenCapture(null, screenShareOption.displayId);
        }
        if (this.selectedScreenShareOption.mode == 0) {
            View view = this.containerView;
            Intent intent = new Intent((view != null ? view : null).getContext(), (Class<?>) MediaProjectionAppSelectorActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("capture_region_result_receiver", new CaptureTargetResultReceiver());
            intent.putExtra("launched_from_user_handle", this.hostUserHandle);
            intent.putExtra("launched_from_host_uid", this.hostUid);
            intent.putExtra("screen_share_type", "ScreenRecord");
            this.activityStarter.startActivity(intent, true);
        }
    }
}
