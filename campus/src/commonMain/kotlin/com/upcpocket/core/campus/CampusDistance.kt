package com.upcpocket.core.campus

import kotlin.math.hypot

object CampusDistance {
    private const val METERS_PER_DEGREE = 111195.0

    fun meters(longitudeDelta: Double, latitudeDelta: Double, longitudeScale: Double, scaleBeforeHypot: Boolean): Double =
        if (scaleBeforeHypot) {
            hypot(longitudeDelta * METERS_PER_DEGREE * longitudeScale, latitudeDelta * METERS_PER_DEGREE)
        } else {
            hypot(longitudeDelta * longitudeScale, latitudeDelta) * METERS_PER_DEGREE
        }
}
