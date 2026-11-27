/* SPDX-License-Identifier: Apache-2.0 */
package android.app;

import android.content.Context;

import com.oplus.os.ILinearmotorVibratorService;
import com.oplus.os.LinearmotorVibrator;

final class OplusCameraFrameworkInitializer {
    private OplusCameraFrameworkInitializer() {}

    static void registerServiceWrappers() {
        SystemServiceRegistry.registerContextAwareService(Context.LINEARMOTOR_VIBRATOR_SERVICE,
                LinearmotorVibrator.class, (context, binder) -> new LinearmotorVibrator(context,
                        ILinearmotorVibratorService.Stub.asInterface(binder)));
    }
}
