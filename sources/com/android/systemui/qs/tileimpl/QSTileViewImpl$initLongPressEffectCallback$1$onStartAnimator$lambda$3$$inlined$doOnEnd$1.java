package com.android.systemui.qs.tileimpl;

import android.animation.Animator;
import com.android.systemui.haptics.qs.QSLongPressEffect;
import com.android.systemui.plugins.qs.QSTile;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSTileViewImpl this$0;

    public /* synthetic */ QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.$r8$classId) {
            case 1:
                QSLongPressEffect qSLongPressEffect = this.this$0.longPressEffect;
                if (qSLongPressEffect != null) {
                    qSLongPressEffect.setState(QSLongPressEffect.State.TIMEOUT_WAIT);
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                QSLongPressEffect qSLongPressEffect = this.this$0.longPressEffect;
                if (qSLongPressEffect != null) {
                    QSTile qSTile = qSLongPressEffect.qsTile;
                    qSLongPressEffect.logEvent(qSTile != null ? qSTile.getTileSpec() : null, qSLongPressEffect.state, "animation completed");
                    int iOrdinal = qSLongPressEffect.state.ordinal();
                    if (iOrdinal == 2) {
                        if (qSLongPressEffect.falsingManager.isFalseLongTap(1)) {
                            QSTileViewImpl$initLongPressEffectCallback$1 qSTileViewImpl$initLongPressEffectCallback$1 = qSLongPressEffect.callback;
                            if (qSTileViewImpl$initLongPressEffectCallback$1 != null) {
                                qSTileViewImpl$initLongPressEffectCallback$1.this$0.resetLongPressEffectProperties();
                            }
                            qSLongPressEffect.setState(QSLongPressEffect.State.IDLE);
                            QSTile qSTile2 = qSLongPressEffect.qsTile;
                            qSLongPressEffect.logEvent(qSTile2 != null ? qSTile2.getTileSpec() : null, qSLongPressEffect.state, "false long click. No action triggered");
                        } else if (!qSLongPressEffect.keyguardStateController.isUnlocked()) {
                            qSLongPressEffect.vibrate(qSLongPressEffect.snapEffect);
                            QSTileViewImpl$initLongPressEffectCallback$1 qSTileViewImpl$initLongPressEffectCallback$12 = qSLongPressEffect.callback;
                            if (qSTileViewImpl$initLongPressEffectCallback$12 != null) {
                                qSTileViewImpl$initLongPressEffectCallback$12.this$0.resetLongPressEffectProperties();
                            }
                            qSLongPressEffect.setState(QSLongPressEffect.State.IDLE);
                            QSTile qSTile3 = qSLongPressEffect.qsTile;
                            if (qSTile3 != null) {
                                qSTile3.longClick(qSLongPressEffect.expandable);
                            }
                            QSTile qSTile4 = qSLongPressEffect.qsTile;
                            qSLongPressEffect.logEvent(qSTile4 != null ? qSTile4.getTileSpec() : null, qSLongPressEffect.state, "properties reset and long click action triggered");
                        } else {
                            qSLongPressEffect.vibrate(qSLongPressEffect.snapEffect);
                            qSLongPressEffect.setState(QSLongPressEffect.State.LONG_CLICKED);
                            QSTile qSTile5 = qSLongPressEffect.qsTile;
                            if (qSTile5 != null) {
                                qSTile5.longClick(qSLongPressEffect.expandable);
                            }
                            QSTile qSTile6 = qSLongPressEffect.qsTile;
                            qSLongPressEffect.logEvent(qSTile6 != null ? qSTile6.getTileSpec() : null, qSLongPressEffect.state, "long click action triggered");
                        }
                        break;
                    } else if (iOrdinal == 3) {
                        QSTileViewImpl$initLongPressEffectCallback$1 qSTileViewImpl$initLongPressEffectCallback$13 = qSLongPressEffect.callback;
                        if (qSTileViewImpl$initLongPressEffectCallback$13 != null) {
                            qSTileViewImpl$initLongPressEffectCallback$13.this$0.haveLongPressPropertiesBeenReset = true;
                        }
                        qSLongPressEffect.setState(qSLongPressEffect.getStateForClick());
                        QSTile qSTile7 = qSLongPressEffect.qsTile;
                        qSLongPressEffect.logEvent(qSTile7 != null ? qSTile7.getTileSpec() : null, qSLongPressEffect.state, "click action triggered from handleAnimationComplete");
                        QSTile qSTile8 = qSLongPressEffect.qsTile;
                        if (qSTile8 != null) {
                            qSTile8.click(qSLongPressEffect.expandable);
                        }
                        break;
                    } else if (iOrdinal == 4) {
                        QSTileViewImpl$initLongPressEffectCallback$1 qSTileViewImpl$initLongPressEffectCallback$14 = qSLongPressEffect.callback;
                        if (qSTileViewImpl$initLongPressEffectCallback$14 != null) {
                            qSTileViewImpl$initLongPressEffectCallback$14.this$0.haveLongPressPropertiesBeenReset = true;
                        }
                        qSLongPressEffect.setState(QSLongPressEffect.State.IDLE);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
            case 1:
                break;
            default:
                QSLongPressEffect qSLongPressEffect = this.this$0.longPressEffect;
                if (qSLongPressEffect != null) {
                    QSTile qSTile = qSLongPressEffect.qsTile;
                    qSLongPressEffect.logEvent(qSTile != null ? qSTile.getTileSpec() : null, qSLongPressEffect.state, "animation started");
                    if (qSLongPressEffect.state == QSLongPressEffect.State.TIMEOUT_WAIT) {
                        if (qSLongPressEffect.hasPrimitives) {
                            qSLongPressEffect.vibrate(qSLongPressEffect.longPressHint);
                        }
                        qSLongPressEffect.setState(QSLongPressEffect.State.RUNNING_FORWARD);
                    }
                }
                break;
        }
    }

    private final void onAnimationCancel$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$qs$tileimpl$QSTileViewImpl$initLongPressEffectCallback$1$onStartAnimator$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }
}
