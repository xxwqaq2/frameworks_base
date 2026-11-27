/* SPDX-License-Identifier: Apache-2.0 */
package android.app;

// Products without the OPlus camera don't have com.oplus.os on their boot class path.
final class OplusCameraFrameworkInitializer {
    private OplusCameraFrameworkInitializer() {}

    static void registerServiceWrappers() {}
}
