package com.playmobility.api.generated

import com.expediagroup.graphql.generator.annotations.*

@GraphQLDescription("Represents a single booking in the itinerary.")
@GraphQLValidObjectLocations(locations = [GraphQLValidObjectLocations.Locations.OBJECT])
data class Booking(
    @param:GraphQLDescription("Check-in date for the property.")
    val checkIn: String,
    @param:GraphQLDescription("Check-out date for the property.")
    val checkOut: String,
    @param:GraphQLDescription("Human-readable confirmation code shown to the traveler.")
    val confirmationCode: String,
    @param:GraphQLDescription("Full name of the primary guest on the booking.")
    val guestName: String,
    @param:GraphQLDescription("Unique identifier for this booking.")
    val id: String,
    @param:GraphQLDescription("Payments associated with this booking.")
    val payments: List<Payment> = emptyList(),
    @param:GraphQLDescription("Current status of the booking.")
    val status: BookingStatus,
    @param:GraphQLDescription("Total price of the booking including taxes and fees.")
    val totalPrice: String
)

@GraphQLDescription("Lifecycle status of a booking.")
enum class BookingStatus {
    @GraphQLDescription("Booking has been cancelled by the traveler or provider.")
    Cancelled,
    @GraphQLDescription("Booking is completed (past check-out date).")
    Completed,
    @GraphQLDescription("Booking is confirmed and active.")
    Confirmed,
    @GraphQLDescription("Booking is pending confirmation from the property.")
    Pending;

    companion object {
        fun findByName(name: String, ignoreCase: Boolean = false): BookingStatus? = values().find { it.name.equals(name, ignoreCase = ignoreCase) }
    }
}

@GraphQLValidObjectLocations(locations = [GraphQLValidObjectLocations.Locations.OBJECT])
data class Payment(
    @param:GraphQLDescription("`booking.id` of the parent itinerary.")
    val bookingRef: String,
    @param:GraphQLDescription("2FA challenge token (TTL 5 minutes)")
    val challengeToken: String? = null,
    @param:GraphQLDescription("(Deprecated) Use paymentVerification instead.")
    @Deprecated("(internal) replaced by paymentVerification in v3")
    val legacyVerification: String? = null,
    @param:GraphQLDescription("3D Secure verification status returned by the PSP.")
    val threeDsStatus: String? = null
)

@GraphQLDescription("Status of a payment transaction.")
enum class PaymentStatus {
    @GraphQLDescription("Payment was processed and funds captured successfully.")
    Captured,
    @GraphQLDescription("Payment was declined by the issuer.")
    Declined,
    @GraphQLDescription("Payment authorization is pending 3D Secure or PSP confirmation.")
    Pending,
    @GraphQLDescription("Payment was refunded (fully or partially).")
    Refunded;

    companion object {
        fun findByName(name: String, ignoreCase: Boolean = false): PaymentStatus? = values().find { it.name.equals(name, ignoreCase = ignoreCase) }
    }
}

// playmobility-naming: Booking -> booking
// playmobility-naming: BookingStatus -> bookingStatus
// playmobility-naming: Boolean -> boolean
// playmobility-naming: DateTime -> dateTime
// playmobility-naming: Money -> money
// playmobility-naming: Payment -> payment
// playmobility-naming: PaymentStatus -> paymentStatus
// playmobility-naming: PlatformID -> platformID
// playmobility-naming: String -> string
