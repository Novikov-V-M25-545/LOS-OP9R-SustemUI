package com.android.systemui.volume.domain.interactor;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.volume.data.repository.AudioSharingRepository;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioSharingInteractorImpl {
    public final AudioSharingRepository audioSharingRepository;
    public final AudioVolumeInteractor audioVolumeInteractor;
    public final CoroutineContext backgroundCoroutineContext;
    public final CoroutineScope coroutineScope;
    public final StateFlow isInAudioSharing;
    public final Flow volume;
    public final int volumeMax = 255;

    /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$audioSharingVolumeBarAvailable$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ContentResolver contentResolver;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = true;
            if (!BluetoothUtils.isAudioSharingSupported() && ((contentResolver = this.$context.getContentResolver()) == null || Settings.Global.getInt(contentResolver, "bluetooth_le_audio_sharing_ui_preview_enabled", 0) != 1 || !BluetoothUtils.isAudioSharingSupported())) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$handlePrimaryGroupChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$handlePrimaryGroupChange$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ AudioSharingInteractorImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                int iIntValue = ((Number) obj).intValue();
                AudioSharingInteractorImpl audioSharingInteractorImpl = this.this$0;
                Object objWithContext = BuildersKt.withContext(audioSharingInteractorImpl.backgroundCoroutineContext, new AudioSharingInteractorImpl$setMusicStreamVolume$2(audioSharingInteractorImpl, iIntValue, null), continuation);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                Unit unit = Unit.INSTANCE;
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                return objWithContext == coroutineSingletons ? objWithContext : unit;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow primaryGroupId = AudioSharingInteractorImpl.this.audioSharingRepository.getPrimaryGroupId();
                AudioSharingInteractorImpl audioSharingInteractorImpl = AudioSharingInteractorImpl.this;
                AudioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1 audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1 = new AudioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1();
                audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = primaryGroupId;
                audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1.this$0 = audioSharingInteractorImpl;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(audioSharingInteractorImpl$handlePrimaryGroupChange$1$invokeSuspend$$inlined$map$1));
                AudioSharingInteractorImpl audioSharingInteractorImpl2 = AudioSharingInteractorImpl.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = audioSharingInteractorImpl2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$setStreamVolume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08421 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $level;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08421(int i, Continuation continuation) {
            super(2, continuation);
            this.$level = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AudioSharingInteractorImpl.this.new C08421(this.$level, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08421) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AudioSharingRepository audioSharingRepository = AudioSharingInteractorImpl.this.audioSharingRepository;
                int i2 = this.$level;
                this.label = 1;
                if (audioSharingRepository.setSecondaryVolume(i2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public AudioSharingInteractorImpl(CoroutineScope coroutineScope, CoroutineContext coroutineContext, AudioVolumeInteractor audioVolumeInteractor, AudioSharingRepository audioSharingRepository) {
        this.coroutineScope = coroutineScope;
        this.backgroundCoroutineContext = coroutineContext;
        this.audioVolumeInteractor = audioVolumeInteractor;
        this.audioSharingRepository = audioSharingRepository;
        this.isInAudioSharing = audioSharingRepository.getInAudioSharing();
        this.volume = FlowKt.distinctUntilChanged(FlowKt.flowCombine(audioSharingRepository.getSecondaryGroupId(), audioSharingRepository.getVolumeMap(), new AudioSharingInteractorImpl$volume$1(3, null)));
    }

    public final Object audioSharingVolumeBarAvailable(Context context, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(context, null), continuation);
    }

    public final void handlePrimaryGroupChange() {
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    public final void setStreamVolume(int i) {
        BuildersKt.launch$default(this.coroutineScope, null, null, new C08421(i, null), 3);
    }
}
