package com.android.systemui.media.controls.ui.viewmodel;

import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Trace;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.SeekBar;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.core.view.GestureDetectorCompat;
import androidx.lifecycle.MutableLiveData;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda0;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda3;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda5;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SeekBarViewModel {
    public Progress _data;
    public MutableLiveData _progress;
    public RepeatableExecutorImpl bgExecutor;
    public SeekBarViewModel$callback$1 callback;
    public AnonymousClass1 cancel;
    public MediaControlPanel$$ExternalSyntheticLambda0 contentDescriptionListener;
    public MediaController controller;
    public MediaControlPanel$$ExternalSyntheticLambda0 enabledChangeListener;
    public FalsingManager falsingManager;
    public MotionEvent firstMotionEvent;
    public boolean isFalseSeek;
    public MotionEvent lastMotionEvent;
    public boolean listening;
    public MediaControlPanel$$ExternalSyntheticLambda3 logSeek;
    public PlaybackState playbackState;
    public boolean scrubbing;
    public MediaControlPanel$$ExternalSyntheticLambda0 scrubbingChangeListener;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Progress {
        public final int duration;
        public final Integer elapsedTime;
        public final boolean enabled;
        public final boolean listening;
        public final boolean playing;
        public final boolean scrubbing;
        public final boolean seekAvailable;

        public Progress(boolean z, boolean z2, boolean z3, boolean z4, Integer num, int i, boolean z5) {
            this.enabled = z;
            this.seekAvailable = z2;
            this.playing = z3;
            this.scrubbing = z4;
            this.elapsedTime = num;
            this.duration = i;
            this.listening = z5;
        }

        public static Progress copy$default(Progress progress, boolean z, boolean z2, Integer num, int i, boolean z3, int i2) {
            if ((i2 & 1) != 0) {
                z = progress.enabled;
            }
            boolean z4 = z;
            boolean z5 = progress.seekAvailable;
            boolean z6 = progress.playing;
            if ((i2 & 8) != 0) {
                z2 = progress.scrubbing;
            }
            boolean z7 = z2;
            if ((i2 & 16) != 0) {
                num = progress.elapsedTime;
            }
            Integer num2 = num;
            if ((i2 & 32) != 0) {
                i = progress.duration;
            }
            int i3 = i;
            if ((i2 & 64) != 0) {
                z3 = progress.listening;
            }
            progress.getClass();
            return new Progress(z4, z5, z6, z7, num2, i3, z3);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) obj;
            return this.enabled == progress.enabled && this.seekAvailable == progress.seekAvailable && this.playing == progress.playing && this.scrubbing == progress.scrubbing && Intrinsics.areEqual(this.elapsedTime, progress.elapsedTime) && this.duration == progress.duration && this.listening == progress.listening;
        }

        public final int hashCode() {
            int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.enabled) * 31, 31, this.seekAvailable), 31, this.playing), 31, this.scrubbing);
            Integer num = this.elapsedTime;
            return Boolean.hashCode(this.listening) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.duration, (iM + (num == null ? 0 : num.hashCode())) * 31, 31);
        }

        public final String toString() {
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("Progress(enabled=", ", seekAvailable=", ", playing=", this.enabled, this.seekAvailable);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", scrubbing=", ", elapsedTime=", sbM, this.playing, this.scrubbing);
            sbM.append(this.elapsedTime);
            sbM.append(", duration=");
            sbM.append(this.duration);
            sbM.append(", listening=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, this.listening, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SeekBarChangeListener implements SeekBar.OnSeekBarChangeListener {
        public FalsingManager falsingManager;
        public SeekBarViewModel viewModel;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                SeekBarViewModel seekBarViewModel = this.viewModel;
                RepeatableExecutorImpl repeatableExecutorImpl = seekBarViewModel.bgExecutor;
                SeekBarViewModel$onSeek$1 seekBarViewModel$onSeek$1 = new SeekBarViewModel$onSeek$1(1);
                seekBarViewModel$onSeek$1.this$0 = seekBarViewModel;
                seekBarViewModel$onSeek$1.$position = i;
                VarHandle.storeStoreFence();
                repeatableExecutorImpl.execute(seekBarViewModel$onSeek$1);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarViewModel seekBarViewModel = this.viewModel;
            RepeatableExecutorImpl repeatableExecutorImpl = seekBarViewModel.bgExecutor;
            SeekBarViewModel$onDestroy$1 seekBarViewModel$onDestroy$1 = new SeekBarViewModel$onDestroy$1(4);
            seekBarViewModel$onDestroy$1.this$0 = seekBarViewModel;
            VarHandle.storeStoreFence();
            repeatableExecutorImpl.execute(seekBarViewModel$onDestroy$1);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onStopTrackingTouch(android.widget.SeekBar r5) {
            /*
                r4 = this;
                com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel r0 = r4.viewModel
                android.view.MotionEvent r1 = r0.firstMotionEvent
                if (r1 == 0) goto L38
                android.view.MotionEvent r2 = r0.lastMotionEvent
                if (r2 != 0) goto Lb
                goto L38
            Lb:
                float r1 = r1.getX()
                android.view.MotionEvent r2 = r0.lastMotionEvent
                r2.getClass()
                float r2 = r2.getX()
                float r1 = r1 - r2
                float r1 = java.lang.Math.abs(r1)
                android.view.MotionEvent r2 = r0.firstMotionEvent
                r2.getClass()
                float r2 = r2.getY()
                android.view.MotionEvent r0 = r0.lastMotionEvent
                r0.getClass()
                float r0 = r0.getY()
                float r2 = r2 - r0
                float r0 = java.lang.Math.abs(r2)
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 < 0) goto L42
            L38:
                com.android.systemui.plugins.FalsingManager r0 = r4.falsingManager
                r1 = 18
                boolean r0 = r0.isFalseTouch(r1)
                if (r0 == 0) goto L54
            L42:
                com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel r0 = r4.viewModel
                com.android.systemui.util.concurrency.RepeatableExecutorImpl r1 = r0.bgExecutor
                com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onDestroy$1 r2 = new com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onDestroy$1
                r3 = 3
                r2.<init>(r3)
                r2.this$0 = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                r1.execute(r2)
            L54:
                com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel r4 = r4.viewModel
                int r5 = r5.getProgress()
                long r0 = (long) r5
                com.android.systemui.util.concurrency.RepeatableExecutorImpl r5 = r4.bgExecutor
                com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onSeek$1 r2 = new com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onSeek$1
                r3 = 0
                r2.<init>(r3)
                r2.this$0 = r4
                r2.$position = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                r5.execute(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel.SeekBarChangeListener.onStopTrackingTouch(android.widget.SeekBar):void");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$checkIfPollingNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ RepeatableExecutorImpl$$ExternalSyntheticLambda0 $cancelPolling;
        public /* synthetic */ int $traceCookie;

        @Override // java.lang.Runnable
        public final void run() {
            this.$cancelPolling.run();
            Trace.endAsyncSection("SeekBarPollingPosition", this.$traceCookie);
        }
    }

    public static final CharSequence access$formatTimeContentDescription(SeekBarViewModel seekBarViewModel, int i) {
        long j = ((long) i) / 1000;
        long j2 = j >= 3600 ? j / ((long) 3600) : 0L;
        long j3 = j - (((long) 3600) * j2);
        long j4 = j3 >= 60 ? j3 / ((long) 60) : 0L;
        long j5 = j3 - (((long) 60) * j4);
        ArrayList arrayList = new ArrayList();
        if (j2 > 0) {
            arrayList.add(new Measure(Long.valueOf(j2), MeasureUnit.HOUR));
        }
        if (j4 > 0) {
            arrayList.add(new Measure(Long.valueOf(j4), MeasureUnit.MINUTE));
        }
        arrayList.add(new Measure(Long.valueOf(j5), MeasureUnit.SECOND));
        MeasureFormat measureFormat = MeasureFormat.getInstance(Locale.getDefault(), MeasureFormat.FormatWidth.WIDE);
        Measure[] measureArr = (Measure[]) arrayList.toArray(new Measure[0]);
        return measureFormat.formatMeasures((Measure[]) Arrays.copyOf(measureArr, measureArr.length));
    }

    public static final void access$setScrubbing(SeekBarViewModel seekBarViewModel, boolean z) {
        MediaControlPanel mediaControlPanel;
        MediaData mediaData;
        if (seekBarViewModel.scrubbing != z) {
            seekBarViewModel.scrubbing = z;
            int i = 1;
            seekBarViewModel.checkIfPollingNeeded(true);
            MediaControlPanel$$ExternalSyntheticLambda0 mediaControlPanel$$ExternalSyntheticLambda0 = seekBarViewModel.scrubbingChangeListener;
            if (mediaControlPanel$$ExternalSyntheticLambda0 != null && (mediaData = (mediaControlPanel = mediaControlPanel$$ExternalSyntheticLambda0.f$0).mMediaData) != null && mediaData.semanticActions != null && z != mediaControlPanel.mIsScrubbing) {
                mediaControlPanel.mIsScrubbing = z;
                DelayableExecutor delayableExecutor = mediaControlPanel.mMainExecutor;
                MediaControlPanel$$ExternalSyntheticLambda5 mediaControlPanel$$ExternalSyntheticLambda5 = new MediaControlPanel$$ExternalSyntheticLambda5(i);
                mediaControlPanel$$ExternalSyntheticLambda5.f$0 = mediaControlPanel;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda5);
            }
            seekBarViewModel.set_data(Progress.copy$default(seekBarViewModel._data, false, z, null, 0, false, 119));
        }
    }

    public final void checkIfPollingNeeded(boolean z) {
        PlaybackState playbackState;
        int i = 1;
        boolean z2 = this.listening && !this.scrubbing && (playbackState = this.playbackState) != null && (playbackState.getState() == 3 || playbackState.getState() == 4 || playbackState.getState() == 5);
        MediaController mediaController = this.controller;
        MediaSession.Token sessionToken = mediaController != null ? mediaController.getSessionToken() : null;
        int iHashCode = sessionToken != null ? sessionToken.hashCode() : 0;
        if (!z2) {
            if (z) {
                checkPlaybackPosition();
                AnonymousClass1 anonymousClass1 = this.cancel;
                if (anonymousClass1 != null) {
                    anonymousClass1.run();
                }
                this.cancel = null;
                return;
            }
            return;
        }
        if (this.cancel == null) {
            Trace.beginAsyncSection("SeekBarPollingPosition", iHashCode);
            RepeatableExecutorImpl repeatableExecutorImpl = this.bgExecutor;
            SeekBarViewModel$onDestroy$1 seekBarViewModel$onDestroy$1 = new SeekBarViewModel$onDestroy$1(i);
            seekBarViewModel$onDestroy$1.this$0 = this;
            VarHandle.storeStoreFence();
            repeatableExecutorImpl.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            RepeatableExecutorImpl.ExecutionToken executionToken = new RepeatableExecutorImpl.ExecutionToken();
            executionToken.this$0 = repeatableExecutorImpl;
            Object obj = new Object();
            executionToken.mLock = obj;
            executionToken.mCommand = seekBarViewModel$onDestroy$1;
            executionToken.mDelay = 500L;
            executionToken.mUnit = timeUnit;
            VarHandle.storeStoreFence();
            synchronized (obj) {
                executionToken.mCancel = ((ExecutorImpl) repeatableExecutorImpl.mExecutor).executeDelayed(executionToken, 0L, timeUnit);
            }
            RepeatableExecutorImpl$$ExternalSyntheticLambda0 repeatableExecutorImpl$$ExternalSyntheticLambda0 = new RepeatableExecutorImpl$$ExternalSyntheticLambda0();
            repeatableExecutorImpl$$ExternalSyntheticLambda0.f$0 = executionToken;
            VarHandle.storeStoreFence();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1();
            anonymousClass12.$cancelPolling = repeatableExecutorImpl$$ExternalSyntheticLambda0;
            anonymousClass12.$traceCookie = iHashCode;
            VarHandle.storeStoreFence();
            this.cancel = anonymousClass12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void checkPlaybackPosition() {
        /*
            r12 = this;
            com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$Progress r0 = r12._data
            int r0 = r0.duration
            android.media.session.PlaybackState r1 = r12.playbackState
            if (r1 == 0) goto L56
            long r2 = (long) r0
            long r4 = r1.getPosition()
            int r0 = r1.getState()
            r6 = 3
            if (r0 == r6) goto L22
            int r0 = r1.getState()
            r6 = 4
            if (r0 == r6) goto L22
            int r0 = r1.getState()
            r6 = 5
            if (r0 != r6) goto L4e
        L22:
            long r6 = r1.getLastPositionUpdateTime()
            long r8 = android.os.SystemClock.elapsedRealtime()
            r10 = 0
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 <= 0) goto L4e
            float r0 = r1.getPlaybackSpeed()
            long r8 = r8 - r6
            float r4 = (float) r8
            float r0 = r0 * r4
            long r4 = (long) r0
            long r0 = r1.getPosition()
            long r0 = r0 + r4
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 < 0) goto L46
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L46
            goto L4f
        L46:
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 >= 0) goto L4c
            r2 = r10
            goto L4f
        L4c:
            r2 = r0
            goto L4f
        L4e:
            r2 = r4
        L4f:
            int r0 = (int) r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L54:
            r4 = r0
            goto L58
        L56:
            r0 = 0
            goto L54
        L58:
            if (r4 == 0) goto L73
            com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$Progress r0 = r12._data
            java.lang.Integer r0 = r0.elapsedTime
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L73
            com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$Progress r1 = r12._data
            r6 = 0
            r7 = 111(0x6f, float:1.56E-43)
            r2 = 0
            r3 = 0
            r5 = 0
            com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$Progress r0 = com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel.Progress.copy$default(r1, r2, r3, r4, r5, r6, r7)
            r12.set_data(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel.checkPlaybackPosition():void");
    }

    public final Pair getEnabledStateAndDuration(MediaMetadata mediaMetadata) {
        boolean z = false;
        int i = mediaMetadata != null ? (int) mediaMetadata.getLong("android.media.metadata.DURATION") : 0;
        PlaybackState playbackState = this.playbackState;
        if (playbackState != null && ((playbackState == null || playbackState.getState() != 0) && i > 0)) {
            z = true;
        }
        return new Pair(Boolean.valueOf(z), Integer.valueOf(i));
    }

    public final void setController(MediaController mediaController) {
        SeekBarViewModel$callback$1 seekBarViewModel$callback$1 = this.callback;
        MediaController mediaController2 = this.controller;
        if (Intrinsics.areEqual(mediaController2 != null ? mediaController2.getSessionToken() : null, mediaController != null ? mediaController.getSessionToken() : null)) {
            return;
        }
        MediaController mediaController3 = this.controller;
        if (mediaController3 != null) {
            mediaController3.unregisterCallback(seekBarViewModel$callback$1);
        }
        if (mediaController != null) {
            mediaController.registerCallback(seekBarViewModel$callback$1);
        }
        this.controller = mediaController;
    }

    public final void set_data(Progress progress) {
        MediaControlPanel$$ExternalSyntheticLambda0 mediaControlPanel$$ExternalSyntheticLambda0;
        boolean z = progress.enabled;
        int i = 0;
        boolean z2 = z != this._data.enabled;
        this._data = progress;
        if (z2 && (mediaControlPanel$$ExternalSyntheticLambda0 = this.enabledChangeListener) != null) {
            MediaControlPanel mediaControlPanel = mediaControlPanel$$ExternalSyntheticLambda0.f$0;
            if (z != mediaControlPanel.mIsSeekBarEnabled) {
                mediaControlPanel.mIsSeekBarEnabled = z;
                mediaControlPanel.updateSeekBarVisibility();
                DelayableExecutor delayableExecutor = mediaControlPanel.mMainExecutor;
                MediaControlPanel$$ExternalSyntheticLambda5 mediaControlPanel$$ExternalSyntheticLambda5 = new MediaControlPanel$$ExternalSyntheticLambda5(i);
                mediaControlPanel$$ExternalSyntheticLambda5.f$0 = mediaControlPanel;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda5);
            }
        }
        this._progress.postValue(progress);
        RepeatableExecutorImpl repeatableExecutorImpl = this.bgExecutor;
        SeekBarViewModel$_data$1 seekBarViewModel$_data$1 = new SeekBarViewModel$_data$1();
        seekBarViewModel$_data$1.this$0 = this;
        seekBarViewModel$_data$1.$value = progress;
        VarHandle.storeStoreFence();
        repeatableExecutorImpl.execute(seekBarViewModel$_data$1);
    }

    public static /* synthetic */ void getFirstMotionEvent$annotations() {
    }

    public static /* synthetic */ void getLastMotionEvent$annotations() {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SeekBarTouchListener implements View.OnTouchListener, GestureDetector.OnGestureListener {
        public SeekBar bar;
        public GestureDetectorCompat detector;
        public int flingVelocity;
        public boolean shouldGoToSeekBar;
        public SeekBarViewModel viewModel;

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            ViewParent parent;
            int paddingLeft = this.bar.getPaddingLeft();
            int paddingRight = this.bar.getPaddingRight();
            int progress = this.bar.getProgress();
            int max = this.bar.getMax() - this.bar.getMin();
            double min = max > 0 ? ((double) (progress - this.bar.getMin())) / ((double) max) : 0.0d;
            int width = (this.bar.getWidth() - paddingLeft) - paddingRight;
            double d = this.bar.isLayoutRtl() ? ((((double) 1) - min) * ((double) width)) + ((double) paddingLeft) : (((double) width) * min) + ((double) paddingLeft);
            long height = this.bar.getHeight() / 2;
            int iRound = (int) (Math.round(d) - height);
            int iRound2 = (int) (Math.round(d) + height);
            int iRound3 = Math.round(motionEvent.getX());
            boolean z = iRound3 >= iRound && iRound3 <= iRound2;
            this.shouldGoToSeekBar = z;
            if (z && (parent = this.bar.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            this.viewModel.firstMotionEvent = motionEvent.copy();
            return this.shouldGoToSeekBar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (Math.abs(f) > this.flingVelocity || Math.abs(f2) > this.flingVelocity) {
                SeekBarViewModel seekBarViewModel = this.viewModel;
                RepeatableExecutorImpl repeatableExecutorImpl = seekBarViewModel.bgExecutor;
                SeekBarViewModel$onDestroy$1 seekBarViewModel$onDestroy$1 = new SeekBarViewModel$onDestroy$1(3);
                seekBarViewModel$onDestroy$1.this$0 = seekBarViewModel;
                VarHandle.storeStoreFence();
                repeatableExecutorImpl.execute(seekBarViewModel$onDestroy$1);
            }
            return this.shouldGoToSeekBar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return this.shouldGoToSeekBar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            this.shouldGoToSeekBar = true;
            return true;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (!Intrinsics.areEqual(view, this.bar)) {
                return false;
            }
            this.detector.mDetector.onTouchEvent(motionEvent);
            this.viewModel.lastMotionEvent = motionEvent.copy();
            return !this.shouldGoToSeekBar;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
        }
    }
}
