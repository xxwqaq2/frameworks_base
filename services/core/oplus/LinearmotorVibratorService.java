/*
 * Copyright (C) 2022 The Nameless-AOSP Project
 * SPDX-License-Identifier: Apache-2.0
 */
package com.android.server.vibrator;

import android.content.Context;
import android.os.CombinedVibration;
import android.os.IBinder;
import android.os.IVibratorManagerService;
import android.os.RemoteException;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;

import com.android.server.SystemService;
import com.oplus.os.ILinearmotorVibratorService;
import com.oplus.os.WaveformEffect;

/** Adapts the OPlus camera's linear motor API to the platform vibrator. */
public final class LinearmotorVibratorService extends SystemService {
    private static final CombinedVibration CLICK = CombinedVibration.createParallel(
            VibrationEffect.createPredefined(VibrationEffect.EFFECT_CLICK));
    private static final VibrationAttributes TOUCH =
            VibrationAttributes.createForUsage(VibrationAttributes.USAGE_TOUCH);
    private static final int DEFAULT_STRENGTH = 2400;

    public LinearmotorVibratorService(Context context) {
        super(context);
    }

    @Override
    public void onStart() {
        final IVibratorManagerService manager = IVibratorManagerService.Stub.asInterface(
                getBinderService(Context.VIBRATOR_MANAGER_SERVICE));
        publishBinderService(Context.LINEARMOTOR_VIBRATOR_SERVICE,
                new ILinearmotorVibratorService.Stub() {
                    @Override
                    public void vibrate(int uid, String opPkg, WaveformEffect effect, IBinder token)
                            throws RemoteException {
                        // Preserve the caller identity, attribution and cancellation token when
                        // forwarding to VibratorManagerService in the same process.
                        manager.vibrate(uid, Context.DEVICE_ID_DEFAULT, opPkg, CLICK, TOUCH,
                                "OPlus camera", token);
                    }

                    @Override
                    public void cancelVibrate(WaveformEffect effect, IBinder token)
                            throws RemoteException {
                        manager.cancelVibrate(VibrationAttributes.USAGE_FILTER_MATCH_ALL, token);
                    }

                    @Override public int getVibratorStatus() { return 0; }
                    @Override public int getSettingsTouchEffectStrength() { return DEFAULT_STRENGTH; }
                    @Override public int getSettingsRingtoneEffectStrength() { return DEFAULT_STRENGTH; }
                    @Override public int getSettingsNotificationEffectStrength() { return DEFAULT_STRENGTH; }
                    @Override public int getVibratorTouchStyle() { return 0; }
                    @Override public void setVibratorStrength(int strength) {}
                    @Override public void setVibratorTouchStyle(int style) {}
                    @Override public void updateVibrationAmplitude(int uid, String opPkg, float ratio) {}
                    @Override public boolean checkRichtapBlackList(String packageName) { return false; }
                });
    }
}
