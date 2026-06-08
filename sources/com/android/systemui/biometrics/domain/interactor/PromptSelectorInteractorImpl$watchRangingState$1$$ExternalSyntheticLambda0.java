package com.android.systemui.biometrics.domain.interactor;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.shared.model.WatchRangingState;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PromptSelectorInteractorImpl f$0;
    public /* synthetic */ ProducerScope f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.f$0;
        ProducerScope producerScope = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        ExifInterface$$ExternalSyntheticOutline0.m(iIntValue, "authenticationState updated: ", "PromptSelectorInteractor");
        WatchRangingState watchRangingState = WatchRangingState.WATCH_RANGING_IDLE;
        if (iIntValue == 2) {
            promptSelectorInteractorImpl.logEvent(4);
        } else if (iIntValue == 3) {
            promptSelectorInteractorImpl.logEvent(6);
        } else if (iIntValue == 1) {
            promptSelectorInteractorImpl.logEvent(5);
        }
        for (Object obj2 : (AbstractList) WatchRangingState.$ENTRIES) {
            if (((WatchRangingState) obj2).ordinal() == iIntValue) {
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(obj2);
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("PromptSelectorInteractor", "Failed to send Error sending WatchRangingState - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
