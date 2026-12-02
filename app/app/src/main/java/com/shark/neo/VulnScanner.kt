package com.shark.neo

object VulnScanner {
    init {
        try {
            System.loadLibrary("vulncheck")
        } catch (_: UnsatisfiedLinkError) {
        }
    }

    @JvmStatic
    external fun scanBootImage(bootBytes: ByteArray): Int

    @JvmStatic
    external fun scanDoExit(kernelBytes: ByteArray, addrs: LongArray): Int

    const val RESULT_SECURE_BACKPORTED = 0
    const val RESULT_VULNERABLE = 1
    const val RESULT_UNKNOWN = -1
}
