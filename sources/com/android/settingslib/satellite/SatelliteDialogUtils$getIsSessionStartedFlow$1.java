package com.android.settingslib.satellite;

import android.telephony.satellite.SatelliteManager;
import android.util.Log;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SatelliteDialogUtils$getIsSessionStartedFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SatelliteManager $satelliteManager;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SatelliteDialogUtils$getIsSessionStartedFlow$1(SatelliteManager satelliteManager, Continuation continuation) {
        super(2, continuation);
        this.$satelliteManager = satelliteManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SatelliteDialogUtils$getIsSessionStartedFlow$1 satelliteDialogUtils$getIsSessionStartedFlow$1 = new SatelliteDialogUtils$getIsSessionStartedFlow$1(this.$satelliteManager, continuation);
        satelliteDialogUtils$getIsSessionStartedFlow$1.L$0 = obj;
        return satelliteDialogUtils$getIsSessionStartedFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SatelliteDialogUtils$getIsSessionStartedFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iRegisterForModemStateChanged;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SatelliteDialogUtils$getIsSessionStartedFlow$1$callback$1 satelliteDialogUtils$getIsSessionStartedFlow$1$callback$1 = new SatelliteDialogUtils$getIsSessionStartedFlow$1$callback$1();
            satelliteDialogUtils$getIsSessionStartedFlow$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            try {
                iRegisterForModemStateChanged = this.$satelliteManager.registerForModemStateChanged(ExecutorsKt.asExecutor(Dispatchers.Default), satelliteDialogUtils$getIsSessionStartedFlow$1$callback$1);
            } catch (IllegalStateException e) {
                Log.w("SatelliteDialogUtils", "IllegalStateException: " + e);
                iRegisterForModemStateChanged = -1;
            }
            if (iRegisterForModemStateChanged != 0) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(iRegisterForModemStateChanged, "Failed to register for satellite modem state change: ", "SatelliteDialogUtils");
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Boolean.FALSE);
            }
            SatelliteManager satelliteManager = this.$satelliteManager;
            SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0 satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0 = new SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0();
            satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0.f$0 = satelliteManager;
            satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0.f$1 = satelliteDialogUtils$getIsSessionStartedFlow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.I$0 = iRegisterForModemStateChanged;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, satelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
